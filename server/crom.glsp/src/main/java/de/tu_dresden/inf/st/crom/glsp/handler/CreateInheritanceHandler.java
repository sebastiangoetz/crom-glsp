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
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

public class CreateInheritanceHandler extends CreateAbstractRelationHandler {

    CreateInheritanceHandler() {
        super(CromModelTypes.INHERITANCE);
    }

    @Override
    protected Relation createRelation(CreateEdgeOperation operation) {
        Type source = modelState.getIndex().getEObject(operation.getSourceElementId(), Type.class).orElseThrow();

        if (source instanceof NaturalType) {
            NaturalInheritance naturalInheritance = CromFactory.eINSTANCE.createNaturalInheritance();
            naturalInheritance.setId(UUID.randomUUID().toString());
            naturalInheritance.setSub((NaturalType) source);
            naturalInheritance.setSuper(
                    modelState.getIndex().getEObject(operation.getTargetElementId(), NaturalType.class).orElseThrow());
            return naturalInheritance;
        } else if (source instanceof DataType) {
            DataInheritance dataInheritance = CromFactory.eINSTANCE.createDataInheritance();
            dataInheritance.setId(UUID.randomUUID().toString());
            dataInheritance.setSub((DataType) source);
            dataInheritance.setSuper(
                    modelState.getIndex().getEObject(operation.getTargetElementId(), DataType.class).orElseThrow());
            return dataInheritance;
        } else if (source instanceof CompartmentType) {
            CompartmentInheritance compartmentInheritance = CromFactory.eINSTANCE.createCompartmentInheritance();
            compartmentInheritance.setId(UUID.randomUUID().toString());
            compartmentInheritance.setSub((CompartmentType) source);
            compartmentInheritance.setSuper(
                    modelState.getIndex().getEObject(operation.getTargetElementId(), CompartmentType.class)
                            .orElseThrow());
            return compartmentInheritance;
        } else if (source instanceof RoleType) {
            RoleInheritance roleInheritance = CromFactory.eINSTANCE.createRoleInheritance();
            roleInheritance.setId(UUID.randomUUID().toString());
            roleInheritance.setSub((RoleType) source);
            roleInheritance.setSuper(
                    modelState.getIndex().getEObject(operation.getTargetElementId(), RoleType.class).orElseThrow());
            return roleInheritance;
        } else {
            throw new IllegalArgumentException(
                    "Invalid source type for inheritance: " + source.getClass().getSimpleName());
        }
    }

    @Override
    protected Command createRelationCommands(EditingDomain editingDomain, Model crom, Relation newRelation) {
        return AddCommand.create(editingDomain, crom, CromPackage.Literals.MODEL__RELATIONS, newRelation);
    }

    @Override
    public String getLabel() {
        return "Create Inheritance";
    }
}
