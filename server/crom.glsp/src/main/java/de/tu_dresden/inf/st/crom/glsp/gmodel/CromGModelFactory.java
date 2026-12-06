/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.gmodel;

import java.util.Objects;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.glsp.graph.GGraph;
import org.eclipse.glsp.graph.GModelRoot;
import org.eclipse.glsp.server.emf.model.notation.Diagram;
import org.eclipse.glsp.server.emf.notation.EMFNotationGModelFactory;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;

/**
 * Factory for creating the GModel representation of CROM diagrams in the GLSP
 * framework.
 * <p>
 * In GLSP (Graphical Language Server Platform), the <b>GModel</b> (Graphical
 * Model) is a tree-like structure
 * that describes the graphical elements of a diagram, such as nodes, edges,
 * compartments, and labels.
 * The GModel is derived from the underlying semantic (source) model and is sent
 * to the client to render
 * the diagram. It contains all information necessary for the graphical
 * representation, including layout,
 * style, and hierarchy, but does not contain the full semantic data.
 * <p>
 * This factory transforms CROM model elements into their corresponding GModel
 * elements, ensuring that
 * the diagram accurately reflects the structure and properties of the CROM
 * source model.
 */
public class CromGModelFactory extends EMFNotationGModelFactory {

    @Inject
    protected CromModelElementFactory modelElementFactory;

    @Inject
    protected CromRelationFactory relationFactory;

    /**
     * Populates the root GModel element with graphical children based on the CROM
     * semantic model and notation model.
     * <p>
     * This method is the entry point for building the GModel tree. It adds
     * graphical nodes for all model elements
     * and edges for all relations, excluding hidden elements.
     *
     * @param semanticModel The root semantic model (CROM Model).
     * @param notationModel The notation model containing diagram-specific
     *                      information.
     * @param newRoot       The root GModel element to populate.
     */
    @Override
    protected void fillRootElement(final EObject semanticModel, final Diagram notationModel, final GModelRoot newRoot) {
        Model model = (Model) semanticModel;
        GGraph graph = (GGraph) newRoot;

        if (notationModel.getSemanticElement() != null
                && notationModel.getSemanticElement().getResolvedSemanticElement() != null) {

            model.setId(idGenerator.getOrCreateId(model));

            // Add elements
            model.getElements().stream()
                    .filter(element -> !element.getId().startsWith("hidden")) // Exclude hidden elements
                    .map(modelElementFactory::create)
                    .filter(Objects::nonNull)
                    .forEachOrdered(graph.getChildren()::add);

            // Add relations
            model.getRelations().stream()
                    .filter(relation -> !relation.getId().startsWith("hidden")) // Exclude hidden elements
                    .map(relationFactory::create)
                    .filter(Objects::nonNull)
                    .forEachOrdered(graph.getChildren()::add);
        }
    }
}
