/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.transformation;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.eclipse.epsilon.egl.EglModule;
import org.eclipse.epsilon.emc.emf.EmfModel;

/**
 * A utility class for generating Julia code from CROM (Compartment Role Object
 * Model) models.
 * <p>
 * This class provides static methods to transform CROM models into Julia code
 * using
 * Eclipse Epsilon's EGL (Epsilon Generation Language) template engine. The
 * transformation
 * process loads a CROM model from various input sources and generates Julia
 * code to a
 * specified output location.
 * </p>
 */
public final class CromToContextsJlGenerator {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private CromToContextsJlGenerator() {
        // Utility class
    }

    /**
     * Generates Julia code from a CROM model using absolute file paths.
     *
     * @param inputModelPath the absolute path to the input CROM model file
     * @param outputFilePath the absolute path where the generated Julia code will
     *                       be written
     * @throws IllegalArgumentException if the paths are invalid or the model cannot
     *                                  be processed
     * @throws RuntimeException         if the code generation fails
     */
    public static void generate(String inputModelPath, String outputFilePath) {
        generate(Paths.get(inputModelPath).toUri(), Paths.get(outputFilePath).toUri());
    }

    /**
     * Generates Julia code from a CROM model using URI references.
     *
     * @param inputModelUri the URI pointing to the input CROM model
     * @param outputFileUri the URI where the generated Julia code will be written
     * @throws IllegalArgumentException if the URIs are malformed or the model
     *                                  cannot be processed
     * @throws RuntimeException         if the code generation fails
     */
    public static void generate(URI inputModelUri, URI outputFileUri) {
        URL inputUrl;
        URL outputUrl;
        try {
            inputUrl = inputModelUri.toURL();
            outputUrl = outputFileUri.toURL();
        } catch (MalformedURLException e) {
            System.err.println("Failed to convert URI to URL: " + e.getMessage());
            throw new IllegalArgumentException("Invalid URI: " + e.getMessage());
        }

        generate(inputUrl, outputUrl);
    }

    /**
     * Generates Julia code from a CROM model using URL references.
     * <p>
     * This is the core generation method that:
     * <ol>
     * <li>Loads and parses the EGL template</li>
     * <li>Creates and loads the CROM model</li>
     * <li>Executes the template transformation</li>
     * <li>Writes the generated Julia code to the output location</li>
     * </ol>
     * </p>
     *
     * @param inputModelUrl the URL pointing to the input CROM model
     * @param outputFileUrl the URL where the generated Julia code will be written
     * @throws IllegalArgumentException if the EGL template cannot be loaded or
     *                                  parsed
     * @throws RuntimeException         if the template execution or file writing
     *                                  fails
     */
    public static void generate(URL inputModelUrl, URL outputFileUrl) {
        System.out.println("Initializing EGL module...");
        EglModule module = new EglModule();

        try {
            System.out.println("Loading and parsing EGL template...");
            module.parse(ResourceLoader.getMainEglTemplate());
            System.out.println("EGL template loaded successfully!");
        } catch (Exception e) {
            System.err.println("Failed to load EGL template: " + e.getMessage());
            throw new IllegalArgumentException("Failed to load EGL template: " + e.getMessage());
        }

        if (!module.getParseProblems().isEmpty()) {
            System.err.println("EGL template parsing problems detected: " + module.getParseProblems());
            throw new IllegalArgumentException("Parsing problems: " + module.getParseProblems());
        }

        System.out.println("Loading input model file from: " + inputModelUrl.getPath());
        EmfModel model = getCromModel(inputModelUrl.getPath());

        System.out.println("Adding model to context repository...");
        module.getContext().getModelRepository().addModel(model);

        try {
            System.out.println("Executing EGL template transformation...");
            Object result = module.execute();

            Path outputPath = Paths.get(outputFileUrl.toURI());
            Files.createDirectories(outputPath.getParent());

            System.out.println("Writing generated Julia code to: " + outputFileUrl.getPath());

            // Ensure the generated result does not contain more than one blank line in a
            // row.
            String generated = result == null ? "" : result.toString();
            String sep = System.lineSeparator();
            // Replace three or more consecutive line breaks with exactly two (one blank
            // line).
            generated = generated.replaceAll("(?m)(\\r?\\n){3,}", sep + sep);

            Files.writeString(outputPath, generated);

            System.out.println("Code generation completed successfully!");
        } catch (Exception e) {
            System.err.println("Failed to execute EGL template or write output: " + e.getMessage());
            throw new RuntimeException("Failed to execute EGL template: " + e.getMessage(), e);
        } finally {
            module.getContext().getModelRepository().dispose();
            module.getContext().dispose();
        }
    }

    /**
     * Creates and loads a CROM EMF model from the specified input path.
     * <p>
     * This method sets up an EMF model with the CROM metamodel and loads the
     * model instance from the provided path. The metamodel file
     * {@code crom_l1_composed_id.ecore} is extracted from resources.
     * </p>
     *
     * @param inputModelPath the path to the CROM model file to load
     * @return the loaded EMF model instance, or an empty model if loading fails
     */
    public static EmfModel getCromModel(String inputModelPath) {
        EmfModel model = new EmfModel();
        try {
            Path tempMetamodelPath = ResourceLoader.extractModelFile("crom_l1_composed_id.ecore");

            model.setName("CROM");
            model.setModelFile(inputModelPath);
            model.setMetamodelFile(tempMetamodelPath.toAbsolutePath().toString());
            model.setReadOnLoad(true);
            model.setStoredOnDisposal(false);

            System.out.println("Loading CROM metamodel and corresponding model...");
            model.load();
            System.out.println("CROM metamodel and model loaded successfully");
        } catch (Exception e) {
            System.err.println("Failed to load CROM model: " + e.getMessage());
        }
        return model;
    }
}