/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp;

import org.eclipse.glsp.graph.DefaultTypes;

/**
 * Defines string constants for all element types used in CROM diagrams.
 * <p>
 * These type identifiers are used throughout the server and client code to
 * distinguish
 * between different kinds of nodes, compartments, labels, and edges in the CROM
 * diagram editor.
 * The constants are essential for model creation, serialization, and diagram
 * rendering.
 * <p>
 * For corresponding client-side types, see <code>crom-model-types.ts</code>.
 * <p>
 * This class is not intended to be instantiated.
 */
public final class CromModelTypes {
    public static final String STRUCTURED_COMPARTMENT = DefaultTypes.COMPARTMENT + ":structured";

    public static final String NATURAL_TYPE = DefaultTypes.NODE + ":natural_type";
    public static final String DATA_TYPE = DefaultTypes.NODE + ":data_type";
    public static final String COMPARTMENT_TYPE = DefaultTypes.NODE + ":compartment_type";
    public static final String ROLE_TYPE = DefaultTypes.NODE + ":role_type";
    public static final String ROLE_GROUP = DefaultTypes.NODE + ":role_group";

    public static final String ATTRIBUTE = DefaultTypes.COMPARTMENT + ":attribute";
    public static final String OPERATION = DefaultTypes.COMPARTMENT + ":operation";
    public static final String PARAMETER = DefaultTypes.COMPARTMENT + ":parameter";

    public static final String HEADER_NAME = DefaultTypes.LABEL + ":header_name";
    public static final String TYPED_ELEMENT_NAME = DefaultTypes.LABEL + ":typed_element_name";
    public static final String TYPED_ELEMENT_TYPE = DefaultTypes.LABEL + ":typed_element_type";
    public static final String PART_AMOUNT = DefaultTypes.LABEL + ":part_amount";
    public static final String ROLE_GROUP_MULTIPLICITY = DefaultTypes.LABEL + ":role_group_multiplicity";

    public static final String EDGE_NAME = DefaultTypes.LABEL + ":edge_name";
    public static final String EDGE_MULTIPLICITY = DefaultTypes.LABEL + ":edge_multiplicity";

    public static final String INHERITANCE = DefaultTypes.EDGE + ":inheritance";
    public static final String FULFILLMENT = DefaultTypes.EDGE + ":fulfillment";
    public static final String ASSOCIATION = DefaultTypes.EDGE + ":association";
    public static final String NATURAL_ASSOCIATION = DefaultTypes.EDGE + ":natural_association";
    public static final String ROLE_IMPLICATION = DefaultTypes.EDGE + ":role_implication";
    public static final String ROLE_EQUIVALENCE = DefaultTypes.EDGE + ":role_equivalence";
    public static final String ROLE_PROHIBITION = DefaultTypes.EDGE + ":role_prohibition";
    public static final String IRREFLEXIVE_RELATION_CONSTRAINT = DefaultTypes.EDGE + ":irreflexive_relation_constraint";
    public static final String CYCLIC_RELATION_CONSTRAINT = DefaultTypes.EDGE + ":cyclic_relation_constraint";
    public static final String TOTAL_RELATION_CONSTRAINT = DefaultTypes.EDGE + ":total_relation_constraint";

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private CromModelTypes() {
        // Prevent instantiation
    }
}
