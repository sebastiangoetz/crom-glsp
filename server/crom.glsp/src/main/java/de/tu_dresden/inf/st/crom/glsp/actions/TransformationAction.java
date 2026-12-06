/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.actions;

import org.eclipse.glsp.server.actions.RequestAction;

public class TransformationAction extends RequestAction<TransformationResponseAction> {
    public static final String KIND= "transformationRequest";
    private String inputFilePath;
    private String transformationType;

    public TransformationAction() {
        super(KIND);
    }

    public String getInputFilePath() { 
        return inputFilePath; 
    }

    public void setInputFilePath(final String inputFilePath) {
        this.inputFilePath = inputFilePath;
    }

    public TransformationType getTransformationType() {
        for (TransformationType type : TransformationType.values()) {
            if (type.toString().equals(transformationType)) {
                return type;
            }
        }
        return null;
    }

    public void setTransformationType(final TransformationType transformationType) {
        this.transformationType = transformationType.value;
    }

    public enum TransformationType {
        CONTEXTS_JL("Contexts.jl"),
        SCROLL("SCROLL");

        private final String value;

        TransformationType(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return value;
        }
    }
}
