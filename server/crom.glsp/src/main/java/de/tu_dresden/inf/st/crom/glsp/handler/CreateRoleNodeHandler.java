/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.Optional;
import java.util.UUID;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.graph.GModelElement;
import org.eclipse.glsp.graph.GPoint;
import org.eclipse.glsp.graph.util.GraphUtil;
import org.eclipse.glsp.server.emf.EMFCreateOperationHandler;
import org.eclipse.glsp.server.emf.EMFIdGenerator;
import org.eclipse.glsp.server.emf.model.notation.Diagram;
import org.eclipse.glsp.server.emf.model.notation.NotationFactory;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.emf.model.notation.SemanticElementReference;
import org.eclipse.glsp.server.emf.model.notation.Shape;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.operations.CreateNodeOperation;
import org.eclipse.glsp.server.types.GLSPServerException;
import org.eclipse.glsp.server.utils.LayoutUtil;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;

/**
 * Handler for creating RoleType and RoleGroup nodes in a CROM diagram.
 * <p>
 * This handler is responsible for creating both the semantic model element
 * (either a {@link RoleType} or
 * {@link RoleGroup})
 * and its corresponding graphical representation (a {@link Shape}) when a user
 * adds a role-related node to the diagram.
 * <p>
 * The handler processes {@link CreateNodeOperation} requests from the client,
 * determines the correct parent context,
 * creates the appropriate model element and its visual representation, and adds
 * them to the semantic and notation
 * models.
 * It ensures that the new role is correctly linked to its compartment or group
 * and that the diagram and underlying
 * model remain synchronized.
 */
public class CreateRoleNodeHandler extends EMFCreateOperationHandler<CreateNodeOperation> {

    /**
     * The model state containing both semantic and notation models.
     */
    @Inject
    protected EMFNotationModelState modelState;

    /**
     * Generator for unique element IDs.
     */
    @Inject
    protected EMFIdGenerator idGenerator;

    public CreateRoleNodeHandler() {
        super(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP);
    }

    /**
     * Creates a command to execute when the operation is processed.
     * <p>
     * Determines the type of role to create based on the operation's element type
     * ID,
     * and delegates to the appropriate creation method.
     *
     * @param operation The create node operation from the client.
     * @return An optional command to execute, or empty if the operation is not
     *         supported.
     */
    @Override
    public Optional<Command> createCommand(final CreateNodeOperation operation) {
        GModelElement element = modelState.getIndex().get(operation.getContainerId())
                .orElseThrow(() -> new GLSPServerException("Container not found: " + operation.getContainerId()));

        String elementTypeId = operation.getElementTypeId();
        if (elementTypeId.equals(CromModelTypes.ROLE_TYPE) && element != null) {
            return Optional.of(createRoleTypeCommand(operation));
        } else if (elementTypeId.equals(CromModelTypes.ROLE_GROUP) && element != null) {
            return Optional.of(createRoleGroupCommand(operation));
        }

        return Optional.empty();
    }

    /**
     * Creates a command for creating a {@link RoleType} in the appropriate
     * compartment or group.
     *
     * @param operation The create node operation.
     * @return The command to create the RoleType and its visual representation.
     */
    protected Command createRoleTypeCommand(CreateNodeOperation operation) {
        RoleType roleType = CromFactory.eINSTANCE.createRoleType();
        roleType.setId(UUID.randomUUID().toString());
        roleType.setName("NewRole");
        return createCompoundCommand(operation, roleType);
    }

    /**
     * Creates a command for creating a {@link RoleGroup} in the appropriate
     * compartment or group.
     *
     * @param operation The create node operation.
     * @return The command to create the RoleGroup and its visual representation.
     */
    protected Command createRoleGroupCommand(CreateNodeOperation operation) {
        RoleGroup roleGroup = CromFactory.eINSTANCE.createRoleGroup();
        roleGroup.setId(UUID.randomUUID().toString());
        roleGroup.setName("NewRoleGroup");
        roleGroup.setLower(0);
        roleGroup.setUpper(1);
        return createCompoundCommand(operation, roleGroup);
    }

    /**
     * Creates a compound command that adds the semantic role element to the model
     * and its shape to the diagram.
     * Handles both compartment and role group contexts.
     *
     * @param operation The create node operation.
     * @param role      The role element to add (RoleType or RoleGroup).
     * @return The compound command to execute.
     */
    private Command createCompoundCommand(CreateNodeOperation operation, AbstractRole role) {
        Optional<GPoint> relativeLocation = getRelativeLocation(operation);

        EditingDomain editingDomain = modelState.getEditingDomain();
        Diagram diagram = modelState.getNotationModel();

        CompoundCommand compoundCommand = new CompoundCommand();

        if (isPartOfCompartmentType(operation)) {
            CompartmentType compartmentType = getCompartmentParent(operation);
            Part part = CromFactory.eINSTANCE.createPart();
            part.setId(UUID.randomUUID().toString());
            part.setLower(0);
            part.setUpper(1);
            part.setRole(role);
            part.setWhole(compartmentType);

            Command partCommand = AddCommand.create(editingDomain, compartmentType,
                    CromPackage.Literals.COMPARTMENT_TYPE__PARTS, part);
            compoundCommand.appendIfCanExecute(partCommand);
        } else if (isPartOfRoleGroup(operation)) {
            RoleGroup roleGroup = getRoleGroupParent(operation);

            Command roleGroupCommand = AddCommand.create(editingDomain, roleGroup,
                    CromPackage.Literals.ROLE_GROUP__ELEMENTS, role);
            compoundCommand.append(roleGroupCommand);
        } else {
            throw new GLSPServerException("Invalid container for role type: " + operation.getContainerId());
        }

        // Create the visual shape for the role
        Shape shape = createShape(role, relativeLocation);
        Command shapeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, shape);

        compoundCommand.appendIfCanExecute(shapeCommand);
        return compoundCommand;
    }

    /**
     * Checks if the container is a {@link CompartmentType}.
     *
     * @param operation The create node operation.
     * @return True if the container is a CompartmentType, false otherwise.
     */
    private boolean isPartOfCompartmentType(CreateNodeOperation operation) {
        return modelState.getIndex()
                .getEObject(operation.getContainerId())
                .filter(element -> element instanceof CompartmentType)
                .isPresent();
    }

    /**
     * Checks if the container is a {@link RoleGroup}.
     *
     * @param operation The create node operation.
     * @return True if the container is a RoleGroup, false otherwise.
     */
    private boolean isPartOfRoleGroup(CreateNodeOperation operation) {
        return modelState.getIndex()
                .getEObject(operation.getContainerId())
                .filter(element -> element instanceof RoleGroup)
                .isPresent();
    }

    /**
     * Gets the parent {@link CompartmentType} for the new element.
     *
     * @param operation The create node operation.
     * @return The CompartmentType parent.
     * @throws GLSPServerException if the container cannot be found or is not a
     *                             CompartmentType.
     */
    protected CompartmentType getCompartmentParent(CreateNodeOperation operation) {
        String containerId = operation.getContainerId();
        return modelState.getIndex().getEObject(containerId, CompartmentType.class)
                .orElseThrow(() -> new GLSPServerException("Container not found: " + containerId));
    }

    /**
     * Gets the parent {@link RoleGroup} for the new element.
     *
     * @param operation The create node operation.
     * @return The RoleGroup parent.
     * @throws GLSPServerException if the container cannot be found or is not a
     *                             RoleGroup.
     */
    protected RoleGroup getRoleGroupParent(CreateNodeOperation operation) {
        String containerId = operation.getContainerId();
        return modelState.getIndex().getEObject(containerId, RoleGroup.class)
                .orElseThrow(() -> new GLSPServerException("Container not found: " + containerId));
    }

    /**
     * Creates the visual shape for a model element, including its position and
     * semantic reference.
     *
     * @param identifiableElement The semantic model element for which to create the
     *                            shape.
     * @param relativeLocation    The optional relative position for the shape in
     *                            the diagram.
     * @return The created {@link Shape} instance representing the node in the
     *         notation model.
     */
    protected Shape createShape(Identifiable identifiableElement, Optional<GPoint> relativeLocation) {
        String elementId = idGenerator.getOrCreateId(identifiableElement);
        Shape shape = NotationFactory.eINSTANCE.createShape();
        shape.setPosition(relativeLocation.orElse(GraphUtil.point(0, 0)));

        int width = 64;
        int height = 32;
        shape.setSize(GraphUtil.dimension(width, height));

        SemanticElementReference reference = NotationFactory.eINSTANCE.createSemanticElementReference();
        reference.setElementId(elementId);
        shape.setSemanticElement(reference);
        return shape;
    }

    /**
     * Converts the absolute position from the operation to a position relative to
     * the container.
     * Ensures the node is placed correctly within its parent in the diagram.
     *
     * @param operation The create node operation.
     * @return An {@link Optional} containing the relative position, or empty if not
     *         specified.
     */
    protected Optional<GPoint> getRelativeLocation(CreateNodeOperation operation) {
        GModelElement container = getContainer(operation);
        return getAbsoluteLocation(operation).map(location -> LayoutUtil.getRelativeLocation(location, container));
    }

    /**
     * Determines the container {@link GModelElement} for the new node, based on the
     * operation's container ID.
     * If the container ID is not found, the diagram root is used as the default
     * container.
     *
     * @param operation The create node operation.
     * @return The container GModelElement for the new node.
     */
    protected GModelElement getContainer(CreateNodeOperation operation) {
        return modelState.getIndex().get(operation.getContainerId())
                .orElseGet(modelState::getRoot);
    }

    /**
     * Retrieves the absolute location for the new node from the operation, if
     * provided.
     *
     * @param operation The create node operation.
     * @return An {@link Optional} containing the absolute position, or empty if not
     *         specified.
     */
    protected Optional<GPoint> getAbsoluteLocation(CreateNodeOperation operation) {
        return operation.getLocation();
    }

}
