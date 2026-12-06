/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.actions;

import de.tu_dresden.inf.st.crom.transformation.CromToContextsJlGenerator;
import org.eclipse.glsp.server.actions.AbstractActionHandler;
import org.eclipse.glsp.server.actions.Action;

import java.net.URI;
import java.util.List;

public class TransformationActionHandler extends AbstractActionHandler<TransformationAction> {

    @Override
    protected List<Action> executeAction(TransformationAction actualAction) {
        try {
            URI inputURI = parseStringToUri(actualAction.getInputFilePath());
            String outputPath = actualAction.getInputFilePath()
                    .replace("workspace", "workspace/out")
                    .replace(".crom", ".jl");
            URI outputURI = parseStringToUri(outputPath);

            switch (actualAction.getTransformationType()) {
                case CONTEXTS_JL -> CromToContextsJlGenerator.generate(inputURI, outputURI);
                default -> throw new IllegalArgumentException("Unsupported transformation type: " + actualAction.getTransformationType());
            }

            TransformationResponseAction responseAction = new TransformationResponseAction();
            responseAction.setOutputFilePath(outputPath);
            responseAction.setResponseId(actualAction.getRequestId());
            return List.of(responseAction);
        } catch (Exception e) {
            return List.of(new TransformationResponseAction());
        }
    }

    private URI parseStringToUri(String path) {
        if (path.startsWith("file://")) {
            return URI.create(path);
        } else if (path.startsWith("/")) {
            return URI.create("file://" + path);
        } else {
            return URI.create(path);
        }
    }
}