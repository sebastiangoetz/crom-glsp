/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.gmodel;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.glsp.graph.DefaultTypes;
import org.eclipse.glsp.graph.GEdge;
import org.eclipse.glsp.graph.GLabel;
import org.eclipse.glsp.graph.builder.impl.GEdgeBuilder;
import org.eclipse.glsp.graph.builder.impl.GEdgePlacementBuilder;
import org.eclipse.glsp.graph.builder.impl.GLabelBuilder;
import org.eclipse.glsp.graph.util.GConstants;
import org.eclipse.glsp.server.emf.model.notation.Edge;
import org.eclipse.glsp.server.emf.notation.util.NotationUtil;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.utils.CromGModelIdSuffix;
import de.tu_dresden.inf.st.crom.glsp.utils.CromIdUtil;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Cyclic;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Inheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Irreflexive;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleEquivalence;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleImplication;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleProhibition;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Total;

public class CromRelationFactory extends AbstractGModelFactory<Relation, GEdge> {

    /**
     * Creates a GEdge for a Relation between model elements.
     *
     * @param relation The Relation model element.
     * @return The constructed GEdge.
     */
    public GEdge create(final Relation relation) {
        return switch (relation.eClass().getName()) {
            case "NaturalInheritance", "DataInheritance", "CompartmentInheritance", "RoleInheritance" ->
                createInheritanceEdge((Inheritance) relation);
            case "Fulfillment" -> createFulfillmentEdge((Fulfillment) relation);
            case "Relationship" -> createAssociationEdge((Relationship) relation);
            case "RoleImplication" -> createRoleImplicationEdge((RoleImplication) relation);
            case "RoleEquivalence" -> createRoleEquivalenceEdge((RoleEquivalence) relation);
            case "RoleProhibition" -> createRoleProhibitionEdge((RoleProhibition) relation);
            case "Irreflexive" -> createIrreflexiveRelationshipConstraintEdge((Irreflexive) relation);
            case "Cyclic" -> createCyclicRelationshipConstraintEdge((Cyclic) relation);
            case "Total" -> createTotalRelationshipConstraintEdge((Total) relation);
            default -> null;
        };
    }

    private GEdge createInheritanceEdge(final Inheritance inheritance) {
        return buildBasicGEdge(inheritance, CromModelTypes.INHERITANCE, "inheritance-edge");
    }

    private GEdge createFulfillmentEdge(final Fulfillment fulfillment) {
        return buildBasicGEdge(fulfillment, CromModelTypes.FULFILLMENT, "fulfillment-edge");
    }

    private GEdge createRoleImplicationEdge(final RoleImplication roleImplication) {
        return buildBasicGEdge(roleImplication, CromModelTypes.ROLE_IMPLICATION, "role-implication-edge");
    }

    private GEdge createRoleEquivalenceEdge(final RoleEquivalence roleEquivalence) {
        return buildBasicGEdge(roleEquivalence, CromModelTypes.ROLE_EQUIVALENCE, "role-equivalence-edge");
    }

    private GEdge createRoleProhibitionEdge(final RoleProhibition roleProhibition) {
        return buildBasicGEdge(roleProhibition, CromModelTypes.ROLE_PROHIBITION, "role-prohibition-edge");
    }

    private GEdge buildBasicGEdge(final Relation relation, final String type, final String cssClass) {
        GEdgeBuilder edgeBuilder = new GEdgeBuilder(type)
                .id(idGenerator.getOrCreateId(relation))
                .sourceId(idGenerator.getOrCreateId(relation.getSource()))
                .targetId(idGenerator.getOrCreateId(relation.getTarget()))
                .routerKind(GConstants.RouterKind.POLYLINE)
                .addCssClass(cssClass);

        applyEdgeData(relation, edgeBuilder);
        return edgeBuilder.build();
    }

    private GEdge createAssociationEdge(final Relationship association) {
        String edgeType = association.getFirst().getHolder() instanceof NaturalType
                && association.getSecond().getHolder() instanceof NaturalType
                        ? CromModelTypes.NATURAL_ASSOCIATION
                        : CromModelTypes.ASSOCIATION;
        GEdgeBuilder edgeBuilder = new GEdgeBuilder(edgeType)
                .id(idGenerator.getOrCreateId(association))
                .sourceId(idGenerator.getOrCreateId(association.getSource()))
                .targetId(idGenerator.getOrCreateId(association.getTarget()))
                .routerKind(GConstants.RouterKind.POLYLINE)
                .add(createEdgeNameLabel(association))
                .add(createEdgeMultiplicityLabel(association.getFirst(),
                        CromIdUtil.createId(association.getId(), CromGModelIdSuffix.EDGE_FIRST_MULTIPLICITY_LABEL),
                        0.1d))
                .add(createEdgeMultiplicityLabel(association.getSecond(),
                        CromIdUtil.createId(association.getId(), CromGModelIdSuffix.EDGE_SECOND_MULTIPLICITY_LABEL),
                        0.9d))
                .addCssClass("association-edge");

        applyEdgeData(association, edgeBuilder);
        return edgeBuilder.build();
    }

    private GEdge createIrreflexiveRelationshipConstraintEdge(IntraRelationshipConstraint irreflexive) {
        GEdgeBuilder edgeBuilder = new GEdgeBuilder(CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT)
                .id(idGenerator.getOrCreateId(irreflexive))
                .sourceId(idGenerator.getOrCreateId(irreflexive.getSource()))
                .targetId(idGenerator.getOrCreateId(irreflexive.getTarget()))
                .routerKind(GConstants.RouterKind.POLYLINE)
                .add(createRelationshipConstraintLabel(irreflexive))
                .addCssClass("intra-constraint-edge");

        applyEdgeData(irreflexive, edgeBuilder);
        return edgeBuilder.build();
    }

    private GEdge createCyclicRelationshipConstraintEdge(IntraRelationshipConstraint cyclic) {
        GEdgeBuilder edgeBuilder = new GEdgeBuilder(CromModelTypes.CYCLIC_RELATION_CONSTRAINT)
                .id(idGenerator.getOrCreateId(cyclic))
                .sourceId(idGenerator.getOrCreateId(cyclic.getSource()))
                .targetId(idGenerator.getOrCreateId(cyclic.getTarget()))
                .routerKind(GConstants.RouterKind.POLYLINE)
                .add(createRelationshipConstraintLabel(cyclic))
                .addCssClass("intra-constraint-edge");

        applyEdgeData(cyclic, edgeBuilder);
        return edgeBuilder.build();
    }

    private GEdge createTotalRelationshipConstraintEdge(IntraRelationshipConstraint total) {
        GEdgeBuilder edgeBuilder = new GEdgeBuilder(CromModelTypes.TOTAL_RELATION_CONSTRAINT)
                .id(idGenerator.getOrCreateId(total))
                .sourceId(idGenerator.getOrCreateId(total.getSource()))
                .targetId(idGenerator.getOrCreateId(total.getTarget()))
                .routerKind(GConstants.RouterKind.POLYLINE)
                .add(createRelationshipConstraintLabel(total))
                .addCssClass("intra-constraint-edge");

        applyEdgeData(total, edgeBuilder);
        return edgeBuilder.build();
    }

    private GLabel createEdgeNameLabel(Relationship relationship) {
        String name = relationship.getName();
        if (name == null || name.isEmpty()) {
            name = relationship.getSource().getName() + " - " + relationship.getTarget().getName();
        }
        return new GLabelBuilder(CromModelTypes.EDGE_NAME)
                .id(CromIdUtil.createId(relationship.getId(), CromGModelIdSuffix.EDGE_NAME_LABEL))
                .text(name)
                .addCssClass("edge-label")
                .edgePlacement(new GEdgePlacementBuilder()
                        .side(GConstants.EdgeSide.TOP)
                        .position(0.5d)
                        .offset(1.5d)
                        .rotate(false)
                        .build())
                .build();
    }

    private GLabel createRelationshipConstraintLabel(IntraRelationshipConstraint relationship) {
        String text = "";
        if (relationship instanceof Irreflexive) {
            text = "irreflexive";
        } else if (relationship instanceof Cyclic) {
            text = "cyclic";
        } else if (relationship instanceof Total) {
            text = "total";
        }
        return new GLabelBuilder(DefaultTypes.LABEL)
                .id(relationship.getId() + "_label")
                .text(text)
                .addCssClass("edge-label")
                .edgePlacement(new GEdgePlacementBuilder()
                        .side(GConstants.EdgeSide.BOTTOM)
                        .position(0.5d)
                        .offset(1.5d)
                        .rotate(false)
                        .build())
                .build();
    }

    private GLabel createEdgeMultiplicityLabel(Place place, String id, double position) {
        return new GLabelBuilder(CromModelTypes.EDGE_MULTIPLICITY)
                .id(id)
                .text(place.getLower() + ".." + (place.getUpper() == -1 ? "*" : place.getUpper()))
                .addCssClass("edge-label")
                .edgePlacement(new GEdgePlacementBuilder()
                        .side(GConstants.EdgeSide.TOP)
                        .position(position)
                        .offset(1.5d)
                        .rotate(false)
                        .build())
                .build();
    }

    /**
     * Applies all layout related data from the edge semantic element to the builder
     * if possible.
     *
     * @param edgeElement element represented by an edge in the notation
     * @param builder     edge builder
     */
    protected void applyEdgeData(final EObject edgeElement, final GEdgeBuilder builder) {
        modelState.getIndex().getNotation(edgeElement, Edge.class)
                .ifPresent(edge -> NotationUtil.applyEdgeData(edge, builder));
    }
}
