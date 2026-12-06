/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.graph.GPoint;
import org.eclipse.glsp.server.emf.EMFOperationHandler;
import org.eclipse.glsp.server.emf.model.notation.Edge;
import org.eclipse.glsp.server.emf.model.notation.NotationPackage;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.operations.ChangeRoutingPointsOperation;
import org.eclipse.glsp.server.types.ElementAndRoutingPoints;

import com.google.inject.Inject;

public class CromChangeRoutingPointsOperationHandler extends EMFOperationHandler<ChangeRoutingPointsOperation> {

    @Inject
    protected EMFNotationModelState modelState;

    @Override
    public Optional<Command> createCommand(ChangeRoutingPointsOperation operation) {
        EditingDomain editingDomain = modelState.getEditingDomain();

        CompoundCommand compoundCommand = new CompoundCommand();
        for (ElementAndRoutingPoints element : operation.getNewRoutingPoints()) {
            modelState.getIndex().getNotation(element.getElementId(), Edge.class)
                    .map(edge -> updateEdge(editingDomain, edge, element))
                    .ifPresent(commands -> commands.forEach(compoundCommand::append));
        }

        return compoundCommand.getCommandList().isEmpty() ? Optional.empty() : Optional.of(compoundCommand);
    }

    protected List<Command> updateEdge(final EditingDomain editingDomain, final Edge edge,
            final ElementAndRoutingPoints elementAndRoutingPoints) {
        List<Command> commands = new ArrayList<>();

        // Clear existing bend points
        if (!edge.getBendPoints().isEmpty()) {
            Command removeBendPointsCommand = SetCommand.create(editingDomain, edge,
                    NotationPackage.Literals.EDGE__BEND_POINTS, EcoreUtil.copyAll(List.of()));
            commands.add(removeBendPointsCommand);
        }

        // Add new bend points
        for (GPoint routingPoint : elementAndRoutingPoints.getNewRoutingPoints()) {
            Command addBendPointCommand = AddCommand.create(editingDomain, edge,
                    NotationPackage.Literals.EDGE__BEND_POINTS, EcoreUtil.copy(routingPoint));
            commands.add(addBendPointCommand);
        }
        return commands;
    }
}
