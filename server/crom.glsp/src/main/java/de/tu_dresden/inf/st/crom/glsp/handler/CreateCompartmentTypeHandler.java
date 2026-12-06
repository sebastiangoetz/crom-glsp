/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.handler.abstracts.CreateAbstractModelElementNodeHandler;
import de.tu_dresden.inf.st.crom.glsp.utils.SvgTextWidthCalculator;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement;

/**
 * Handler for creating CompartmentType nodes in a CROM diagram.
 * <p>
 * This handler is responsible for creating both the semantic CompartmentType
 * model element
 * and its corresponding graphical representation when a user adds a
 * CompartmentType node.
 */
public class CreateCompartmentTypeHandler extends CreateAbstractModelElementNodeHandler {

    CreateCompartmentTypeHandler() {
        super(CromModelTypes.COMPARTMENT_TYPE);
    }

    /**
     * Estimates the width of the CompartmentType node shape based on the provided
     * text.
     *
     * @param text The text to be displayed in the node.
     * @return The estimated width in pixels.
     */
    @Override
    protected int estimateShapeWidth(String text) {
        double width = SvgTextWidthCalculator.calculateTextWidth(text, 12, true, false);
        return (int) width + 4; // Adding padding for aesthetics
    }

    /**
     * Returns the default height for the CompartmentType node shape.
     *
     * @return The default height in pixels.
     */
    @Override
    protected int defaultShapeHeight() {
        return 64;
    }

    /**
     * Returns the label for this handler, used in the palette.
     *
     * @return The label "Compartment Type".
     */
    @Override
    public String getLabel() {
        return "Compartment Type";
    }

    /**
     * Creates a new semantic CompartmentType model element.
     *
     * @return The created CompartmentType model element.
     */
    @Override
    public ModelElement createModelElement() {
        return CromFactory.eINSTANCE.createCompartmentType();
    }
}
