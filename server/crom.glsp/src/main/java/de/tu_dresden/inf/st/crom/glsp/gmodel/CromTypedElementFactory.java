/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.gmodel;

import java.util.List;

import org.eclipse.glsp.graph.DefaultTypes;
import org.eclipse.glsp.graph.GCompartment;
import org.eclipse.glsp.graph.GShapeElement;
import org.eclipse.glsp.graph.builder.impl.GCompartmentBuilder;
import org.eclipse.glsp.graph.builder.impl.GLabelBuilder;
import org.eclipse.glsp.graph.builder.impl.GLayoutOptions;
import org.eclipse.glsp.graph.util.GConstants;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.utils.CromGModelIdSuffix;
import de.tu_dresden.inf.st.crom.glsp.utils.CromIdUtil;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement;

public class CromTypedElementFactory extends AbstractGModelFactory<TypedElement, GCompartment> {

        /**
         * Creates a GCompartment for a typed element (Attribute, Operation, or
         * Parameter).
         *
         * @param typedElement The typed element.
         * @return The corresponding GCompartment, or null if the element type is not
         *         supported.
         */
        @Override
        protected GCompartment create(TypedElement typedElement) {
                return switch (typedElement.eClass().getName()) {
                        case "Attribute" -> createAttribute((Attribute) typedElement);
                        case "Operation" -> createOperation((Operation) typedElement);
                        default -> null;
                };
        }

        /**
         * Creates a GCompartment for an Attribute, including its name and type labels.
         *
         * @param attribute The Attribute model element.
         * @return The constructed GCompartment.
         */
        private GCompartment createAttribute(final Attribute attribute) {
                return new GCompartmentBuilder(CromModelTypes.ATTRIBUTE)
                                .id(idGenerator.getOrCreateId(attribute))
                                .addCssClass("attribute-label-compartment")
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_NAME)
                                                .id(CromIdUtil.createId(attribute.getId(),
                                                                CromGModelIdSuffix.FEATURE_NAME_LABEL))
                                                .text(attribute.getName())
                                                .build())
                                .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                .text(" : ")
                                                .build())
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_TYPE)
                                                .id(CromIdUtil.createId(attribute.getId(),
                                                                CromGModelIdSuffix.TYPE_LABEL))
                                                .text(attribute.getType().getName())
                                                .build())
                                .build();
        }

        /**
         * Creates a GCompartment for an Operation, including its name, parameters, and
         * return type.
         *
         * @param operation The Operation model element.
         * @return The constructed GCompartment.
         */
        private GCompartment createOperation(final Operation operation) {
                String params = operation.getParams().stream()
                                .map(param -> param.getName() + " : " + param.getType().getName())
                                .reduce((a, b) -> a + ", " + b)
                                .orElse("");
                GCompartmentBuilder compartmentBuilder = new GCompartmentBuilder(CromModelTypes.OPERATION)
                                .id(idGenerator.getOrCreateId(operation))
                                .addCssClass("operation-label-compartment")
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_NAME)
                                                .id(CromIdUtil.createId(operation.getId(),
                                                                CromGModelIdSuffix.FEATURE_NAME_LABEL))
                                                .text(operation.getName())
                                                .build());
                if (params.isEmpty()) {
                        compartmentBuilder
                                        .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                        .text("() : ")
                                                        .build());
                } else {
                        compartmentBuilder
                                        .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                        .text("(")
                                                        .build())
                                        .add(buildParameterCompartment(operation))
                                        .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                        .text(") : ")
                                                        .build());
                }
                compartmentBuilder
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_TYPE)
                                                .id(CromIdUtil.createId(operation.getId(),
                                                                CromGModelIdSuffix.TYPE_LABEL))
                                                .text(operation.getType().getName())
                                                .build());
                return compartmentBuilder.build();
        }

        /**
         * Builds the parameter compartment for an operation, containing all parameter
         * elements.
         *
         * @param operation The operation for which to build the parameter compartment.
         * @return The parameter GCompartment.
         */
        private GCompartment buildParameterCompartment(final Operation operation) {
                List<GCompartment> parameters = operation.getParams().stream()
                                .map(this::createParameter)
                                .toList();
                List<GShapeElement> paramWithCommas = new java.util.ArrayList<>();
                for (int i = 0; i < parameters.size(); i++) {
                        paramWithCommas.add(parameters.get(i));
                        if (i < parameters.size() - 1) {
                                paramWithCommas.add(new GLabelBuilder(DefaultTypes.LABEL)
                                                .text(", ")
                                                .build());
                        }
                }
                return new GCompartmentBuilder(DefaultTypes.COMPARTMENT)
                                .id(CromIdUtil.createId(operation.getId(), CromGModelIdSuffix.COMP_CHILD))
                                .addCssClass("parameter-compartment")
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions()
                                                .paddingTop(0)
                                                .paddingLeft(0)
                                                .paddingRight(0)
                                                .paddingBottom(0.0)
                                                .resizeContainer(true))
                                .addAll(paramWithCommas)
                                .build();
        }

        /**
         * Creates a GCompartment for a Parameter, including its name and type labels.
         *
         * @param parameter The Parameter model element.
         * @return The constructed GCompartment.
         */
        private GCompartment createParameter(final Parameter parameter) {
                return new GCompartmentBuilder(CromModelTypes.PARAMETER)
                                .id(idGenerator.getOrCreateId(parameter))
                                .addCssClass("parameter-label-compartment")
                                .layout(GConstants.Layout.HBOX)
                                .layoutOptions(new GLayoutOptions().resizeContainer(true))
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_NAME)
                                                .id(CromIdUtil.createId(parameter.getId(),
                                                                CromGModelIdSuffix.FEATURE_NAME_LABEL))
                                                .text(parameter.getName())
                                                .build())
                                .add(new GLabelBuilder(DefaultTypes.LABEL)
                                                .text(" : ")
                                                .build())
                                .add(new GLabelBuilder(CromModelTypes.TYPED_ELEMENT_TYPE)
                                                .id(CromIdUtil.createId(parameter.getId(),
                                                                CromGModelIdSuffix.TYPE_LABEL))
                                                .text(parameter.getType().getName())
                                                .build())
                                .build();
        }
}
