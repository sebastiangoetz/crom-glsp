/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.palette;

import java.util.List;
import java.util.Map;

import org.eclipse.glsp.server.actions.TriggerEdgeCreationAction;
import org.eclipse.glsp.server.actions.TriggerNodeCreationAction;
import org.eclipse.glsp.server.features.toolpalette.PaletteItem;
import org.eclipse.glsp.server.features.toolpalette.ToolPaletteItemProvider;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;

/**
 * Supplies grouped tool palette items for the CROM diagram editor in the GLSP
 * framework.
 * <p>
 * Implements the {@link ToolPaletteItemProvider} interface to define the
 * palette structure and content
 * for the graphical editor. The palette is divided into groups for model
 * elements, features, and relations,
 * enabling users to create and connect CROM diagram components efficiently.
 * <p>
 * Each palette item is linked to an action that triggers the creation of a
 * specific node or edge type in the diagram.
 */
public class CromToolPaletteItemProvider implements ToolPaletteItemProvider {

    /**
     * Returns all palette items organized in groups for the CROM diagram editor.
     * <p>
     * The palette is structured into five main groups: elements (model nodes),
     * features (attributes and operations),
     * relations (edges), role constraint relations, and intra relation constraint
     * relations. Each group contains
     * palette items
     * that allow users to create the corresponding diagram elements.
     *
     * @param args Arguments passed from the client, which can be used to customize
     *             the palette (currently unused)
     * @return A list of {@link PaletteItem} objects representing the grouped
     *         palette items for the editor
     */
    @Override
    public List<PaletteItem> getItems(Map<String, String> args) {
        return List.of(
                elements(),
                features(),
                relations(),
                roleConstraintRelations(),
                intraRelationConstraintRelations());
    }

    /**
     * Creates the palette group for model elements in the CROM diagram.
     * <p>
     * This group includes creation tools for natural types, data types, compartment
     * types, and roles.
     *
     * @return A {@link PaletteItem} representing the "Elements" group in the
     *         palette
     */
    private PaletteItem elements() {
        List<PaletteItem> elements = List.of(
                node(CromModelTypes.NATURAL_TYPE, "Natural Type"),
                node(CromModelTypes.DATA_TYPE, "Data Type"),
                node(CromModelTypes.COMPARTMENT_TYPE, "Compartment Type"),
                node(CromModelTypes.ROLE_TYPE, "Role Type"),
                node(CromModelTypes.ROLE_GROUP, "Role Group"));
        return PaletteItem.createPaletteGroup("elements", "Elements", elements, "symbol-property", "A");
    }

    /**
     * Creates the palette group for feature elements in the CROM diagram.
     * <p>
     * This group includes creation tools for attributes, operations and parameters,
     * which can be added to model
     * elements.
     *
     * @return A {@link PaletteItem} representing the "Features" group in the
     *         palette
     */
    private PaletteItem features() {
        List<PaletteItem> features = List.of(
                node(CromModelTypes.ATTRIBUTE, "Attribute"),
                node(CromModelTypes.OPERATION, "Operation"),
                node(CromModelTypes.PARAMETER, "Parameter"));
        return PaletteItem.createPaletteGroup("features", "Features", features, "symbol-property", "B");
    }

    /**
     * Creates the palette group for relation elements in the CROM diagram.
     * <p>
     * This group includes creation tools for default edges, allowing users to
     * connect model elements.
     *
     * @return A {@link PaletteItem} representing the "Relations" group in the
     *         palette
     */
    private PaletteItem relations() {
        List<PaletteItem> relations = List.of(
                edge(CromModelTypes.INHERITANCE, "Inheritance"),
                edge(CromModelTypes.FULFILLMENT, "Fulfillment"),
                edge(CromModelTypes.ASSOCIATION, "Association"),
                edge(CromModelTypes.NATURAL_ASSOCIATION, "Natural Association"));
        return PaletteItem.createPaletteGroup("relations", "Relations", relations, "symbol-property", "C");
    }

    /**
     * Creates the palette group for role constraint relations in the CROM diagram.
     * <p>
     * This group includes creation tools for role constraints, allowing users to
     * connect roles.
     *
     * @return A {@link PaletteItem} representing the "Role Constraints" group in
     *         the palette
     */
    private PaletteItem roleConstraintRelations() {
        List<PaletteItem> roleConstraints = List.of(
                edge(CromModelTypes.ROLE_IMPLICATION, "Role Implication"),
                edge(CromModelTypes.ROLE_EQUIVALENCE, "Role Equivalence"),
                edge(CromModelTypes.ROLE_PROHIBITION, "Role Prohibition"));
        return PaletteItem.createPaletteGroup("role_constraints", "Role Constraints", roleConstraints,
                "symbol-property", "D");
    }

    /**
     * Creates the palette group for intra relation constraint elements in the CROM
     * diagram.
     * <p>
     * This group includes creation tools for intra relation constraints, such as
     * association and relation constraints.
     *
     * @return A {@link PaletteItem} representing the "Intra Relation Constraints"
     *         group in the palette
     */
    private PaletteItem intraRelationConstraintRelations() {
        List<PaletteItem> intraRelationConstraints = List.of(
                edge(CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT, "Irreflexive Constraint"),
                edge(CromModelTypes.CYCLIC_RELATION_CONSTRAINT, "Cyclic Constraint"),
                edge(CromModelTypes.TOTAL_RELATION_CONSTRAINT, "Total Constraint"));
        return PaletteItem.createPaletteGroup("intra_relation_constraints", "Intra Relation Constraints",
                intraRelationConstraints, "symbol-property", "E");
    }

    /**
     * Creates a palette item for node creation.
     * <p>
     * The returned palette item, when selected, triggers the creation of a node of
     * the specified type in the diagram.
     *
     * @param elementTypeId The type ID of the node element to create (see
     *                      {@link CromModelTypes})
     * @param label         The label to display for this palette item
     * @return A {@link PaletteItem} that triggers node creation when selected
     */
    private PaletteItem node(String elementTypeId, String label) {
        return new PaletteItem(elementTypeId, label, new TriggerNodeCreationAction(elementTypeId));
    }

    /**
     * Creates a palette item for edge creation.
     * <p>
     * The returned palette item, when selected, triggers the creation of an edge of
     * the specified type in the diagram.
     *
     * @param elementTypeId The type ID of the edge element to create (see
     *                      {@link CromModelTypes})
     * @param label         The label to display for this palette item
     * @return A {@link PaletteItem} that triggers edge creation when selected
     */
    private PaletteItem edge(String elementTypeId, String label) {
        return new PaletteItem(elementTypeId, label, new TriggerEdgeCreationAction(elementTypeId));
    }

}
