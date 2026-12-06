/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.UUID;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.glsp.server.operations.CreateEdgeOperation;

import de.tu_dresden.inf.st.crom.glsp.CromModelTypes;
import de.tu_dresden.inf.st.crom.glsp.handler.abstracts.CreateAbstractRelationHandler;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;

public class CreateAssociationHandler extends CreateAbstractRelationHandler {

    CreateAssociationHandler() {
        super(CromModelTypes.ASSOCIATION);
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        Relationship association = CromFactory.eINSTANCE.createRelationship();
        association.setId(UUID.randomUUID().toString());
        association.setName("relatesTo");
        association.setDirection(Direction.UNDIRECTED);

        association.setFirst(createPlace(getRoleType(operation.getSourceElementId())));
        association.setSecond(createPlace(getRoleType(operation.getTargetElementId())));

        return association;
    }

    private RoleType getRoleType(String elementId) {
        return modelState.getIndex().getEObject(elementId, RoleType.class)
                .orElseThrow(() -> new IllegalArgumentException("Element with ID " + elementId + " is not a RoleType"));
    }

    private Place createPlace(RoleType roleType) {
        Place place = CromFactory.eINSTANCE.createPlace();
        place.setId(UUID.randomUUID().toString());
        place.setHolder(roleType);
        place.setLower(0);
        place.setUpper(1);
        return place;
    }

    @Override
    protected Command createRelationCommands(EditingDomain editingDomain, Model crom, Relation newRelation) {
        AbstractRole source = (AbstractRole) newRelation.getSource();
        EObject sourceParent = source.eContainer();
        while (!(sourceParent instanceof CompartmentType sourceCompartment)) {
            sourceParent = sourceParent.eContainer();
        }

        AbstractRole target = (AbstractRole) newRelation.getTarget();
        EObject targetParent = target.eContainer();
        while (!(targetParent instanceof CompartmentType targetCompartment)) {
            targetParent = targetParent.eContainer();
        }

        if (sourceCompartment.equals(targetCompartment)) {
            return AddCommand.create(editingDomain, sourceCompartment,
                    CromPackage.Literals.COMPARTMENT_TYPE__RELATIONSHIPS, newRelation);
        } else {
            return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
        }
    }

    @Override
    public String getLabel() {
        return "Create Association";
    }
}
