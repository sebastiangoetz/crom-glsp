/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.transformation;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ResourceLoader {

    // Prevent instantiation
    private ResourceLoader() {
        // Utility class
    }

    // Extract to temporary file
    public static Path extractModelFile(String filename) throws IOException {
        try (InputStream inputStream = ResourceLoader.class.getResourceAsStream("/model/" + filename)) {
            if (inputStream == null) {
                throw new IOException("File not found: " + filename);
            }

            Path tempFile = Files.createTempFile("model-", "-" + filename);
            Files.copy(inputStream, tempFile, StandardCopyOption.REPLACE_EXISTING);
            return tempFile;
        }
    }

    public static URL getMainEglTemplate() {
        return ResourceLoader.class.getResource("/templates/main.egl");
    }
}
