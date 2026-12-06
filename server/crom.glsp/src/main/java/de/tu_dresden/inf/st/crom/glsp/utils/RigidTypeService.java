/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.glsp.server.emf.notation.EMFNotationModelState;

import com.google.inject.Inject;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;

/**
 * Service for managing rigid types in the CROM model.
 * Responsible for adding common types (like String, Integer) that are necessary
 * for the model but should not be directly visible or creatable by users.
 */
public class RigidTypeService {

    @Inject
    protected EMFNotationModelState modelState;

    private final Map<String, RigidType> commonTypes;

    /**
     * Constructs a new commonTypesService with predefined basic types.
     */
    public RigidTypeService() {
        this.commonTypes = new HashMap<>();
        initializeTypes();
    }

    /**
     * Adds common types to the model if they are not already present.
     * If the model is empty, it adds all common types.
     * If the model already has elements, it checks for existing common types
     * and adds only those that are not already present.
     */
    public void addCommonTypes() {
        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        CompoundCommand compoundCommand = new CompoundCommand();

        if (crom.getElements().isEmpty()) {
            // If the model is empty, add the common types
            for (RigidType type : commonTypes.values()) {
                compoundCommand.append(AddCommand.create(
                        modelState.getEditingDomain(),
                        crom,
                        CromPackage.Literals.MODEL__ELEMENTS,
                        type));
            }
        } else {
            // If the model already has elements, check for existing common types
            Set<String> existingTypeNames = crom.getElements().stream()
                    .filter(e -> e instanceof RigidType)
                    .map(ModelElement::getName)
                    .collect(Collectors.toSet());

            // Add only those common types that are not already present in the model
            for (RigidType type : commonTypes.values()) {
                if (!existingTypeNames.contains(type.getName())) {
                    compoundCommand.append(AddCommand.create(
                            modelState.getEditingDomain(),
                            crom,
                            CromPackage.Literals.MODEL__ELEMENTS,
                            type));
                }
            }
        }

        if (!compoundCommand.isEmpty() && compoundCommand.canExecute()) {
            compoundCommand.execute();
        }
    }

    /**
     * Creates and registers the common types.
     */
    private void initializeTypes() {
        // Add common Java types and their array variants
        String[] javaTypes = {
                // Primitive types
                "boolean", "byte", "char", "double", "float", "int", "long", "short", "void",
                // Wrapper and common types
                "BigDecimal", "BigInteger", "Boolean", "Byte", "Character", "Date", "Double", "Float", "Integer",
                "LocalDate", "LocalDateTime", "LocalTime", "Long", "Object", "Short", "String", "Void",

        };
        for (String type : javaTypes) {
            registerCommonType(createDataType(type));
            registerCommonType(createDataType(type + "[]"));
        }
    }

    /**
     * Creates a data type with the given name.
     */
    private DataType createDataType(String name) {
        DataType type = CromFactory.eINSTANCE.createDataType();
        type.setId("hidden-" + UUID.randomUUID());
        type.setName(name);
        return type;
    }

    /**
     * Registers a type.
     *
     * @param type The type to register
     */
    private void registerCommonType(RigidType type) {
        commonTypes.put(type.getName(), type);
    }

    /**
     * Retrieves a common type by its name.
     *
     * @param name The name of the type
     * @return The common type, or null if not found
     */
    public RigidType getCommonType(String name) {
        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        Optional<ModelElement> modelElement = crom.getElements().stream()
                .filter(
                        e -> e.getName().equals(name))
                .findFirst();

        return modelElement.map(element -> (RigidType) element).orElseGet(() -> commonTypes.get(name));
    }

    /**
     * Retrieves a rigid type by its name from the model.
     *
     * @param name The name of the rigid type to retrieve
     * @return An Optional containing the RigidType if found, otherwise empty
     */
    public Optional<RigidType> getRigidType(String name) {
        Model crom = modelState.getSemanticModel(Model.class).orElseThrow();
        return crom.getElements().stream()
                .filter(e -> e instanceof RigidType && e.getName().equals(name))
                .map(e -> (RigidType) e)
                .findFirst();
    }
}
