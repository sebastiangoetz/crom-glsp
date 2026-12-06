/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { DefaultTypes } from '@eclipse-glsp/client';

/**
 * Defines string constants for all element types used in CROM diagrams.
 * <p>
 * These type identifiers are used throughout the server and client code to distinguish
 * between different kinds of nodes, compartments, labels, and edges in the CROM diagram editor.
 * The constants are essential for model creation, serialization, and diagram rendering.
 * <p>
 * For corresponding server-side types, see <code>CromModelTypes.java</code>.
 */
export namespace CromModelTypes {
    export const STRUCTURED_COMPARTMENT = `${DefaultTypes.COMPARTMENT}:structured`;

    export const NATURAL_TYPE = `${DefaultTypes.NODE}:natural_type`;
    export const DATA_TYPE = `${DefaultTypes.NODE}:data_type`;
    export const COMPARTMENT_TYPE = `${DefaultTypes.NODE}:compartment_type`;
    export const ROLE_TYPE = `${DefaultTypes.NODE}:role_type`;
    export const ROLE_GROUP = `${DefaultTypes.NODE}:role_group`;

    export const ATTRIBUTE = `${DefaultTypes.COMPARTMENT}:attribute`;
    export const OPERATION = `${DefaultTypes.COMPARTMENT}:operation`;
    export const PARAMETER = `${DefaultTypes.COMPARTMENT}:parameter`;

    export const HEADER_NAME = `${DefaultTypes.LABEL}:header_name`;
    export const TYPED_ELEMENT_NAME = `${DefaultTypes.LABEL}:typed_element_name`;
    export const TYPED_ELEMENT_TYPE = `${DefaultTypes.LABEL}:typed_element_type`;
    export const PART_AMOUNT = `${DefaultTypes.LABEL}:part_amount`;
    export const ROLE_GROUP_MULTIPLICITY = `${DefaultTypes.LABEL}:role_group_multiplicity`;

    export const EDGE_NAME = `${DefaultTypes.LABEL}:edge_name`;
    export const EDGE_MULTIPLICITY = `${DefaultTypes.LABEL}:edge_multiplicity`;

    export const INHERITANCE = `${DefaultTypes.EDGE}:inheritance`;
    export const FULFILLMENT = `${DefaultTypes.EDGE}:fulfillment`;
    export const ASSOCIATION = `${DefaultTypes.EDGE}:association`;
    export const NATURAL_ASSOCIATION = `${DefaultTypes.EDGE}:natural_association`;
    export const ROLE_IMPLICATION = `${DefaultTypes.EDGE}:role_implication`;
    export const ROLE_EQUIVALENCE = `${DefaultTypes.EDGE}:role_equivalence`;
    export const ROLE_PROHIBITION = `${DefaultTypes.EDGE}:role_prohibition`;
    export const IRREFLEXIVE_RELATION_CONSTRAINT = `${DefaultTypes.EDGE}:irreflexive_relation_constraint`;
    export const CYCLIC_RELATION_CONSTRAINT = `${DefaultTypes.EDGE}:cyclic_relation_constraint`;
    export const TOTAL_RELATION_CONSTRAINT = `${DefaultTypes.EDGE}:total_relation_constraint`;
}
