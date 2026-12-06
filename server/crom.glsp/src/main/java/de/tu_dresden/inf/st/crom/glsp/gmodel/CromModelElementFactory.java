/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.gmodel;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.glsp.graph.DefaultTypes;
import org.eclipse.glsp.graph.GCompartment;
import org.eclipse.glsp.graph.GLabel;
import org.eclipse.glsp.graph.GNode;
import org.eclipse.glsp.graph.GShapeElement;
import org.eclipse.glsp.graph.builder.impl.GCompartmentBuilder;
import org.eclipse.glsp.graph.builder.impl.GLabelBuilder;
import org.eclipse.glsp.graph.builder.impl.GLayoutOptions;
import org.eclipse.glsp.graph.builder.impl.GNodeBuilder;
import org.eclipse.glsp.graph.builder.impl.GShapePrerenderedElementBuilder;
import org.eclipse.glsp.graph.util.GConstants;
import org.eclipse.glsp.server.emf.model.notation.Shape;
import org.eclipse.glsp.server.emf.notation.util.NotationUtil;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.utils.CromGModelIdSuffix;
import de.tu_dresden.inf.st.crom.glsp.utils.CromIdUtil;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

public class CromModelElementFactory extends AbstractGModelFactory<ModelElement, GNode> {
        private static final String BACKGROUND_COLOR_PREFIX = "crom-background-color:";

        @Inject
        protected CromTypedElementFactory typedElementFactory;

        @Inject
        protected CromRelationFactory relationFactory;

        /**
         * Creates a GNode for a given CROM model element, dispatching to the
         * appropriate node creation method
         * based on the element's type.
         *
         * @param modelElement The CROM model element.
         * @return The corresponding GNode, or null if the element type is not
         *         supported.
         */
        @Override
        protected GNode create(ModelElement modelElement) {
                return switch (modelElement.eClass().getName()) {
                        case "NaturalType" -> createNaturalType((NaturalType) modelElement);
                        case "DataType" -> createDataType((DataType) modelElement);
                        case "CompartmentType" -> createCompartmentType((CompartmentType) modelElement);
                        default -> null;
                };
        }

        /**
         * Creates a GNode representing a NaturalType in the diagram.
         *
         * @param node The NaturalType model element.
         * @return The constructed GNode.
         */
        private GNode createNaturalType(final NaturalType node) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.NATURAL_TYPE)
                                .id(idGenerator.getOrCreateId(node))
                                .addCssClass("natural-type-node")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .add(buildHeader(node))
                                .add(buildAttributeCompartment(node))
                                .add(buildOperationsCompartment(node));

                applyShapeData(node, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Creates a GNode representing a DataType in the diagram.
         *
         * @param node The DataType model element.
         * @return The constructed GNode.
         */
        private GNode createDataType(final DataType node) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.DATA_TYPE)
                                .id(idGenerator.getOrCreateId(node))
                                .addCssClass("data-type-node")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .add(buildHeader(node))
                                .add(buildAttributeCompartment(node))
                                .add(buildOperationsCompartment(node));

                applyShapeData(node, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Creates a GNode representing a CompartmentType in the diagram, including its
         * roles.
         *
         * @param node The CompartmentType model element.
         * @return The constructed GNode.
         */
        private GNode createCompartmentType(final CompartmentType node) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.COMPARTMENT_TYPE)
                                .id(idGenerator.getOrCreateId(node))
                                .addCssClass("compartment-type-node")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .add(buildHeader(node))
                                .add(buildAttributeCompartment(node))
                                .add(buildOperationsCompartment(node))
                                .add(buildRoleCompartment(node));

                // Add relations
                node.getRelationships().stream()
                                .map(relationFactory::create)
                                .filter(Objects::nonNull)
                                .forEachOrdered(nodeBuilder::add);

                node.getConstraints().stream()
                                .map(relationFactory::create)
                                .filter(Objects::nonNull)
                                .forEachOrdered(nodeBuilder::add);

                node.getFulfillments().stream()
                                .map(relationFactory::create)
                                .filter(Objects::nonNull)
                                .forEachOrdered(nodeBuilder::add);

                applyShapeData(node, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Builds the header compartment for a type node, including the name label.
         *
         * @param type The type for which to build the header.
         * @return The header GCompartment.
         */
        private GCompartment buildHeader(final Type type) {
                GLabel headerLabel = new GLabelBuilder(CromModelTypes.HEADER_NAME)
                                .id(CromIdUtil.createId(type.getId(), CromGModelIdSuffix.HEADER_LABEL))
                                .text(type.getName())
                                .build();
                if (type instanceof DataType) {
                        headerLabel.getCssClasses().add("bold-cursive-title");
                } else {
                        headerLabel.getCssClasses().add("bold-title");
                }
                return new GCompartmentBuilder(DefaultTypes.COMPARTMENT_HEADER)
                                .id(CromIdUtil.createId(type.getId(), CromGModelIdSuffix.HEADER))
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .hAlign(GConstants.HAlign.CENTER)
                                                .paddingTop(4)
                                                .paddingLeft(4)
                                                .paddingRight(4)
                                                .paddingBottom(4.0)
                                                .resizeContainer(true))
                                .add(headerLabel)
                                .build();
        }

        /**
         * Builds the attribute compartment for a type node, containing all attribute
         * elements.
         *
         * @param type The type for which to build the attribute compartment.
         * @return The attribute GCompartment.
         */
        private GCompartment buildAttributeCompartment(final Type type) {
                String hAlign = type instanceof CompartmentType || type instanceof RoleType
                                ? GConstants.HAlign.CENTER
                                : GConstants.HAlign.LEFT;
                boolean isEmpty = type.getAttributes().isEmpty();

                GCompartmentBuilder compartmentBuilder = new GCompartmentBuilder(DefaultTypes.COMPARTMENT)
                                .id(CromIdUtil.createId(type.getId(), CromGModelIdSuffix.COMP_ATTRIBUTES))
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .hAlign(hAlign)
                                                .paddingTop(isEmpty ? 0 : 4)
                                                .paddingLeft(isEmpty ? 0 : 4)
                                                .paddingRight(isEmpty ? 0 : 4)
                                                .paddingBottom(isEmpty ? 0 : 4.0)
                                                .vGap(isEmpty ? 0 : 2)
                                                .resizeContainer(true));

                if (isEmpty) {
                        compartmentBuilder.add(buildFillerCompartment());
                } else {
                        compartmentBuilder.addAll(type.getAttributes().stream()
                                        .map(typedElementFactory::create).toList());
                }
                return compartmentBuilder.build();
        }

        /**
         * Builds the operations compartment for a type node, containing all operation
         * elements.
         *
         * @param type The type for which to build the operations' compartment.
         * @return The operations GCompartment.
         */
        private GCompartment buildOperationsCompartment(final Type type) {
                String hAlign = type instanceof CompartmentType || type instanceof RoleType
                                ? GConstants.HAlign.CENTER
                                : GConstants.HAlign.LEFT;
                boolean isEmpty = type.getOperations().isEmpty();

                GCompartmentBuilder compartmentBuilder = new GCompartmentBuilder(DefaultTypes.COMPARTMENT)
                                .id(CromIdUtil.createId(type.getId(), CromGModelIdSuffix.COMP_OPERATIONS))
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .hAlign(hAlign)
                                                .paddingTop(isEmpty ? 0 : 4)
                                                .paddingLeft(isEmpty ? 0 : 4)
                                                .paddingRight(isEmpty ? 0 : 4)
                                                .paddingBottom(isEmpty ? 0 : 4.0)
                                                .vGap(isEmpty ? 0 : 2)
                                                .resizeContainer(true));

                if (isEmpty) {
                        compartmentBuilder.add(buildFillerCompartment());
                } else {
                        compartmentBuilder.addAll(type.getOperations().stream()
                                        .map(typedElementFactory::create).toList());
                }
                return compartmentBuilder.build();
        }

        /**
         * Builds the role compartment for a CompartmentType node, containing all roles
         * and role groups.
         *
         * @param compartmentType The CompartmentType for which to build the role
         *                        compartment.
         * @return The role GCompartment.
         */
        private GCompartment buildRoleCompartment(final CompartmentType compartmentType) {
                boolean isEmpty = compartmentType.getParts().isEmpty();
                Map<String, Object> layoutOptions = new GLayoutOptions()
                                .hAlign(GConstants.HAlign.LEFT)
                                .vAlign(GConstants.VAlign.TOP)
                                .paddingTop(isEmpty ? 0 : 8)
                                .paddingLeft(isEmpty ? 0 : 8)
                                .paddingRight(isEmpty ? 0 : 8)
                                .resizeContainer(true);
                layoutOptions.put("vGrab", true);
                layoutOptions.put("hGrab", true);
                GCompartmentBuilder compartmentBuilder = new GCompartmentBuilder(CromModelTypes.STRUCTURED_COMPARTMENT)
                                .id(CromIdUtil.createId(compartmentType.getId(), CromGModelIdSuffix.COMP_ROLES))
                                .layout(GConstants.Layout.FREEFORM)
                                .layoutOptions(layoutOptions);

                if (isEmpty) {
                        compartmentBuilder.add(buildFillerCompartment());
                } else {
                        compartmentBuilder.addAll(compartmentType.getParts().stream()
                                        .map(this::createPartBasedAbstractRoleNode).toList());
                }
                return compartmentBuilder.build();
        }

        /**
         * Builds a filler compartment used to maintain layout when no elements are
         * present.
         * This compartment contains a small invisible rectangle to ensure proper
         * spacing.
         *
         * @return The filler GCompartment.
         */
        private GCompartment buildFillerCompartment() {
                return new GCompartmentBuilder(DefaultTypes.COMPARTMENT)
                                .id(UUID.randomUUID().toString())
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .prefHeight(4)
                                                .prefWidth(4))
                                .add(new GShapePrerenderedElementBuilder(DefaultTypes.SHAPE_PRE_RENDERED)
                                                .id(UUID.randomUUID().toString())
                                                .code("<rect width='4' height='4' fill='none'/>")
                                                .build())
                                .build();
        }

        /**
         * Creates a GNode for an abstract role type (RoleType or RoleGroup) based on
         * the given part.
         *
         * @param part The part referencing the role.
         * @return The corresponding GNode, or null if the role type is not supported.
         */
        private GNode createPartBasedAbstractRoleNode(Part part) {
                AbstractRole role = part.getRole();
                return switch (role.eClass().getName()) {
                        case "RoleType" -> createRoleType((RoleType) role, part.getLower(), part.getUpper());
                        case "RoleGroup" -> createRoleGroup((RoleGroup) role, part.getLower(), part.getUpper());
                        default -> null;
                };
        }

        /**
         * Creates a GNode for an abstract role type (RoleType or RoleGroup) based on
         * the given role group element.
         *
         * @param roleGroupElement The role group element referencing the role.
         * @return The corresponding GNode, or null if the role type is not supported.
         */
        private GShapeElement createRoleGroupElementBasedAbstractRoleNodeCompartment(
                        RoleGroupElement roleGroupElement) {
                AbstractRole role;
                if (roleGroupElement instanceof AbstractRoleRef ref) {
                        role = ref.getRef();
                } else if (roleGroupElement instanceof AbstractRole abstractRole) {
                        role = abstractRole;
                } else {
                        throw new IllegalArgumentException(
                                        "Unknown role element type: " + roleGroupElement.getClass().getName());
                }
                return switch (role.eClass().getName()) {
                        case "RoleType" -> createRoleType((RoleType) role);
                        case "RoleGroup" -> createRoleGroup((RoleGroup) role);
                        default -> null;
                };
        }

        /**
         * Creates a GNode for a RoleType, including its header, attributes, and
         * operations.
         *
         * @param role The RoleType model element.
         * @return The constructed GNode.
         */
        private GNode createRoleType(RoleType role) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.ROLE_TYPE)
                                .id(idGenerator.getOrCreateId(role))
                                .addCssClass("role-type-node")
                                .addCssClass("no-multiplicity")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .vGap(0)
                                                .hGap(0)
                                                .resizeContainer(true))
                                .add(buildHeader(role))
                                .add(buildAttributeCompartment(role))
                                .add(buildOperationsCompartment(role));

                applyShapeData(role, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Creates a GNode for a RoleType, including its header, attributes, operations
         * and multiplicity.
         *
         * @param role  The RoleType model element.
         * @param lower The lower multiplicity bound.
         * @param upper The upper multiplicity bound.
         * @return The constructed GNode.
         */
        private GNode createRoleType(RoleType role, int lower, int upper) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.ROLE_TYPE)
                                .id(idGenerator.getOrCreateId(role))
                                .addCssClass("role-type-node")
                                .addCssClass("has-multiplicity")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .vGap(0)
                                                .hGap(0)
                                                .resizeContainer(true))
                                .add(buildHeader(role))
                                .add(buildAttributeCompartment(role))
                                .add(buildOperationsCompartment(role))
                                .add(buildRolePartAmountLabel(role, lower, upper));

                applyShapeData(role, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Creates a GNode for a RoleGroup.
         * <p>
         * Currently not implemented.
         *
         * @param roleGroup The RoleGroup model element.
         * @return Always returns null.
         */
        private GNode createRoleGroup(RoleGroup roleGroup) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.ROLE_GROUP)
                                .id(idGenerator.getOrCreateId(roleGroup))
                                .addCssClass("role-group-node")
                                .addCssClass("no-multiplicity")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .vGap(0)
                                                .hGap(0)
                                                .resizeContainer(true))
                                .add(buildRoleGroupHeader(roleGroup))
                                .add(buildSubRolesCompartment(roleGroup));

                applyShapeData(roleGroup, nodeBuilder);
                return nodeBuilder.build();
        }

        /**
         * Creates a GNode for a RoleGroup.
         * <p>
         * Currently not implemented.
         *
         * @param roleGroup The RoleGroup model element.
         * @param lower     The lower multiplicity bound.
         * @param upper     The upper multiplicity bound.
         * @return Always returns null.
         */
        private GNode createRoleGroup(RoleGroup roleGroup, int lower, int upper) {
                GNodeBuilder nodeBuilder = new GNodeBuilder(CromModelTypes.ROLE_GROUP)
                                .id(idGenerator.getOrCreateId(roleGroup))
                                .addCssClass("role-group-node")
                                .addCssClass("has-multiplicity")
                                .layout(GConstants.Layout.VBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .vGap(0)
                                                .hGap(0)
                                                .resizeContainer(true))
                                .add(buildRoleGroupHeader(roleGroup))
                                .add(buildSubRolesCompartment(roleGroup))
                                .add(buildRolePartAmountLabel(roleGroup, lower, upper));

                applyShapeData(roleGroup, nodeBuilder);
                return nodeBuilder.build();
        }

        // Role part amount label
        private GLabel buildRolePartAmountLabel(final AbstractRole role, int lower, int upper) {
                return new GLabelBuilder(CromModelTypes.PART_AMOUNT)
                                .id(CromIdUtil.createId(role.getId(), CromGModelIdSuffix.LABEL_PART_AMOUNT))
                                .text(lower + ".." + (upper == -1 ? "*" : upper))
                                .addCssClass("part-amount-label")
                                .build();
        }

        // RoleGroup header compartment
        private GCompartment buildRoleGroupHeader(final RoleGroup roleGroup) {
                GLabel headerLabel = new GLabelBuilder(CromModelTypes.HEADER_NAME)
                                .id(CromIdUtil.createId(roleGroup.getId(), CromGModelIdSuffix.ROLE_GROUP_NAME_LABEL))
                                .text(roleGroup.getName())
                                .addCssClass("cursive-title")
                                .build();
                GLabel multiplicityLabel = new GLabelBuilder(CromModelTypes.ROLE_GROUP_MULTIPLICITY)
                                .id(CromIdUtil.createId(roleGroup.getId(),
                                                CromGModelIdSuffix.ROLE_GROUP_MULTIPLICITY_LABEL))
                                .text(roleGroup.getLower() + ".."
                                                + (roleGroup.getUpper() == -1 ? "*" : roleGroup.getUpper()))
                                .addCssClass("role-group-multiplicity-label")
                                .addCssClass("cursive-title")
                                .build();
                return new GCompartmentBuilder(DefaultTypes.COMPARTMENT_HEADER)
                                .id(CromIdUtil.createId(roleGroup.getId(), CromGModelIdSuffix.HEADER))
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .hAlign(GConstants.HAlign.CENTER)
                                                .vAlign(GConstants.VAlign.CENTER)
                                                .paddingTop(4)
                                                .paddingLeft(4)
                                                .paddingRight(4)
                                                .paddingBottom(4.0)
                                                .resizeContainer(true))
                                .add(headerLabel)
                                .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                .text(" (")
                                                .build())
                                .add(multiplicityLabel)
                                .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                .text(")")
                                                .build())
                                .build();
        }

        // Sub-roles compartment for RoleGroup
        private GCompartment buildSubRolesCompartment(final RoleGroup roleGroup) {
                Map<String, Object> layoutOptions = new GLayoutOptions()
                                .hAlign(GConstants.HAlign.LEFT)
                                .vAlign(GConstants.VAlign.TOP)
                                .paddingTop(8)
                                .paddingLeft(8)
                                .paddingRight(8)
                                .paddingBottom(8.0)
                                .resizeContainer(true);
                layoutOptions.put("vGrab", true);
                layoutOptions.put("hGrab", true);

                return new GCompartmentBuilder(CromModelTypes.STRUCTURED_COMPARTMENT)
                                .id(CromIdUtil.createId(roleGroup.getId(), CromGModelIdSuffix.COMP_ROLES))
                                .layout(GConstants.Layout.FREEFORM)
                                .layoutOptions(layoutOptions)
                                .addAll(roleGroup.getElements().stream()
                                                .map(this::createRoleGroupElementBasedAbstractRoleNodeCompartment)
                                                .toList())
                                .build();
        }

        /**
         * Applies all layout related data from the shape semantic element to the
         * builder if possible.
         *
         * @param shapeElement element represented by a shape in the notation
         * @param builder      node builder
         */
        protected void applyShapeData(final EObject shapeElement, final GNodeBuilder builder) {
                modelState.getIndex().getNotation(shapeElement, Shape.class)
                                .ifPresent(shape -> {
                                        NotationUtil.applyShapeData(shape, builder);
                                        String notationType = shape.getType();
                                        if (notationType != null && notationType.startsWith(BACKGROUND_COLOR_PREFIX)) {
                                                String color = notationType.substring(BACKGROUND_COLOR_PREFIX.length());
                                                if (color.matches("#[0-9a-fA-F]{6}")) {
                                                        builder.addCssClass("crom-background-color-" + color.substring(1).toLowerCase());
                                                }
                                        }
                                });
        }
}
