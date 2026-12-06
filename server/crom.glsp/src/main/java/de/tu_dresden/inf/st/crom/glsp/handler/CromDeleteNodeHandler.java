/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.edit.command.RemoveCommand;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.glsp.server.emf.EMFOperationHandler;
import org.eclipse.glsp.server.emf.model.notation.Diagram;
import org.eclipse.glsp.server.emf.model.notation.NotationElement;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.operations.DeleteOperation;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement;

public class CromDeleteNodeHandler extends EMFOperationHandler<DeleteOperation> {

    @Inject
    protected EMFNotationModelState modelState;

    /**
     * Creates a command that performs the operation in the source model(s). If an
     * empty command is returned, no update
     * is performed on the model(s).
     *
     * @param operation The operation to process.
     * @return The created command to be executed on the command stack or empty if
     *         nothing should be done.
     */
    @Override
    public Optional<Command> createCommand(DeleteOperation operation) {
        List<String> elementIds = operation.getElementIds();
        if (elementIds == null || elementIds.isEmpty()) {
            System.out.println("Elements to delete are not specified");
            return Optional.empty();
        }

        if (elementIds.size() == 1) {
            return createRemoveCommand(elementIds.get(0));
        }

        CompoundCommand compoundCommand = new CompoundCommand();
        for (String elementId : elementIds) {
            createRemoveCommand(elementId).ifPresent(compoundCommand::append);
        }

        return compoundCommand.getCommandList().isEmpty() ? Optional.empty() : Optional.of(compoundCommand);
    }

    private Optional<Command> createRemoveCommand(String elementId) {
        SortedSet<String> elementIdsToDelete = new TreeSet<>();
        Optional<EObject> semanticElement = modelState.getIndex().getEObject(elementId);

        if (semanticElement.isPresent()) {
            EObject eObject = semanticElement.get();
            if (eObject instanceof Relation relation) {
                elementIdsToDelete.addAll(collectElementsToDelete(relation));
            } else if (eObject instanceof TypedElement typedElement) {
                elementIdsToDelete.addAll(collectElementsToDelete(typedElement));
            } else if (eObject instanceof AbstractRole role) {
                elementIdsToDelete.addAll(collectElementsToDelete(role));
            } else if (eObject instanceof RigidType rigidType) {
                elementIdsToDelete.addAll(collectElementsToDelete(rigidType));
            }

            return deleteElements(elementIdsToDelete);
        }

        return Optional.empty();
    }

    private Set<String> collectElementsToDelete(Relation relation) {
        SortedSet<String> elementIds = new TreeSet<>();

        if (relation.eContainer() instanceof CompartmentType compartmentType) {
            compartmentType.getConstraints().stream()
                    .filter(IntraRelationshipConstraint.class::isInstance)
                    .map(IntraRelationshipConstraint.class::cast)
                    .filter(relationship -> relationship.getRelation().getId().equals(relation.getId()))
                    .forEach(constraint -> elementIds.add(constraint.getId()));
        }

        elementIds.add(relation.getId());

        return elementIds;
    }

    private Set<String> collectElementsToDelete(TypedElement typedElement) {
        SortedSet<String> elementIds = new TreeSet<>();

        if (typedElement instanceof Operation operation) {
            operation.getParams().stream()
                    .map(TypedElement::getId)
                    .filter(Objects::nonNull)
                    .forEach(elementIds::add);
            elementIds.add(operation.getId());
        }

        elementIds.add(typedElement.getId());

        return elementIds;
    }

    private Set<String> collectElementsToDelete(AbstractRole role) {
        SortedSet<String> elementIds = new TreeSet<>();

        if (role instanceof RoleType roleType) {
            elementIds.addAll(collectElementsToDelete((Type) roleType));
        } else if (role instanceof RoleGroup roleGroup) {
            roleGroup.getIncoming()
                    .forEach(relation -> elementIds.add(relation.getId()));

            roleGroup.getOutgoing()
                    .forEach(relation -> elementIds.add(relation.getId()));

            roleGroup.getElements()
                    .forEach(roleGroupElement -> {
                        if (roleGroupElement instanceof AbstractRole subRole) {
                            elementIds.addAll(collectElementsToDelete(subRole));
                        } else if (roleGroupElement instanceof AbstractRoleRef roleRef) {
                            elementIds.addAll(collectElementsToDelete(roleRef.getRef()));
                        }
                    });

            elementIds.add(roleGroup.getId());
        }

        return elementIds;
    }

    private Set<String> collectElementsToDelete(Type type) {
        SortedSet<String> elementIds = new TreeSet<>();

        type.getIncoming()
                .forEach(relation -> elementIds.add(relation.getId()));

        type.getOutgoing()
                .forEach(relation -> elementIds.add(relation.getId()));

        type.getAttributes()
                .forEach(attribute -> elementIds.addAll(collectElementsToDelete(attribute)));

        type.getOperations()
                .forEach(operation -> elementIds.addAll(collectElementsToDelete(operation)));

        if (type instanceof CompartmentType compartmentType) {
            compartmentType.getParts().stream()
                    .map(Part::getRole)
                    .forEach(role -> elementIds.addAll(collectElementsToDelete(role)));
        }

        elementIds.add(type.getId());

        return elementIds;
    }

    private Optional<Command> deleteElements(SortedSet<String> elementIds) {
        // pop the last elementId to ensure the command is executed in the correct order
        String lastElementId = elementIds.last();
        elementIds.remove(lastElementId);

        // execute commands for all but the last element
        for (String elementId : elementIds) {
            EObject semanticElement = modelState.getIndex().getEObject(elementId).orElse(null);
            if (semanticElement instanceof IntraRelationshipConstraint) {
                removeIntraRelationshipConstraintElement(elementId).execute();
            } else if (semanticElement instanceof Relation) {
                removeRelationElement(elementId).execute();
            } else if (semanticElement instanceof AbstractRole) {
                removeRoleElement(elementId).execute();
            } else if (semanticElement != null) {
                removeEObjectAndNotationElement(elementId).execute();
            }
        }

        // finally, create a command for the last element
        EObject semanticElement = modelState.getIndex().getEObject(lastElementId).orElse(null);
        if (semanticElement instanceof IntraRelationshipConstraint) {
            return Optional.of(removeIntraRelationshipConstraintElement(lastElementId));
        } else if (semanticElement instanceof Relation) {
            return Optional.of(removeRelationElement(lastElementId));
        } else if (semanticElement instanceof AbstractRole) {
            return Optional.of(removeRoleElement(lastElementId));
        } else if (semanticElement != null) {
            return Optional.of(removeEObjectAndNotationElement(lastElementId));
        }
        return Optional.empty();
    }

    private Command removeEObjectAndNotationElement(final String elementId) {
        CompoundCommand commands = new CompoundCommand();

        // Remove the semantic element
        Optional<EObject> semanticElement = modelState.getIndex().getEObject(elementId);
        semanticElement.map(element -> RemoveCommand.create(modelState.getEditingDomain(),
                element.eContainer(), element.eContainingFeature(), element)).ifPresent(commands::append);

        // Remove the notation element
        Optional<NotationElement> notationElement = modelState.getIndex().getNotation(elementId);
        notationElement.map(element -> RemoveCommand.create(modelState.getEditingDomain(),
                element.eContainer(), element.eContainingFeature(), element)).ifPresent(commands::append);

        return commands;
    }

    private Command removeRelationElement(final String relationId) {
        CompoundCommand commands = new CompoundCommand();

        // Update semantic model
        Relation relation = modelState.getIndex().getEObject(relationId, Relation.class).orElseThrow();
        if (relation.getSource() != null) {
            commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                    relation.getSource(), CromPackage.Literals.RELATION_TARGET__OUTGOING, relation));
        }
        if (relation.getTarget() != null) {
            commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                    relation.getTarget(), CromPackage.Literals.RELATION_TARGET__INCOMING, relation));
        }
        commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                relation.eContainer(), relation.eContainingFeature(), relation));

        // Remove notation element
        modelState.getIndex().getNotation(relation.getId())
                .ifPresent(notationElement -> commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                        notationElement.eContainer(), notationElement.eContainingFeature(), notationElement)));

        return commands;
    }

    private Command removeIntraRelationshipConstraintElement(final String constraintId) {
        CompoundCommand commands = new CompoundCommand();

        // Update semantic model
        IntraRelationshipConstraint constraint = modelState.getIndex()
                .getEObject(constraintId, IntraRelationshipConstraint.class).orElseThrow();

        if (constraint.getSource() != null) {
            commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                    constraint.getSource(), CromPackage.Literals.RELATION_TARGET__OUTGOING, constraint));
        }
        if (constraint.getTarget() != null) {
            commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                    constraint.getTarget(), CromPackage.Literals.RELATION_TARGET__INCOMING, constraint));
        }
        commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                constraint.eContainer(), constraint.eContainingFeature(), constraint));

        // Remove notation element
        modelState.getIndex().getNotation(constraint.getId())
                .ifPresent(notationElement -> commands.append(RemoveCommand.create(modelState.getEditingDomain(),
                        notationElement.eContainer(), notationElement.eContainingFeature(), notationElement)));

        return commands;
    }

    private Command removeRoleElement(final String roleId) {
        CompoundCommand commands = new CompoundCommand();

        // Update semantic model
        AbstractRole role = modelState.getIndex().getEObject(roleId, AbstractRole.class).orElseThrow();
        if (role.eContainer() instanceof Part part) {
            // Remove role from part and update compartment type
            CompartmentType compartmentType = part.getWhole();
            compartmentType.getParts().remove(part);
            commands.append(SetCommand.create(modelState.getEditingDomain(),
                    compartmentType, CromPackage.Literals.COMPARTMENT_TYPE__PARTS, compartmentType.getParts()));
        } else if (role.eContainer() instanceof RoleGroup roleGroup) {
            // Remove role from role group
            roleGroup.getElements().remove(role);
            commands.append(SetCommand.create(modelState.getEditingDomain(),
                    roleGroup, CromPackage.Literals.ROLE_GROUP__ELEMENTS, roleGroup.getElements()));
        }

        // Remove notation element
        Diagram diagram = modelState.getNotationModel();
        modelState.getIndex().getNotation(role.getId()).ifPresent(notationElement -> {
            diagram.getElements().remove(notationElement);
            commands.append(SetCommand.create(modelState.getEditingDomain(),
                    diagram, NotationPackage.Literals.DIAGRAM__ELEMENTS, diagram.getElements()));
        });

        return commands;
    }
}
