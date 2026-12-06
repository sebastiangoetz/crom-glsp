/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.actions;

import org.eclipse.glsp.server.actions.ResponseAction;

public class TransformationResponseAction extends ResponseAction {
    public static final String KIND = "transformationResponse";
    private String outputFilePath;

    public TransformationResponseAction() {
        super(KIND);
    }

    public String getOutputFilePath() {
        return outputFilePath;
    }

    public void setOutputFilePath(final String outputFilePath) {
        this.outputFilePath = outputFilePath;
    }
}
