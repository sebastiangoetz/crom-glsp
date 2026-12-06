/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.server.emf.model.notation.Diagram;
import org.eclipse.glsp.server.emf.model.notation.Edge;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.operations.CreateEdgeOperation;
import org.eclipse.glsp.server.types.GLSPServerException;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.handler.abstracts.CreateAbstractRelationHandler;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

public class CreateIntraRelationshipConstraintHandler extends CreateAbstractRelationHandler {

    public CreateIntraRelationshipConstraintHandler() {
        super(CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT, CromModelTypes.CYCLIC_RELATION_CONSTRAINT,
                CromModelTypes.TOTAL_RELATION_CONSTRAINT);
    }

    @Override
    protected Command createRelationAndEdge(CreateEdgeOperation operation) {
        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        Diagram diagram = modelState.getNotationModel();
        EditingDomain editingDomain = modelState.getEditingDomain();

        if (operation.getSourceElementId().equals(operation.getTargetElementId())) {
            throw new IllegalArgumentException(
                    "Source and target cannot be the same for a relation: " + operation.getSourceElementId());
        }

        // Check whether there is a mandatory association between the source and target
        // elements
        Optional<Relationship> existingAssociation = getExistingAssociation(operation.getSourceElementId(),
                operation.getTargetElementId());

        if (existingAssociation.isEmpty()) {
            throw new GLSPServerException("No mandatory association found between source and target elements: "
                    + operation.getSourceElementId() + " and " + operation.getTargetElementId()
                    + ". Could not create intra-relationship constraint.");
        }

        Relation newRelation = createRelation(operation);
        Command relationCommand = createRelationCommands(editingDomain, crom, newRelation);

        Edge edge = createEdge(operation, newRelation);
        Command edgeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, edge);

        CompoundCommand compoundCommand = new CompoundCommand();
        compoundCommand.append(relationCommand);
        compoundCommand.append(edgeCommand);
        compoundCommand.append(updateRelationTargets(newRelation));
        return compoundCommand;
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        String elementTypeId = operation.getElementTypeId();

        IntraRelationshipConstraint relationshipConstraint = switch (elementTypeId) {
            case CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT -> CromFactory.eINSTANCE.createIrreflexive();
            case CromModelTypes.CYCLIC_RELATION_CONSTRAINT -> CromFactory.eINSTANCE.createCyclic();
            case CromModelTypes.TOTAL_RELATION_CONSTRAINT -> CromFactory.eINSTANCE.createTotal();
            default ->
                throw new IllegalArgumentException("Unsupported element type ID for role constraint: " + elementTypeId);
        };

        relationshipConstraint.setId(UUID.randomUUID().toString());
        relationshipConstraint
                .setRelation(getExistingAssociation(operation.getSourceElementId(), operation.getTargetElementId())
                        .orElseThrow(
                                () -> new GLSPServerException(
                                        "No existing association found for source and target elements: "
                                                + operation.getSourceElementId() + " and "
                                                + operation.getTargetElementId())));

        return relationshipConstraint;
    }

    private Optional<Relationship> getExistingAssociation(String sourceElementId, String targetElementId) {
        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        List<Relationship> associations = new ArrayList<>();
        crom.getElements().stream()
                .filter(CompartmentType.class::isInstance)
                .map(CompartmentType.class::cast)
                .forEach(compartment -> associations.addAll(compartment.getRelationships()));

        return associations.stream()
                .filter(relation -> {
                    String sourceId = relation.getSource().getId();
                    String targetId = relation.getTarget().getId();
                    return sourceId.equals(sourceElementId) && targetId.equals(targetElementId) ||
                            sourceId.equals(targetElementId) && targetId.equals(sourceElementId);
                })
                .findFirst();
    }

    @Override
    protected Command createRelationCommands(EditingDomain editingDomain, Model crom, Relation newRelation) {
        AbstractRole source = (AbstractRole) newRelation.getSource();
        EObject sourceParent = source.eContainer();
        while (!(sourceParent instanceof CompartmentType sourceCompartment)) {
            sourceParent = sourceParent.eContainer();
        }

        AbstractRole target = (AbstractRole) newRelation.getTarget();
        EObject targetParent = target.eContainer();
        while (!(targetParent instanceof CompartmentType targetCompartment)) {
            targetParent = targetParent.eContainer();
        }

        if (sourceCompartment.equals(targetCompartment)) {
            return AddCommand.create(editingDomain, sourceCompartment,
                    CromPackage.Literals.COMPARTMENT_TYPE__CONSTRAINTS, newRelation);
        } else {
            return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
        }
    }

    @Override
    public String getLabel() {
        return "Create Intra-Relationship Constraint";
    }
}
