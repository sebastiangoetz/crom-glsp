/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import { IActionDispatcher } from '@eclipse-glsp/client';
import { GLSPDiagramMenus, GLSPDiagramWidget } from '@eclipse-glsp/theia-integration';
import { CommandContribution, CommandRegistry, MenuContribution, MenuModelRegistry, MessageService, URI } from '@theia/core';
import { ApplicationShell, CommonMenus, OpenerService, QuickInputService } from '@theia/core/lib/browser';
import { NavigatorContextMenu } from '@theia/navigator/lib/browser/navigator-contribution';
import { FileService } from '@theia/filesystem/lib/browser/file-service';
import { WorkspaceService } from '@theia/workspace/lib/browser';
import { inject, injectable } from 'inversify';

import { CROM_FILE_TEMPLATE, FORM_TEXTS, NOTATION_FILE_TEMPLATE, TRANSFORMATION_TYPE_PICKS, TransformationAction } from 'crom-common';

import { NEW_DIAGRAM_COMMAND } from '../commands/new-diagram-command';
import { TRANSFORMATION_COMMAND } from '../commands/transformation-command';

@injectable()
export class CromCommandContribution implements CommandContribution, MenuContribution {

    @inject(QuickInputService) protected readonly quickInputService: QuickInputService;
    @inject(WorkspaceService) protected readonly workspaceService: WorkspaceService;
    @inject(FileService) protected readonly fileService: FileService;
    @inject(OpenerService) protected readonly openerService: OpenerService;
    @inject(ApplicationShell) protected shell: ApplicationShell;
    @inject(MessageService) protected readonly messageService: MessageService;

    registerCommands(registry: CommandRegistry): void {
        registry.registerCommand(NEW_DIAGRAM_COMMAND, {
            execute: async () => {
                await this.createNewDiagramFromPrompt();
            }
        });
        registry.registerCommand(TRANSFORMATION_COMMAND, {
            execute: async () => {
                await this.transformActiveDiagram();
            }
        });
    }

    registerMenus(menus: MenuModelRegistry): void {
        menus.registerMenuAction(CommonMenus.FILE_NEW, {
            commandId: NEW_DIAGRAM_COMMAND.id,
            label: NEW_DIAGRAM_COMMAND.label,
            order: '0'
        });

        menus.registerMenuAction(NavigatorContextMenu.NAVIGATION, {
            commandId: NEW_DIAGRAM_COMMAND.id,
            label: NEW_DIAGRAM_COMMAND.label,
            order: '0'
        });

        menus.registerMenuAction(GLSPDiagramMenus.DIAGRAM, {
            commandId: TRANSFORMATION_COMMAND.id,
            label: TRANSFORMATION_COMMAND.label,
        });
    }

    /** Prompt the user and create both the .crom and .notation files in the first workspace root. */
    async createNewDiagramFromPrompt(): Promise<void> {
        const modelName = await this.showInput(FORM_TEXTS.newDiagramPrompt, FORM_TEXTS.newDiagramPlaceholder);
        this.quickInputService.hide();

        const workspaceUri = await this.getWorkspaceRoot();
        if (modelName) {
            const cromFileUri = workspaceUri.resolve(modelName + '.crom');
            const notationFileUri = workspaceUri.resolve(modelName + '.notation');

            if (await this.fileService.exists(cromFileUri)) {
                await this.messageService.error(FORM_TEXTS.fileExistsError(cromFileUri.path.toString()));
                return;
            }
            if (await this.fileService.exists(notationFileUri)) {
                await this.messageService.error(FORM_TEXTS.fileExistsError(notationFileUri.path.toString()));
                return;
            }

            await this.fileService.create(cromFileUri, CROM_FILE_TEMPLATE);
            await this.fileService.create(notationFileUri, NOTATION_FILE_TEMPLATE);

            const opener = await this.openerService.getOpener(cromFileUri);
            opener.open(cromFileUri);

            this.messageService.info(FORM_TEXTS.fileCreateInfo(cromFileUri.path.toString()));
        }
    }

    /** Dispatch a transformation action for the currently active diagram. */
    async transformActiveDiagram(): Promise<void> {
        if (this.glspDiagramWidget && this.actionDispatcher) {
            const workspaceUri = await this.getWorkspaceRoot();
            const outFolderUri = workspaceUri.resolve('out');
            if (!await this.fileService.exists(outFolderUri)) {
                await this.fileService.createFolder(outFolderUri);
            }

            const inputFilePath = this.glspDiagramWidget.uri.path.toString();

            const selection = await this.quickInputService.pick(TRANSFORMATION_TYPE_PICKS, {
                placeHolder: FORM_TEXTS.transformInfo(''),
                canPickMany: false,
                ignoreFocusLost: true
            });
            const transformationType = selection ? selection.label : undefined;
            this.quickInputService.hide();
            this.messageService.info(FORM_TEXTS.transformInfo(transformationType));

            const action = TransformationAction.create({ inputFilePath: inputFilePath, transformationType: transformationType });
            await this.actionDispatcher.dispatch(action);
        } else {
            this.messageService.error(FORM_TEXTS.noActiveDiagramError);
        }
    }

    protected async showInput(prefix: string, hint: string): Promise<string | undefined> {
        return this.quickInputService.input({
            prompt: prefix,
            placeHolder: hint,
            ignoreFocusLost: true,
            validateInput: async input => {
                if (!input || input.trim().length === 0) {
                    return FORM_TEXTS.emptyNameError;
                }
                const invalidChars = /[<>:"/\\|?*\x00-\x1F\x7F]|[\u{FDD0}-\u{FDEF}]|[\u{FFFE}\u{FFFF}]/gu;
                if (invalidChars.test(input)) {
                    return FORM_TEXTS.invalidNameError;
                }
                return undefined;
            }
        });
    }

    protected get glspDiagramWidget(): GLSPDiagramWidget | undefined {
        const widget = this.shell.activeWidget || this.shell.currentWidget;
        if (widget instanceof GLSPDiagramWidget) {
            return widget;
        }
        return undefined;
    }

    protected get actionDispatcher(): IActionDispatcher | undefined {
        if (this.glspDiagramWidget) {
            return this.glspDiagramWidget.actionDispatcher;
        }
        return undefined;
    }

    protected async getWorkspaceRoot(): Promise<URI> {
        const roots = this.workspaceService.tryGetRoots();
        if (!roots.length) {
            await this.messageService.error(FORM_TEXTS.noWorkspaceError);
            return URI.fromFilePath('');
        }
        return roots[0].resource;
    }
}
