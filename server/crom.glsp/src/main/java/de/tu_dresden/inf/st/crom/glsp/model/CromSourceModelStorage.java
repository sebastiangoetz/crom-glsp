/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.model;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.server.emf.notation.EMFNotationSourceModelStorage;
import org.eclipse.glsp.server.features.core.model.RequestModelAction;
import org.eclipse.glsp.server.types.GLSPServerException;
import org.eclipse.glsp.server.utils.ClientOptionsUtil;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;

/**
 * Specialized source model storage for CROM diagrams in the GLSP framework.
 * <p>
 * In GLSP (Graphical Language Server Platform), the <b>source model</b>
 * represents the canonical, semantic model
 * of the diagram, typically stored in an EMF-based format. All diagram
 * operations (such as creation, deletion,
 * and modification of elements) are ultimately reflected in this source model,
 * ensuring consistency and persistence.
 * The source model is distinct from the notation model, which describes the
 * graphical representation.
 * <p>
 * This class extends {@link EMFNotationSourceModelStorage} to provide
 * CROM-specific model loading and resource set
 * configuration. It ensures that the CROM metamodel is registered and that
 * models can be loaded from URIs or file
 * paths.
 * <p>
 * Typical usage involves loading a CROM model from a client-specified URI,
 * registering the CROM package in the resource
 * set,
 * and providing the loaded model for further processing or editing in the GLSP
 * server.
 */
public class CromSourceModelStorage extends EMFNotationSourceModelStorage {

    /**
     * Loads the CROM source model based on the provided {@link RequestModelAction}.
     * <p>
     * This method extracts the source URI from the client options, determines
     * whether it is a URI or a raw file path,
     * and loads the corresponding model resource into the editing domain. The
     * loaded source model serves as the
     * semantic backbone for all diagram operations in the GLSP server.
     *
     * @param action The request model action containing options with the source
     *               URI.
     * @throws GLSPServerException if no source URI is provided in the action
     *                             options.
     */
    @Override
    public void loadSourceModel(final RequestModelAction action) {
        String sourceURI = ClientOptionsUtil.getSourceUri(action.getOptions())
                .orElseThrow(() -> new GLSPServerException("No source URI given to load model!"));

        URI resourceURI;

        if (sourceURI.startsWith("file:/")) {
            // Use as-is if it's already a URI
            resourceURI = URI.createURI(sourceURI);
        } else {
            // Convert raw path to file URI
            resourceURI = URI.createFileURI(sourceURI);
        }

        EditingDomain editingDomain = getOrCreateEditingDomain();
        doLoadSourceModel(editingDomain.getResourceSet(), resourceURI, action);
    }

    /**
     * Configures the given {@link ResourceSet} by registering the CROM package.
     * <p>
     * This ensures that all CROM model elements can be correctly deserialized and
     * referenced within the resource set.
     * The method first registers the CROM package using its namespace URI, then
     * delegates to the superclass to perform
     * any additional setup required for EMF notation models.
     *
     * @param resourceSet The resource set to be configured.
     * @return The configured resource set, ready for loading CROM models.
     */
    @Override
    protected ResourceSet setupResourceSet(final ResourceSet resourceSet) {
        resourceSet.getPackageRegistry().put(CromPackage.eINSTANCE.getNsURI(), CromPackage.eINSTANCE);
        return super.setupResourceSet(resourceSet);
    }
}
