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

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.utils.RigidTypeService;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement;

/**
 * Handler for creating Attribute and Operation child elements for a Type in a
 * CROM diagram.
 * <p>
 * In the context of GLSP (Graphical Language Server Platform), this handler
 * processes requests to add
 * features (attributes or operations) to a type node. It creates both the
 * semantic model element
 * (either an {@link Attribute} or {@link Operation}) and its corresponding
 * graphical representation
 * (a {@link Shape}) in the diagram.
 * <p>
 * The handler ensures that the new feature is added to the correct parent type
 * and that the diagram
 * and underlying model remain synchronized.
 */
public class CreateTypeChildElementHandler extends EMFCreateOperationHandler<CreateNodeOperation> {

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

    /**
     * Service for registering and resolving rigid types.
     * Used to ensure that common types are available in the model.
     */
    @Inject
    protected RigidTypeService rigidTypeService;

    CreateTypeChildElementHandler() {
        super(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION, CromModelTypes.PARAMETER);
    }

    /**
     * Creates a command to execute when the operation is processed.
     * <p>
     * Determines the type of feature to create based on the operation's element
     * type ID,
     * and delegates to the appropriate creation method.
     *
     * @param operation The create node operation from the client.
     * @return An optional command to execute, or empty if the operation is not
     *         supported.
     */
    @Override
    public Optional<Command> createCommand(CreateNodeOperation operation) {
        GModelElement element = modelState.getIndex().get(operation.getContainerId())
                .orElseThrow(() -> new GLSPServerException("Container not found: " + operation.getContainerId()));

        String elementTypeId = operation.getElementTypeId();
        if (elementTypeId.equals(CromModelTypes.ATTRIBUTE) && element != null) {
            return Optional.of(createAttributeCommand(operation));
        } else if (elementTypeId.equals(CromModelTypes.OPERATION) && element != null) {
            return Optional.of(createOperationCommand(operation));
        } else if (elementTypeId.equals(CromModelTypes.PARAMETER) && element != null) {
            return Optional.of(createParameterCommand(operation));
        }

        return Optional.empty();
    }

    /**
     * Creates a command for creating an {@link Attribute} in a {@link Type}.
     * <p>
     * The command adds the new attribute to the semantic model and its shape to the
     * diagram.
     *
     * @param operation The create node operation.
     * @return The compound command to create the attribute and its visual
     *         representation.
     */
    protected Command createAttributeCommand(CreateNodeOperation operation) {
        Type parentType = getParent(operation);
        EditingDomain editingDomain = modelState.getEditingDomain();
        Diagram diagram = modelState.getNotationModel();

        // Create the attribute model element
        Attribute attribute = CromFactory.eINSTANCE.createAttribute();
        attribute.setId(UUID.randomUUID().toString());
        attribute.setName("newAttribute");
        attribute.setType(getStringType());

        // Command to add the attribute to the type
        Command attributeCommand = AddCommand.create(editingDomain, parentType,
                CromPackage.Literals.TYPE__ATTRIBUTES, attribute);

        // Create the visual shape for the attribute
        Shape shape = createShape(attribute);
        Command shapeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, shape);

        // Combine the commands
        CompoundCommand compoundCommand = new CompoundCommand();
        compoundCommand.append(attributeCommand);
        compoundCommand.append(shapeCommand);
        return compoundCommand;
    }

    /**
     * Creates a command for creating an {@link Operation} in a {@link Type}.
     * <p>
     * The command adds the new operation to the semantic model and its shape to the
     * diagram.
     *
     * @param createNodeOperation The create node operation.
     * @return The compound command to create the operation and its visual
     *         representation.
     */
    protected Command createOperationCommand(CreateNodeOperation createNodeOperation) {
        Type parentType = getParent(createNodeOperation);
        EditingDomain editingDomain = modelState.getEditingDomain();
        Diagram diagram = modelState.getNotationModel();

        // Create the operation model element
        Operation operation = CromFactory.eINSTANCE.createOperation();
        operation.setId(UUID.randomUUID().toString());
        operation.setName("newOperation");
        operation.setType(getStringType());

        // Command to add the operation to the type
        Command operationCommand = AddCommand.create(editingDomain, parentType,
                CromPackage.Literals.TYPE__OPERATIONS, operation);

        // Create the visual shape for the operation
        Shape shape = createShape(operation);
        Command shapeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, shape);

        // Combine the commands
        CompoundCommand compoundCommand = new CompoundCommand();
        compoundCommand.append(operationCommand);
        compoundCommand.append(shapeCommand);
        return compoundCommand;
    }

    /**
     * Creates a command for creating a {@link Parameter} in a {@link Type}.
     * <p>
     * The command adds the new parameter to the semantic model and its shape to the
     * diagram.
     *
     * @param createNodeOperation The create node operation.
     * @return The compound command to create the parameter and its visual
     *         representation.
     */
    protected Command createParameterCommand(CreateNodeOperation createNodeOperation) {
        Operation parentOperation = getParentOperation(createNodeOperation);
        EditingDomain editingDomain = modelState.getEditingDomain();
        Diagram diagram = modelState.getNotationModel();

        // Create the parameter model element
        Parameter parameter = CromFactory.eINSTANCE.createParameter();
        parameter.setId(UUID.randomUUID().toString());
        parameter.setName("newParameter");
        parameter.setType(getStringType());

        // Command to add the operation to the type
        Command parameterCommand = AddCommand.create(editingDomain, parentOperation,
                CromPackage.Literals.OPERATION__PARAMS, parameter);

        // Create the visual shape for the operation
        Shape shape = createShape(parameter);
        Command shapeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, shape);

        // Combine the commands
        CompoundCommand compoundCommand = new CompoundCommand();
        compoundCommand.append(parameterCommand);
        compoundCommand.append(shapeCommand);
        return compoundCommand;
    }

    /**
     * Determines the parent {@link Type} from the operation.
     * <p>
     * Resolves the container ID from the operation to the corresponding Type
     * element in the model.
     *
     * @param operation The create node operation.
     * @return The parent Type.
     * @throws GLSPServerException if the container cannot be found or is not a
     *                             Type.
     */
    protected Type getParent(CreateNodeOperation operation) {
        String containerId = operation.getContainerId();
        return modelState.getIndex().getEObject(containerId, Type.class)
                .orElseThrow(() -> new GLSPServerException("Container not found: " + containerId));
    }

    /**
     * Determines the parent {@link Type} from the operation.
     * <p>
     * Resolves the container ID from the operation to the corresponding Type
     * element in the model.
     *
     * @param createNodeOperation The create node operation.
     * @return The parent Type.
     * @throws GLSPServerException if the container cannot be found or is not a
     *                             Type.
     */
    protected Operation getParentOperation(CreateNodeOperation createNodeOperation) {
        String containerId = createNodeOperation.getContainerId();
        return modelState.getIndex().getEObject(containerId, Operation.class)
                .orElseThrow(() -> new GLSPServerException("Container not found: " + containerId));
    }

    /**
     * Creates the visual {@link Shape} for a {@link TypedElement} (Attribute or
     * Operation).
     *
     * @param typedElement The semantic model element (Attribute or Operation).
     * @return The created Shape instance representing the feature in the notation
     *         model.
     */
    protected Shape createShape(TypedElement typedElement) {
        String elementId = idGenerator.getOrCreateId(typedElement);
        Shape shape = NotationFactory.eINSTANCE.createShape();
        SemanticElementReference reference = NotationFactory.eINSTANCE.createSemanticElementReference();
        reference.setElementId(elementId);
        shape.setSemanticElement(reference);
        return shape;
    }

    /**
     * Gets a basic string {@link RigidType} for the attribute or operation.
     * <p>
     * Ensures that the "String" type is available and returns it for use as the
     * default type.
     *
     * @return The RigidType representing "String".
     */
    private RigidType getStringType() {
        return rigidTypeService.getCommonType("String");
    }

    /**
     * Returns the label for this handler, used in the palette.
     *
     * @return The label "Add Feature".
     */
    @Override
    public String getLabel() {
        return "Add Feature";
    }
}
