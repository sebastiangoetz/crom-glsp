/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import {CommandContext, GlspVscodeConnector} from '@eclipse-glsp/vscode-integration';
import { constants, promises as fs } from 'fs';
import * as path from 'path';
import * as vscode from 'vscode';

import {CROM_FILE_TEMPLATE, FORM_TEXTS, NOTATION_FILE_TEMPLATE, TRANSFORMATION_TYPE_PICKS, TransformationAction} from 'crom-common';

export function configureCromCommandContributions(context: CommandContext) {
    // keep track of diagram specific element selection.
    const { extensionContext, diagramPrefix, connector } = context;

    extensionContext.subscriptions.push(
        vscode.commands.registerCommand(`${diagramPrefix}.newDiagram`,
            async () => await createNewDiagramFromPrompt()
        ),
        vscode.commands.registerCommand(`${diagramPrefix}.duplicateDiagram`,
            async (resourceUri?: vscode.Uri) => await duplicateDiagram(resourceUri)
        ),
        vscode.commands.registerCommand(`${diagramPrefix}.transformation`,
            async () => await transformActiveDiagram(extensionContext, connector)
        ),
    );
}

async function createNewDiagramFromPrompt(): Promise<void> {
    const modelName = await showInput(FORM_TEXTS.newDiagramPrompt, FORM_TEXTS.newDiagramPlaceholder);

    const workspaceUri = getWorkspaceRoot();
    if (modelName) {
        const cromFileUri = vscode.Uri.joinPath(workspaceUri, `${modelName}.crom`);
        const notationFileUri = vscode.Uri.joinPath(workspaceUri, `${modelName}.notation`);

        try {
            await fs.access(cromFileUri.fsPath);
            vscode.window.showErrorMessage(FORM_TEXTS.fileExistsError(cromFileUri.fsPath));
            return;
        } catch {
            // File does not exist, continue
        }

        try {
            await fs.access(notationFileUri.fsPath);
            vscode.window.showErrorMessage(FORM_TEXTS.fileExistsError(notationFileUri.fsPath));
            return;
        } catch {
            // File does not exist, continue
        }

        try {
            await fs.writeFile(cromFileUri.fsPath, CROM_FILE_TEMPLATE, 'utf8');
            await fs.writeFile(notationFileUri.fsPath, NOTATION_FILE_TEMPLATE, 'utf8');
            await vscode.workspace.openTextDocument(cromFileUri);
        } catch (error) {
            vscode.window.showErrorMessage(FORM_TEXTS.fileCreateError(error));
            return;
        }

        vscode.window.showInformationMessage(FORM_TEXTS.fileCreateInfo(cromFileUri.fsPath.toString()));
    }
}

async function duplicateDiagram(resourceUri?: vscode.Uri): Promise<void> {
    const sourceUri = resourceUri ?? getActiveDiagramUri();
    if (!sourceUri || path.extname(sourceUri.fsPath).toLowerCase() !== '.crom') {
        vscode.window.showErrorMessage(FORM_TEXTS.duplicateDiagramSourceError);
        return;
    }

    try {
        await fs.access(sourceUri.fsPath);
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.duplicateDiagramError(error));
        return;
    }

    const sourceName = path.basename(sourceUri.fsPath, path.extname(sourceUri.fsPath));
    const duplicateName = await showInput(
        FORM_TEXTS.duplicateDiagramPrompt,
        FORM_TEXTS.duplicateDiagramPlaceholder,
        `${sourceName} copy`
    );
    if (!duplicateName) {
        return;
    }

    const directory = path.dirname(sourceUri.fsPath);
    const cromFilePath = path.join(directory, `${duplicateName}.crom`);
    const notationFilePath = path.join(directory, `${duplicateName}.notation`);
    const sourceNotationPath = path.join(directory, `${sourceName}.notation`);
    let cromFileCreated = false;
    let notationFileCreated = false;

    try {
        await fs.copyFile(sourceUri.fsPath, cromFilePath, constants.COPYFILE_EXCL);
        cromFileCreated = true;

        try {
            await fs.copyFile(sourceNotationPath, notationFilePath, constants.COPYFILE_EXCL);
            notationFileCreated = true;
        } catch (error) {
            if (!hasErrorCode(error, 'ENOENT')) {
                throw error;
            }
            await fs.writeFile(notationFilePath, NOTATION_FILE_TEMPLATE, { encoding: 'utf8', flag: 'wx' });
            notationFileCreated = true;
        }
    } catch (error) {
        const cleanupErrors: unknown[] = [];
        if (notationFileCreated) {
            try {
                await fs.unlink(notationFilePath);
            } catch (cleanupError) {
                cleanupErrors.push(cleanupError);
            }
        }
        if (cromFileCreated) {
            try {
                await fs.unlink(cromFilePath);
            } catch (cleanupError) {
                cleanupErrors.push(cleanupError);
            }
        }

        if (cleanupErrors.length > 0) {
            vscode.window.showErrorMessage(
                FORM_TEXTS.duplicateDiagramError(`${error}; cleanup failed: ${cleanupErrors.join('; ')}`)
            );
        } else if (hasErrorCode(error, 'EEXIST')) {
            const existingFile = cromFileCreated ? notationFilePath : cromFilePath;
            vscode.window.showErrorMessage(FORM_TEXTS.fileExistsError(existingFile));
        } else {
            vscode.window.showErrorMessage(FORM_TEXTS.duplicateDiagramError(error));
        }
        return;
    }

    const duplicateUri = vscode.Uri.file(cromFilePath);
    try {
        await vscode.commands.executeCommand('vscode.openWith', duplicateUri, 'crom.glspDiagram');
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.duplicateDiagramOpenError(cromFilePath, error));
        return;
    }

    vscode.window.showInformationMessage(FORM_TEXTS.duplicateDiagramInfo(cromFilePath));
}

function getActiveDiagramUri(): vscode.Uri | undefined {
    const activeTab = vscode.window.tabGroups.activeTabGroup.activeTab;
    if (activeTab?.input instanceof vscode.TabInputCustom && activeTab.input.viewType === 'crom.glspDiagram') {
        return activeTab.input.uri;
    }
    return undefined;
}

function hasErrorCode(error: unknown, code: string): boolean {
    return typeof error === 'object' && error !== null && 'code' in error && error.code === code;
}

async function transformActiveDiagram(extensionContext: vscode.ExtensionContext, connector: GlspVscodeConnector): Promise<void> {
    const workspaceUri = getWorkspaceRoot();
    const outFolderUri = vscode.Uri.joinPath(workspaceUri, 'out');

    try {
        await fs.mkdir(outFolderUri.fsPath, { recursive: true });
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.outputDirError(error));
        return;
    }
    
    let cromFiles: string[] = [];
    try {
        const files = await fs.readdir(workspaceUri.fsPath);
        cromFiles = files.filter(file => file.endsWith('.crom'));
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.workspaceReadError(error));
        return;
    }

    if (cromFiles.length === 0) {
        vscode.window.showErrorMessage(FORM_TEXTS.noCromFilesError);
        return;
    }

    const filePicks = cromFiles.map(f => ({ label: f }));
    const fileSelection = await vscode.window.showQuickPick(filePicks, {
        placeHolder: FORM_TEXTS.newDiagramPrompt,
        canPickMany: false,
        ignoreFocusOut: true
    });
    const inputFile = fileSelection ? fileSelection.label : undefined;
    if (!inputFile) {
        return;
    }
    const inputFilePath = vscode.Uri.joinPath(workspaceUri, inputFile).toString(true);

    const transformationSelection = await vscode.window.showQuickPick(TRANSFORMATION_TYPE_PICKS, {
        placeHolder: FORM_TEXTS.transformInfo(''),
        canPickMany: false,
        ignoreFocusOut: true
    });
    const transformationType = transformationSelection ? transformationSelection.label : undefined;
    vscode.window.showInformationMessage(FORM_TEXTS.transformInfo(transformationType));

    const action = TransformationAction.create({ inputFilePath: inputFilePath, transformationType: transformationType });

    connector.dispatchAction(action);
}

async function showInput(prefix: string, hint: string, value?: string): Promise<string | undefined> {
    return vscode.window.showInputBox({
        prompt: prefix,
        placeHolder: hint,
        value,
        ignoreFocusOut: true,
        validateInput: async input => {
            if (!input || input.trim().length === 0) {
                return FORM_TEXTS.emptyNameError;
            }
            const invalidChars = /[<>:"/\\|?*\x00-\x1F\x7F]|[\u{FDD0}-\u{FDEF}]|[\u{FFFE}\u{FFFF}]/u;
            if (invalidChars.test(input)) {
                return FORM_TEXTS.invalidNameError;
            }
            return undefined;
        }
    });
}

function getWorkspaceRoot(): vscode.Uri {
    const workspaceFolders = vscode.workspace.workspaceFolders;
    if (!workspaceFolders || workspaceFolders.length === 0) {
        vscode.window.showErrorMessage(FORM_TEXTS.noWorkspaceFolderError);
        return vscode.Uri.file('');
    }
    return workspaceFolders[0].uri;
}
