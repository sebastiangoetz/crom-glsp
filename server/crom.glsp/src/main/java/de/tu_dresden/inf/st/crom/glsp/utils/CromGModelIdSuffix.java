/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.utils;

public enum CromGModelIdSuffix {
    HEADER("header"),
    HEADER_LABEL("header_label"),
    COMP_ATTRIBUTES("comp_attributes"),
    COMP_OPERATIONS("comp_operations"),
    COMP_ROLES("comp_roles"),
    COMP_CHILD("comp"),
    LABEL_PART_AMOUNT("part_amount_label"),
    FEATURE_NAME_LABEL("feature_name_label"),
    TYPE_LABEL("type_label"),
    EDGE_NAME_LABEL("edge_name_label"),
    EDGE_FIRST_MULTIPLICITY_LABEL("edge_first_multiplicity_label"),
    EDGE_SECOND_MULTIPLICITY_LABEL("edge_second_multiplicity_label"),
    ROLE_GROUP_NAME_LABEL("role_group_name_label"),
    ROLE_GROUP_MULTIPLICITY_LABEL("role_group_multiplicity_label"),;

    private final String header;

    CromGModelIdSuffix(String header) {
        this.header = header;
    }

    @Override
    public String toString() {
        return header;
    }
}
