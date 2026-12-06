/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.UUID;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.server.operations.CreateEdgeOperation;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.handler.abstracts.CreateAbstractRelationHandler;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

public class CreateFulfillmentHandler extends CreateAbstractRelationHandler {

    CreateFulfillmentHandler() {
        super(CromModelTypes.FULFILLMENT);
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        Fulfillment fulfillment = CromFactory.eINSTANCE.createFulfillment();
        fulfillment.setId(UUID.randomUUID().toString());

        Type sourceModelElement = modelState.getIndex()
                .getEObject(operation.getSourceElementId(), Type.class).orElseThrow(
                        () -> new IllegalArgumentException(
                                "Source element not found: " + operation.getSourceElementId()));
        fulfillment.setFiller(sourceModelElement);

        AbstractRole targetRole = modelState.getIndex()
                .getEObject(operation.getTargetElementId(), AbstractRole.class).orElseThrow(
                        () -> new IllegalArgumentException(
                                "Target element not found: " + operation.getTargetElementId()));
        fulfillment.setFilled(targetRole);

        return fulfillment;
    }

    @Override
    protected Command createRelationCommands(EditingDomain editingDomain, Model crom, Relation newRelation) {
        return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
    }

    @Override
    public String getLabel() {
        return "Create Fulfillment";
    }
}
