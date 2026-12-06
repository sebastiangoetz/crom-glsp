/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp;

import java.util.List;

import org.eclipse.glsp.graph.DefaultTypes;
import org.eclipse.glsp.server.diagram.BaseDiagramConfiguration;
import org.eclipse.glsp.server.types.EdgeTypeHint;
import org.eclipse.glsp.server.types.ShapeTypeHint;

/**
 * Provides the diagram configuration for CROM (Compartment Role Object Model)
 * diagrams within the GLSP server.
 * <p>
 * This class defines which node and edge types are available in CROM diagrams,
 * their containment and nesting rules,
 * and which relationships are allowed between elements. The configuration is
 * used by the GLSP server to validate
 * diagram operations, enforce model constraints, and guide the creation of new
 * elements in the editor.
 * <p>
 * The configuration is essential for ensuring that only valid CROM models can
 * be constructed and manipulated
 * through the graphical editor.
 */
public class CromDiagramConfiguration extends BaseDiagramConfiguration {

        @Override
        public List<ShapeTypeHint> getShapeTypeHints() {
                return List.of(
                                new ShapeTypeHint(DefaultTypes.GRAPH, false, false, false, false,
                                                List.of(CromModelTypes.NATURAL_TYPE, CromModelTypes.DATA_TYPE,
                                                                CromModelTypes.COMPARTMENT_TYPE)),

                                new ShapeTypeHint(CromModelTypes.NATURAL_TYPE, true, true, false, false,
                                                List.of(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION)),
                                new ShapeTypeHint(CromModelTypes.DATA_TYPE, true, true, false, false,
                                                List.of(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION)),
                                new ShapeTypeHint(CromModelTypes.COMPARTMENT_TYPE, true, true, true, false,
                                                List.of(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION,
                                                                CromModelTypes.ROLE_TYPE,
                                                                CromModelTypes.ROLE_GROUP)),

                                new ShapeTypeHint(CromModelTypes.ROLE_TYPE, true, true, false, false,
                                                List.of(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION)),
                                new ShapeTypeHint(CromModelTypes.ROLE_GROUP, true, true, true, false,
                                                List.of(CromModelTypes.ATTRIBUTE, CromModelTypes.OPERATION,
                                                                CromModelTypes.ROLE_TYPE,
                                                                CromModelTypes.ROLE_GROUP)),

                                new ShapeTypeHint(CromModelTypes.ATTRIBUTE, false, true, false, false),
                                new ShapeTypeHint(CromModelTypes.OPERATION, false, true, false, false,
                                                List.of(CromModelTypes.PARAMETER)),
                                new ShapeTypeHint(CromModelTypes.PARAMETER, false, true, false, false));
        }

        @Override
        public List<EdgeTypeHint> getEdgeTypeHints() {
                return List.of(
                                new EdgeTypeHint(CromModelTypes.INHERITANCE, true, true, true,
                                                List.of(CromModelTypes.NATURAL_TYPE, CromModelTypes.DATA_TYPE,
                                                                CromModelTypes.COMPARTMENT_TYPE,
                                                                CromModelTypes.ROLE_TYPE),
                                                List.of(CromModelTypes.NATURAL_TYPE, CromModelTypes.DATA_TYPE,
                                                                CromModelTypes.COMPARTMENT_TYPE,
                                                                CromModelTypes.ROLE_TYPE)),

                                new EdgeTypeHint(CromModelTypes.FULFILLMENT, true, true, true,
                                                List.of(CromModelTypes.NATURAL_TYPE, CromModelTypes.DATA_TYPE,
                                                                CromModelTypes.COMPARTMENT_TYPE),
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP)),

                                new EdgeTypeHint(CromModelTypes.ASSOCIATION, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE),
                                                List.of(CromModelTypes.ROLE_TYPE)),
                                new EdgeTypeHint(CromModelTypes.NATURAL_ASSOCIATION, true, true, true,
                                                List.of(CromModelTypes.NATURAL_TYPE),
                                                List.of(CromModelTypes.NATURAL_TYPE)),
                                new EdgeTypeHint(CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE),
                                                List.of(CromModelTypes.ROLE_TYPE)),
                                new EdgeTypeHint(CromModelTypes.CYCLIC_RELATION_CONSTRAINT, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE),
                                                List.of(CromModelTypes.ROLE_TYPE)),
                                new EdgeTypeHint(CromModelTypes.TOTAL_RELATION_CONSTRAINT, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE),
                                                List.of(CromModelTypes.ROLE_TYPE)),

                                new EdgeTypeHint(CromModelTypes.ROLE_IMPLICATION, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP),
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP)),
                                new EdgeTypeHint(CromModelTypes.ROLE_EQUIVALENCE, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP),
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP)),
                                new EdgeTypeHint(CromModelTypes.ROLE_PROHIBITION, true, true, true,
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP),
                                                List.of(CromModelTypes.ROLE_TYPE, CromModelTypes.ROLE_GROUP))

                );
        }

}
