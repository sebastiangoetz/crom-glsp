/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler.abstracts;

import java.util.Optional;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.server.emf.EMFCreateOperationHandler;
import org.eclipse.glsp.server.emf.EMFIdGenerator;
import org.eclipse.glsp.server.emf.model.notation.Diagram;
import org.eclipse.glsp.server.emf.model.notation.Edge;
import org.eclipse.glsp.server.emf.model.notation.NotationElement;
import org.eclipse.glsp.server.emf.model.notation.NotationFactory;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.emf.model.notation.SemanticElementReference;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.operations.CreateEdgeOperation;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;

public abstract class CreateAbstractRelationHandler extends EMFCreateOperationHandler<CreateEdgeOperation> {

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
         * Constructs a handler for the specified element type IDs.
         *
         * @param elementTypeIds The element type IDs this handler supports (e.g., for
         *                       Inheritance, Fulfillment, etc.)
         */
        public CreateAbstractRelationHandler(final String... elementTypeIds) {
                super(elementTypeIds);
        }

        /**
         * Creates a new relation instance based on the given edge creation operation.
         *
         * @param operation The edge creation operation containing source and target
         *                  information.
         * @return The created Relation instance.
         */
        protected abstract Relation createRelation(CreateEdgeOperation operation);

        /**
         * Creates a commands to add the new relation to the semantic model.
         *
         * @param editingDomain The editing domain for executing commands.
         * @param crom          The semantic model (CROM) to which the relation will be
         *                      added.
         * @param newRelation   The new relation to be added.
         * @return The command to add the relation to the model.
         */
        protected abstract Command createRelationCommands(EditingDomain editingDomain, Model crom,
                        Relation newRelation);

        /**
         * Creates the command to add a new relation and its corresponding edge to the
         * model.
         *
         * @param operation The edge creation operation containing source and target
         *                  information.
         * @return An Optional containing the created command, or empty if not
         *         applicable.
         */
        @Override
        public Optional<Command> createCommand(CreateEdgeOperation operation) {
                modelState.getIndex().getEObject(operation.getSourceElementId())
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Source element not found: " + operation.getSourceElementId()));
                modelState.getIndex().getEObject(operation.getTargetElementId())
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Target element not found: " + operation.getTargetElementId()));

                return Optional.of(createRelationAndEdge(operation));
        }

        /**
         * Creates a compound command that adds both the semantic relation and its
         * notation edge to the model.
         *
         * @param operation The edge creation operation containing source and target
         *                  information.
         * @return The compound command to execute both additions.
         */
        protected Command createRelationAndEdge(CreateEdgeOperation operation) {
                Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
                Diagram diagram = modelState.getNotationModel();
                EditingDomain editingDomain = modelState.getEditingDomain();

                if (operation.getSourceElementId().equals(operation.getTargetElementId())) {
                        throw new IllegalArgumentException("Source and target cannot be the same for a relation: "
                                        + operation.getSourceElementId());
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

        /**
         * Creates a notation edge for the given relation and associates it with the
         * source and target elements.
         *
         * @param operation The edge creation operation containing source and target
         *                  information.
         * @param relation  The semantic relation to associate with the edge.
         * @return The created Edge notation element.
         */
        protected Edge createEdge(final CreateEdgeOperation operation, Relation relation) {
                String elementId = idGenerator.getOrCreateId(relation);
                Edge edge = NotationFactory.eINSTANCE.createEdge();

                NotationElement source = modelState.getIndex().getNotation(operation.getSourceElementId())
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Source element not found: " + operation.getSourceElementId()));
                NotationElement target = modelState.getIndex().getNotation(operation.getTargetElementId())
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Target element not found: " + operation.getTargetElementId()));

                edge.setSource(source);
                edge.setTarget(target);

                SemanticElementReference reference = NotationFactory.eINSTANCE.createSemanticElementReference();
                reference.setElementId(elementId);
                edge.setSemanticElement(reference);
                return edge;
        }

        /**
         * Updates the relation targets in the semantic model by adding the relation to
         * the source's outgoing
         * and target's incoming relations.
         *
         * @param relation The relation to update.
         * @return The command that updates the relation targets.
         */
        protected Command updateRelationTargets(Relation relation) {
                EditingDomain editingDomain = modelState.getEditingDomain();

                CompoundCommand compoundCommand = new CompoundCommand();
                RelationTarget source = modelState.getIndex()
                                .getEObject(relation.getSource().getId(), RelationTarget.class)
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Source element not found: " + relation.getSource().getId()));
                compoundCommand.append(AddCommand.create(editingDomain, source,
                                CromPackage.Literals.RELATION_TARGET__OUTGOING, relation));

                RelationTarget target = modelState.getIndex()
                                .getEObject(relation.getTarget().getId(), RelationTarget.class)
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Target element not found: " + relation.getTarget().getId()));
                compoundCommand.append(AddCommand.create(editingDomain, target,
                                CromPackage.Literals.RELATION_TARGET__INCOMING, relation));
                return compoundCommand;
        }
}
