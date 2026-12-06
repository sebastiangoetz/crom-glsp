/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.operations;

import org.eclipse.glsp.server.operations.Operation;

public class SetBackgroundColorOperation extends Operation {
    public static final String KIND = "setBackgroundColor";

    private String elementId;
    private String color;

    public SetBackgroundColorOperation() {
        super(KIND);
    }

    public String getElementId() {
        return elementId;
    }

    public void setElementId(final String elementId) {
        this.elementId = elementId;
    }

    public String getColor() {
        return color;
    }

    public void setColor(final String color) {
        this.color = color;
    }
}
