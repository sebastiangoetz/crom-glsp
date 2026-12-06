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
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

public class CreateNaturalAssociationHandler extends CreateAbstractRelationHandler {

    public CreateNaturalAssociationHandler() {
        super(CromModelTypes.NATURAL_ASSOCIATION);
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        Relationship association = CromFactory.eINSTANCE.createRelationship();
        association.setId(UUID.randomUUID().toString());
        association.setName("relatesTo");
        association.setDirection(Direction.UNDIRECTED);

        association.setFirst(createPlace(getNaturalType(operation.getSourceElementId())));
        association.setSecond(createPlace(getNaturalType(operation.getTargetElementId())));

        return association;
    }

    private NaturalType getNaturalType(String elementId) {
        return modelState.getIndex().getEObject(elementId, NaturalType.class)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Element with ID " + elementId + " is not a NaturalType"));
    }

    private Place createPlace(NaturalType naturalType) {
        Place place = CromFactory.eINSTANCE.createPlace();
        place.setId(UUID.randomUUID().toString());
        place.setHolder(naturalType);
        place.setLower(0);
        place.setUpper(1);
        return place;
    }

    @Override
    protected Command createRelationCommands(EditingDomain editingDomain, Model crom, Relation newRelation) {
        return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
    }

    @Override
    public String getLabel() {
        return "Create Natural Association";
    }
}
