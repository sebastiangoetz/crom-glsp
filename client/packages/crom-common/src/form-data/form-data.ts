/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

export const FORM_TEXTS = {
    newDiagramPrompt: 'Enter name of new Compartment Role Object Model',
    newDiagramPlaceholder: 'CROM Name',
    duplicateDiagramPrompt: 'Enter a name for the duplicate diagram',
    duplicateDiagramPlaceholder: 'Diagram copy',
    duplicateDiagramInfo: (filePath: string) => `Created duplicate CROM diagram: ${filePath}`,
    duplicateDiagramError: (error: unknown) => `Failed to duplicate CROM diagram: ${error}`,
    duplicateDiagramOpenError: (filePath: string, error: unknown) =>
        `Created duplicate CROM diagram at ${filePath}, but could not open it: ${error}`,
    duplicateDiagramSourceError: 'The selected file is not an existing CROM diagram.',
    fileExistsError: (filePath: string) => `File ${filePath} already exists.`,
    fileCreateError: (error: unknown) => `Failed to create files: ${error}`,
    fileCreateInfo: (filePath: string) => `Created new CROM diagram: ${filePath}`,
    noWorkspaceError: 'No workspace root found.',
    noWorkspaceFolderError: 'No workspace folder is open. Please open a folder first.',
    noCromFilesError: 'No .crom files found in the workspace.',
    workspaceReadError: (error: unknown) => `Failed to read workspace directory: ${error}`,
    outputDirError: (error: unknown) => `Failed to create output directory: ${error}`,
    transformInfo: (type: string | undefined) => `Transform model to ${type}`,
    noActiveDiagramError: 'No active CROM diagram available for transformation.',
    emptyNameError: 'Name cannot be empty',
    invalidNameError: 'Name contains invalid characters'
};

export const TRANSFORMATION_TYPE_PICKS = [
    { label: 'Contexts.jl' }
];