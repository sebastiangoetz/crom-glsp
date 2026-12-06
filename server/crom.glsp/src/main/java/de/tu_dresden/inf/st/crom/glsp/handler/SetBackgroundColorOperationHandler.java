/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.glsp.server.emf.EMFOperationHandler;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.emf.model.notation.Shape;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.types.GLSPServerException;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.operations.SetBackgroundColorOperation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;

public class SetBackgroundColorOperationHandler extends EMFOperationHandler<SetBackgroundColorOperation> {
    // The GLSP notation model has no style property, so this prefix marks colors in its free-form type field.
    private static final String BACKGROUND_COLOR_PREFIX = "crom-background-color:";
    private static final Pattern HEX_COLOR = Pattern.compile("^#[0-9a-fA-F]{6}$");

    @Inject
    protected EMFNotationModelState notationModelState;

    @Override
    public Optional<Command> createCommand(final SetBackgroundColorOperation operation) {
        String color = operation.getColor();
        if (color == null || (!color.isEmpty() && !HEX_COLOR.matcher(color).matches())) {
            throw new GLSPServerException("Invalid background color: " + color);
        }

        var element = notationModelState.getIndex().getEObject(operation.getElementId())
                .orElseThrow(() -> new GLSPServerException("Diagram element not found: " + operation.getElementId()));
        if (!(element instanceof NaturalType || element instanceof CompartmentType || element instanceof RoleType)) {
            throw new GLSPServerException("Background color cannot be set for this diagram element.");
        }

        Shape shape = notationModelState.getIndex().getNotation(operation.getElementId(), Shape.class)
                .orElseThrow(() -> new GLSPServerException("Notation shape not found: " + operation.getElementId()));
        String notationType = color.isEmpty() ? null : BACKGROUND_COLOR_PREFIX + color.toLowerCase(Locale.ROOT);
        return Optional.of(SetCommand.create(
                notationModelState.getEditingDomain(),
                shape,
                NotationPackage.Literals.NOTATION_ELEMENT__TYPE,
                notationType));
    }
}
