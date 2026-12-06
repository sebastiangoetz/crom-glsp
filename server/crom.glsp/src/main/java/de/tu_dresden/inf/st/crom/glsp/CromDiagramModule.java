/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp;

import org.eclipse.glsp.graph.GraphExtension;
import org.eclipse.glsp.server.actions.ActionHandler;
import org.eclipse.glsp.server.di.MultiBinding;
import org.eclipse.glsp.server.diagram.DiagramConfiguration;
import org.eclipse.glsp.server.emf.EMFIdGenerator;
import org.eclipse.glsp.server.emf.EMFSourceModelStorage;
import org.eclipse.glsp.server.emf.idgen.AttributeIdGenerator;
import org.eclipse.glsp.server.emf.notation.EMFNotationDiagramModule;
import org.eclipse.glsp.server.features.core.model.GModelFactory;
import org.eclipse.glsp.server.features.toolpalette.ToolPaletteItemProvider;
import org.eclipse.glsp.server.operations.OperationHandler;

import de.tu_dresden.inf.st.crom.glsp.actions.TransformationActionHandler;
import de.tu_dresden.inf.st.crom.glsp.gmodel.CromGModelFactory;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateAssociationHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateCompartmentTypeHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateDataTypeHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateFulfillmentHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateInheritanceHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateIntraRelationshipConstraintHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateNaturalTypeHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateNaturalAssociationHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateRoleConstraintHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateRoleNodeHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CreateTypeChildElementHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CromChangeRoutingPointsOperationHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CromDeleteNodeHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.CromLabelEditHandler;
import de.tu_dresden.inf.st.crom.glsp.handler.SetBackgroundColorOperationHandler;
import de.tu_dresden.inf.st.crom.glsp.model.CromSourceModelStorage;
import de.tu_dresden.inf.st.crom.glsp.palette.CromToolPaletteItemProvider;

/**
 * The {@code CromDiagramModule} class configures the diagram server for CROM
 * diagrams
 * within the GLSP framework. It binds all required components such as the
 * diagram configuration,
 * model storage, model factory, ID generator, tool palette, and operation
 * handlers.
 * <p>
 * This module ensures that custom handlers and factories specific to CROM are
 * used,
 * and registers all handlers that are necessary for creating, editing, and
 * deleting
 * CROM model elements in the diagram editor.
 */
public class CromDiagramModule extends EMFNotationDiagramModule {

    /**
     * Binds the diagram configuration class for CROM diagrams.
     * Defines which operations are allowed with CROM elements.
     *
     * @return the class implementing the diagram configuration
     */
    @Override
    protected Class<? extends DiagramConfiguration> bindDiagramConfiguration() {
        return CromDiagramConfiguration.class;
    }

    /**
     * Binds the source model storage class for CROM diagrams.
     * Ensures the custom CROM package is registered when loading models.
     *
     * @return the class implementing the source model storage
     */
    @Override
    protected Class<? extends EMFSourceModelStorage> bindSourceModelStorage() {
        return CromSourceModelStorage.class;
    }

    /**
     * Binds the GModel factory for CROM diagrams.
     * Provides a custom factory to convert CROM nodes into G-nodes.
     *
     * @return the class implementing the GModel factory
     */
    @Override
    public Class<? extends GModelFactory> bindGModelFactory() {
        return CromGModelFactory.class;
    }

    /**
     * Binds the EMF ID generator for CROM elements.
     * Uses the AttributeIdGenerator since all elements inherit from Identifiable
     * and have an ID attribute.
     *
     * @return the class implementing the EMF ID generator
     */
    @Override
    protected Class<? extends EMFIdGenerator> bindEMFIdGenerator() {
        // all our elements inherit from Identifiable and have an ID attribute set
        return AttributeIdGenerator.class;
    }

    /**
     * Binds the tool palette item provider for CROM diagrams.
     *
     * @return the class implementing the tool palette item provider
     */
    @Override
    protected Class<? extends ToolPaletteItemProvider> bindToolPaletteItemProvider() {
        return CromToolPaletteItemProvider.class;
    }

    /**
     * Registers all operation handlers that modify the source model.
     * These handlers are responsible for creating, editing, and deleting CROM model
     * elements.
     *
     * @param binding the binding for operation handlers
     */
    @Override
    protected void configureOperationHandlers(final MultiBinding<OperationHandler<?>> binding) {
        super.configureOperationHandlers(binding);

        // Create handlers for adding new elements to the model
        binding.add(CreateNaturalTypeHandler.class);
        binding.add(CreateDataTypeHandler.class);
        binding.add(CreateCompartmentTypeHandler.class);
        binding.add(CreateRoleNodeHandler.class);
        binding.add(CreateTypeChildElementHandler.class);

        binding.add(CreateInheritanceHandler.class);
        binding.add(CreateFulfillmentHandler.class);
        binding.add(CreateAssociationHandler.class);
        binding.add(CreateNaturalAssociationHandler.class);
        binding.add(CreateRoleConstraintHandler.class);
        binding.add(CreateIntraRelationshipConstraintHandler.class);

        // Edit handlers for modifying existing elements
        binding.add(CromChangeRoutingPointsOperationHandler.class);
        binding.add(CromLabelEditHandler.class);
        binding.add(CromDeleteNodeHandler.class);
        binding.add(SetBackgroundColorOperationHandler.class);
    }

    /**
     * Registers action handlers that do not require changes to the source model.
     *
     * @param binding the binding for action handlers
     */
    @Override
    protected void configureActionHandlers(MultiBinding<ActionHandler> binding) {
        super.configureActionHandlers(binding);
        binding.add(TransformationActionHandler.class);
    }

    /**
     * Binds the graph extension for CROM diagrams.
     *
     * @return the class implementing the graph extension
     */
    @Override
    protected Class<? extends GraphExtension> bindGraphExtension() {
        return super.bindGraphExtension();
    }

    /**
     * Returns the diagram type identifier for CROM diagrams.
     *
     * @return the diagram type as a string
     */
    @Override
    public String getDiagramType() {
        return "crom-diagram";
    }

}
