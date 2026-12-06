/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.handler;

import java.util.Optional;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.edit.command.RemoveCommand;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.glsp.graph.GModelElement;
import org.eclipse.glsp.server.emf.EMFOperationHandler;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;
import org.eclipse.glsp.server.features.directediting.ApplyLabelEditOperation;
import org.eclipse.glsp.server.types.GLSPServerException;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.glsp.utils.CromGModelIdSuffix;
import de.tu_dresden.inf.st.crom.glsp.utils.CromIdUtil;
import de.tu_dresden.inf.st.crom.glsp.utils.RigidTypeService;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement;

/**
 * Handler for editing labels of elements in a CROM diagram.
 * <p>
 * This handler processes label edit operations from the client and updates
 * the corresponding semantic model elements with the new label text or type.
 * <p>
 * Supported label edits include:
 * <ul>
 * <li>Type name (header label)</li>
 * <li>TypedElement name (name label)</li>
 * <li>TypedElement type (type label)</li>
 * </ul>
 * If the label type is not supported or the input is invalid, a
 * {@link GLSPServerException} is thrown.
 */
public class CromLabelEditHandler extends EMFOperationHandler<ApplyLabelEditOperation> {

    /**
     * The model state containing both semantic and notation models.
     */
    @Inject
    protected EMFNotationModelState modelState;

    /**
     * Service for resolving and validating rigid types by name.
     */
    @Inject
    protected RigidTypeService rigidTypeService;

    /**
     * Processes a label edit operation and updates the corresponding semantic model
     * element.
     * <p>
     * Depending on the label type, this method updates the name of a {@link Type}
     * or {@link TypedElement},
     * or sets the type of {@link TypedElement} if a valid rigid type is provided.
     * <p>
     * If the label type is not recognized or the input is invalid, an exception is
     * thrown.
     *
     * @param operation The label edit operation from the client.
     * @return An empty {@link Optional} as the command is executed directly on the
     *         model.
     * @throws GLSPServerException if the label type is unsupported or the input is
     *                             invalid.
     */
    @Override
    public Optional<Command> createCommand(ApplyLabelEditOperation operation) {
        // Retrieve the graphical model element for the label being edited
        GModelElement element = modelState.getIndex().get(operation.getLabelId())
                .orElseThrow(() -> new GLSPServerException("Label not found: " + operation.getLabelId()));

        String inputText = operation.getText();

        // Validate input text
        if (inputText == null || inputText.trim().isEmpty()) {
            throw new GLSPServerException("Label text cannot be empty");
        }

        // Handle header label edits (Type name)
        if (element.getId().endsWith(CromGModelIdSuffix.HEADER_LABEL.toString())) {
            return editHeaderLabel(element, inputText);

            // Handle name label edits (TypedElement name)
        } else if (element.getId().endsWith(CromGModelIdSuffix.FEATURE_NAME_LABEL.toString())) {
            return editFeatureNameLabel(element, inputText);

            // Handle type label edits (TypedElement type)
        } else if (element.getId().endsWith(CromGModelIdSuffix.TYPE_LABEL.toString())) {
            return editFeatureTypeLabel(element, inputText);

            // Handle edge name label edits (Edge name)
        } else if (element.getId().endsWith(CromGModelIdSuffix.EDGE_NAME_LABEL.toString())) {
            return editEdgeNameLabel(element, inputText);

            // Handle edge multiplicity label edits (Edge multiplicity)
        } else if (element.getId().endsWith(CromGModelIdSuffix.EDGE_FIRST_MULTIPLICITY_LABEL.toString()) ||
                element.getId().endsWith(CromGModelIdSuffix.EDGE_SECOND_MULTIPLICITY_LABEL.toString())) {
            return editMultiplicityLabel(element, inputText);

            // Handle part amount label edits (Part amount)
        } else if (element.getId().endsWith(CromGModelIdSuffix.LABEL_PART_AMOUNT.toString())) {
            return editPartAmountLabel(element, inputText);

            // Handle role group name label
        } else if (element.getId().endsWith(CromGModelIdSuffix.ROLE_GROUP_NAME_LABEL.toString())) {
            return editRoleGroupNameLabel(element, inputText);

            // Handle role group multiplicity label edits
        } else if (element.getId().endsWith(CromGModelIdSuffix.ROLE_GROUP_MULTIPLICITY_LABEL.toString())) {
            return editRoleGroupMultiplicityLabel(element, inputText);

        } else {
            // Unsupported label type
            throw new GLSPServerException("Unsupported label type for editing: " + element.getType());
        }
    }

    private Optional<Command> editHeaderLabel(GModelElement element, String inputText) {
        CompoundCommand compoundCommand = new CompoundCommand();

        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(), CromGModelIdSuffix.HEADER_LABEL);
        Type type = modelState.getIndex().getEObject(reducedElementId, Type.class).orElseThrow(
                () -> new GLSPServerException("Type not found: " + reducedElementId));
        compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), type.eContainer(),
                CromPackage.Literals.MODEL__ELEMENTS, type));

        type.setName(inputText);
        compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), type.eContainer(),
                CromPackage.Literals.MODEL__ELEMENTS, type));

        return Optional.of(compoundCommand);
    }

    private Optional<Command> editFeatureNameLabel(GModelElement element, String inputText) {
        CompoundCommand compoundCommand = new CompoundCommand();

        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(), CromGModelIdSuffix.FEATURE_NAME_LABEL);
        TypedElement typedElement = modelState.getIndex().getEObject(reducedElementId, TypedElement.class).orElseThrow(
                () -> new GLSPServerException("TypedElement not found: " + reducedElementId));
        if (typedElement instanceof Attribute) {
            compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.TYPE__ATTRIBUTES, typedElement));
        } else if (typedElement instanceof Operation) {
            compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.TYPE__OPERATIONS, typedElement));
        } else if (typedElement instanceof Parameter) {
            compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.OPERATION__PARAMS, typedElement));
        } else {
            throw new GLSPServerException(
                    "Unsupported TypedElement type for name edit: " + typedElement.getClass().getSimpleName());
        }

        typedElement.setName(inputText);

        if (typedElement instanceof Attribute) {
            compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.TYPE__ATTRIBUTES, inputText));
        } else if (typedElement instanceof Operation) {
            compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.TYPE__OPERATIONS, inputText));
        } else {
            compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.OPERATION__PARAMS, inputText));
        }

        return Optional.of(compoundCommand);
    }

    private Optional<Command> editFeatureTypeLabel(GModelElement element, String inputText) {
        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(), CromGModelIdSuffix.TYPE_LABEL);
        TypedElement typedElement = modelState.getIndex().getEObject(reducedElementId, TypedElement.class).orElseThrow(
                () -> new GLSPServerException("TypedElement not found: " + reducedElementId));

        // Validate and set the new rigid type
        Optional<RigidType> type = rigidTypeService.getRigidType(inputText);
        if (type.isPresent()) {
            typedElement.setType(type.get());
            return Optional.of(SetCommand.create(modelState.getEditingDomain(), typedElement.eContainer(),
                    CromPackage.Literals.TYPED_ELEMENT__TYPE, type.get()));
        } else {
            throw new GLSPServerException("Invalid rigid type: " + inputText);
        }
    }

    private Optional<Command> editEdgeNameLabel(GModelElement element, String inputText) {
        CompoundCommand compoundCommand = new CompoundCommand();

        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(), CromGModelIdSuffix.EDGE_NAME_LABEL);
        Relationship relationship = modelState.getIndex().getEObject(reducedElementId, Relationship.class).orElseThrow(
                () -> new GLSPServerException("Relationship not found: " + reducedElementId));
        compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), relationship.eContainer(),
                CromPackage.Literals.MODEL__RELATIONS, inputText));

        relationship.setName(inputText);
        compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), relationship.eContainer(),
                CromPackage.Literals.MODEL__RELATIONS, relationship));

        return Optional.of(compoundCommand);
    }

    private Optional<Command> editMultiplicityLabel(GModelElement element, String inputText) {
        boolean isFirstMultiplicity = element.getId()
                .endsWith(CromGModelIdSuffix.EDGE_FIRST_MULTIPLICITY_LABEL.toString());

        Place place;
        if (isFirstMultiplicity) {
            String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(),
                    CromGModelIdSuffix.EDGE_FIRST_MULTIPLICITY_LABEL);
            Relationship relationship = modelState.getIndex().getEObject(reducedElementId, Relationship.class)
                    .orElseThrow(
                            () -> new GLSPServerException("Relationship not found: " + reducedElementId));
            place = relationship.getFirst();
        } else {
            String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(),
                    CromGModelIdSuffix.EDGE_SECOND_MULTIPLICITY_LABEL);
            Relationship relationship = modelState.getIndex().getEObject(reducedElementId, Relationship.class)
                    .orElseThrow(
                            () -> new GLSPServerException("Relationship not found: " + reducedElementId));
            place = relationship.getSecond();
        }

        // Validate multiplicity input
        Integer[] multiplicityParts = parseMultiplicity(inputText);
        place.setLower(multiplicityParts[0]);
        place.setUpper(multiplicityParts[1]);

        if (isFirstMultiplicity) {
            return Optional.of(SetCommand.create(modelState.getEditingDomain(), place.eContainer(),
                    CromPackage.Literals.RELATIONSHIP__FIRST, place));
        } else {
            return Optional.of(SetCommand.create(modelState.getEditingDomain(), place.eContainer(),
                    CromPackage.Literals.RELATIONSHIP__SECOND, place));
        }
    }

    private Optional<Command> editPartAmountLabel(GModelElement element, String inputText) {
        CompoundCommand compoundCommand = new CompoundCommand();

        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(), CromGModelIdSuffix.LABEL_PART_AMOUNT);
        AbstractRole role = modelState.getIndex().getEObject(reducedElementId, AbstractRole.class).orElseThrow(
                () -> new GLSPServerException("Abstract Role not found: " + reducedElementId));

        // Get eContainer which must be a Part object
        Part part = (Part) role.eContainer();
        compoundCommand.append(RemoveCommand.create(modelState.getEditingDomain(), part.eContainer(),
                CromPackage.Literals.COMPARTMENT_TYPE__PARTS, part));

        // Validate and parse the input text for part amount
        Integer[] multiplicityParts = parseMultiplicity(inputText);
        part.setLower(multiplicityParts[0]);
        part.setUpper(multiplicityParts[1]);

        compoundCommand.append(AddCommand.create(modelState.getEditingDomain(), part.eContainer(),
                CromPackage.Literals.COMPARTMENT_TYPE__PARTS, part));

        return Optional.of(compoundCommand);
    }

    private Optional<Command> editRoleGroupNameLabel(GModelElement element, String inputText) {
        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(),
                CromGModelIdSuffix.ROLE_GROUP_NAME_LABEL);
        RoleGroup roleGroup = modelState.getIndex().getEObject(reducedElementId, RoleGroup.class).orElseThrow(
                () -> new GLSPServerException("RoleGroup not found: " + reducedElementId));

        // Set the new name for the role group
        roleGroup.setName(inputText);

        return Optional.of(SetCommand.create(modelState.getEditingDomain(), roleGroup.eContainer(),
                CromPackage.Literals.PART__ROLE, roleGroup));
    }

    private Optional<Command> editRoleGroupMultiplicityLabel(GModelElement element, String inputText) {
        String reducedElementId = CromIdUtil.getIdWithoutSuffix(element.getId(),
                CromGModelIdSuffix.ROLE_GROUP_MULTIPLICITY_LABEL);
        RoleGroup roleGroup = modelState.getIndex().getEObject(reducedElementId, RoleGroup.class).orElseThrow(
                () -> new GLSPServerException("RoleGroup not found: " + reducedElementId));

        // Validate and parse the input text for part amount
        Integer[] multiplicityParts = parseMultiplicity(inputText);
        roleGroup.setLower(multiplicityParts[0]);
        roleGroup.setUpper(multiplicityParts[1]);

        return Optional.of(SetCommand.create(modelState.getEditingDomain(), roleGroup.eContainer(),
                CromPackage.Literals.PART__ROLE, roleGroup));
    }

    private Integer[] parseMultiplicity(String input) {
        input = input.trim();
        if (input.isEmpty()) {
            throw new GLSPServerException("Multiplicity cannot be empty");
        }
        // Split by comma and validate each part
        String[] parts = input.split("\\.\\.");

        if (parts.length != 2) {
            throw new GLSPServerException("Invalid multiplicity format. Expected format: 'min..max'");
        }

        Integer[] multiplicityParts = new Integer[2];

        // for each part, check whether it is a number greater than or equal to 0 OR if
        // it is a star than return -1
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].trim();
            if (part.equals("*")) {
                multiplicityParts[i] = -1; // Use -1 to represent '*'
            } else {
                try {
                    int value = Integer.parseInt(part);
                    if (value < 0) {
                        throw new GLSPServerException("Multiplicity must be a non-negative integer or '*'");
                    }
                    multiplicityParts[i] = value;
                } catch (NumberFormatException e) {
                    throw new GLSPServerException("Invalid multiplicity part: " + part);
                }
            }
        }

        return multiplicityParts;
    }
}
