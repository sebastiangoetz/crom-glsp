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
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint;

public class CreateRoleConstraintHandler extends CreateAbstractRelationHandler {

    CreateRoleConstraintHandler() {
        super(CromModelTypes.ROLE_IMPLICATION, CromModelTypes.ROLE_EQUIVALENCE, CromModelTypes.ROLE_PROHIBITION);
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        String elementTypeId = operation.getElementTypeId();

        RoleConstraint roleConstraint = switch (elementTypeId) {
            case CromModelTypes.ROLE_IMPLICATION -> CromFactory.eINSTANCE.createRoleImplication();
            case CromModelTypes.ROLE_EQUIVALENCE -> CromFactory.eINSTANCE.createRoleEquivalence();
            case CromModelTypes.ROLE_PROHIBITION -> CromFactory.eINSTANCE.createRoleProhibition();
            default ->
                throw new IllegalArgumentException("Unsupported element type ID for role constraint: " + elementTypeId);
        };

        roleConstraint.setId(UUID.randomUUID().toString());
        roleConstraint.setFirst(getAbstractRole(operation.getSourceElementId()));
        roleConstraint.setSecond(getAbstractRole(operation.getTargetElementId()));

        return roleConstraint;
    }

    private AbstractRole getAbstractRole(String elementId) {
        return modelState.getIndex().getEObject(elementId, AbstractRole.class)
                .orElseThrow(
                        () -> new IllegalArgumentException("Element with ID " + elementId + " is not an AbstractRole"));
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
                    CromPackage.Literals.COMPARTMENT_TYPE__CONSTRAINTS, newRelation);
        } else {
            return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
        }
    }

    @Override
    public String getLabel() {
        return "Create Role Constraint";
    }
}
