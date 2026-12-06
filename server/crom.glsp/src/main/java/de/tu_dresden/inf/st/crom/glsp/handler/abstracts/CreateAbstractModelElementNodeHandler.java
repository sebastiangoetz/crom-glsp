/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler.abstracts;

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
import org.eclipse.glsp.server.utils.LayoutUtil;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.utils.RigidTypeService;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement;

/**
 * Abstract base handler for creating new model element nodes in a CROM diagram
 * within the GLSP framework.
 * <p>
 * This handler coordinates the creation of both the semantic model element (in
 * the EMF-based source model)
 * and its corresponding graphical representation (shape in the notation model)
 * when a user requests to add a node.
 * <p>
 * Subclasses must implement methods to specify the default shape size, estimate
 * the width based on label text,
 * and instantiate the specific model element type. This handler is typically
 * extended by concrete handlers
 * for each CROM element type (e.g., NaturalType, DataType, CompartmentType).
 * <p>
 * The handler processes {@link CreateNodeOperation} requests, creates the
 * appropriate model element and its
 * visual representation, and adds them to the semantic and notation models
 * respectively, ensuring that
 * the diagram and the underlying model remain synchronized.
 */
public abstract class CreateAbstractModelElementNodeHandler extends EMFCreateOperationHandler<CreateNodeOperation> {

    /**
     * The model state containing both semantic and notation models.
     * Provides access to the current state of the diagram and its underlying model.
     */
    @Inject
    protected EMFNotationModelState modelState;

    /**
     * Generator for unique element IDs.
     * Ensures that each created model element receives a unique identifier.
     */
    @Inject
    protected EMFIdGenerator idGenerator;

    /**
     * Service for registering and resolving rigid types.
     * Used to ensure that common types are available in the model.
     */
    @Inject
    protected RigidTypeService rigidTypeService;

    /**
     * Constructs a handler for the specified element type IDs.
     *
     * @param elementTypeIds The element type IDs this handler supports (e.g., for
     *                       NaturalType, DataType, etc.)
     */
    public CreateAbstractModelElementNodeHandler(final String... elementTypeIds) {
        super(elementTypeIds);
    }

    /**
     * Returns the default height for the created shape.
     * Subclasses must specify the standard height for their node type.
     *
     * @return The default height in pixels for the node's graphical representation.
     */
    protected abstract int defaultShapeHeight();

    /**
     * Estimates the width for the created shape based on the given text.
     * Subclasses should provide a width estimation algorithm suitable for their
     * node type.
     *
     * @param text The text (usually the name) to be displayed in the node.
     * @return The estimated width in pixels for the node's graphical
     *         representation.
     */
    protected abstract int estimateShapeWidth(String text);

    /**
     * Creates a new semantic model element of the specific type handled by this
     * class.
     * Subclasses must instantiate and return the appropriate model element.
     *
     * @return The created model element instance.
     */
    protected abstract ModelElement createModelElement();

    /**
     * Creates a command that, when executed, adds both the semantic model element
     * and its graphical shape
     * to the respective models. This is the main entry point for handling a create
     * node operation.
     * <p>
     * The command ensures that the new element is added to the semantic model and
     * that its visual
     * representation is added to the notation model at the correct position.
     *
     * @param operation The create node operation from the client.
     * @return An {@link Optional} containing the command to execute, or empty if
     *         creation is not possible.
     */
    @Override
    public Optional<Command> createCommand(final CreateNodeOperation operation) {
        Optional<GPoint> relativeLocation = getRelativeLocation(operation);
        return Optional.of(createElementAndShape(relativeLocation));
    }

    /**
     * Determines the container element (in the GModel) for the new node, based on
     * the operation's container ID.
     * If the container ID is not found, the diagram root is used as the default
     * container.
     *
     * @param operation The create node operation.
     * @return The container {@link GModelElement} for the new node.
     */
    protected GModelElement getContainer(final CreateNodeOperation operation) {
        return modelState.getIndex().get(operation.getContainerId()).orElseGet(modelState::getRoot);
    }

    /**
     * Retrieves the absolute location for the new node from the operation, if
     * provided.
     * This location is typically specified by the client when the user clicks in
     * the diagram.
     *
     * @param operation The create node operation.
     * @return An {@link Optional} containing the absolute position, or empty if not
     *         specified.
     */
    protected Optional<GPoint> getAbsoluteLocation(final CreateNodeOperation operation) {
        return operation.getLocation();
    }

    /**
     * Converts the absolute location from the operation to a position relative to
     * the container.
     * This ensures the node is placed correctly within its parent in the diagram.
     *
     * @param operation The create node operation.
     * @return An {@link Optional} containing the relative position, or empty if not
     *         specified.
     */
    protected Optional<GPoint> getRelativeLocation(final CreateNodeOperation operation) {
        GModelElement container = getContainer(operation);
        return getAbsoluteLocation(operation).map(location -> LayoutUtil.getRelativeLocation(location, container));
    }

    /**
     * Creates both the semantic model element and its visual shape representation,
     * and returns a compound command
     * that adds both to their respective models. Also ensures that common rigid
     * types are registered.
     * <p>
     * The returned command, when executed, will update both the semantic and
     * notation models in a single transaction.
     *
     * @param relativeLocation The optional relative position for the shape in the
     *                         diagram.
     * @return A {@link Command} that, when executed, creates both the model element
     *         and its shape.
     */
    protected Command createElementAndShape(final Optional<GPoint> relativeLocation) {
        rigidTypeService.addCommonTypes();

        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        Diagram diagram = modelState.getNotationModel();
        EditingDomain editingDomain = modelState.getEditingDomain();

        ModelElement newModelElement = createModelElement();
        newModelElement.setId(UUID.randomUUID().toString());
        newModelElement.setName(newModelElement.eClass().getName());

        Command nodeCommand = AddCommand.create(editingDomain, crom,
                CromPackage.Literals.MODEL__ELEMENTS, newModelElement);

        Shape shape = createShape(newModelElement, relativeLocation);
        Command shapeCommand = AddCommand.create(editingDomain, diagram,
                NotationPackage.Literals.DIAGRAM__ELEMENTS, shape);

        CompoundCommand compoundCommand = new CompoundCommand();
        compoundCommand.append(nodeCommand);
        compoundCommand.append(shapeCommand);
        return compoundCommand;
    }

    /**
     * Creates the visual shape for a model element, including its position, size,
     * and semantic reference.
     * The shape is linked to the semantic model element via its unique ID.
     *
     * @param modelElement     The semantic model element for which to create the
     *                         shape.
     * @param relativeLocation The optional relative position for the shape in the
     *                         diagram.
     * @return The created {@link Shape} instance representing the node in the
     *         notation model.
     */
    protected Shape createShape(final ModelElement modelElement, final Optional<GPoint> relativeLocation) {
        String elementId = idGenerator.getOrCreateId(modelElement);
        Shape shape = NotationFactory.eINSTANCE.createShape();
        shape.setPosition(relativeLocation.orElse(GraphUtil.point(0, 0)));
        shape.setSize(GraphUtil.dimension(estimateShapeWidth(modelElement.getName()), defaultShapeHeight()));

        SemanticElementReference reference = NotationFactory.eINSTANCE.createSemanticElementReference();
        reference.setElementId(elementId);
        shape.setSemanticElement(reference);
        return shape;
    }
}
