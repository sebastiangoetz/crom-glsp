/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.utils;

public final class CromIdUtil {
    private CromIdUtil() {
        // Utility class, no instantiation allowed
    }

    public static String createId(String id, CromGModelIdSuffix suffix) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix must not be null");
        }

        return id + "_" + suffix;
    }

    public static String getIdWithoutSuffix(String id, CromGModelIdSuffix suffix) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix must not be null");
        }

        return id.replace("_" + suffix, "");
    }
}
