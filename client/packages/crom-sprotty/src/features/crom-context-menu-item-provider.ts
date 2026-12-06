/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import {
    EditorContextService, GModelRoot,
    IContextMenuItemProvider, isSelected, MenuItem, Point
} from '@eclipse-glsp/client';
import { inject, injectable } from 'inversify';

import { CromModelTypes, SetBackgroundColorOperation, TransformationAction } from 'crom-common';
import { ChooseBackgroundColorAction } from './background-color';

@injectable()
export class CromContextMenuItemProvider implements IContextMenuItemProvider {

    @inject(EditorContextService)
    protected editorContext: EditorContextService;

    async getItems(root: Readonly<GModelRoot>, _lastMousePosition?: Point): Promise<MenuItem[]> {
        const selected = Array.from(root.index.all().filter(isSelected));
        const items = [this.createTransformationMenuItem()];
        if (selected.length === 1 && this.isColorableType(selected[0].type)) {
            const element = selected[0];
            items.push({
                id: 'set-background-color',
                label: 'Set background color...',
                sortString: 'a',
                group: 'edit',
                actions: [
                    ChooseBackgroundColorAction.create({
                        elementId: element.id,
                        color: this.getCurrentColor(element.type, element.cssClasses)
                    })
                ],
                isEnabled: () => !this.editorContext.isReadonly
            });

            if (this.hasCustomColor(element.cssClasses)) {
                items.push({
                    id: 'reset-background-color',
                    label: 'Reset background color',
                    sortString: 'b',
                    group: 'edit',
                    actions: [SetBackgroundColorOperation.create({ elementId: element.id, color: '' })],
                    isEnabled: () => !this.editorContext.isReadonly
                });
            }
        }
        return items;
    }

    protected createTransformationMenuItem(): MenuItem {
        const inputFilePath = this.editorContext.sourceUri?.toString() ?? '';
        return {
            id: 'transform',
            label: 'Transform to Contexts.jl',
            sortString: 'd',
            group: 'edit',
            actions: [TransformationAction.create({
                inputFilePath: inputFilePath,
                transformationType: 'Contexts.jl'
            })],
            isEnabled: () => !this.editorContext.isReadonly && this.editorContext.selectedElements.length === 0
        };
    }

    private isColorableType(type: string): boolean {
        return [CromModelTypes.NATURAL_TYPE, CromModelTypes.COMPARTMENT_TYPE, CromModelTypes.ROLE_TYPE].includes(type);
    }

    private getCurrentColor(type: string, cssClasses: string[] | undefined): string {
        const customColor = this.readCustomColor(cssClasses);
        if (customColor) {
            return customColor;
        }
        switch (type) {
            case CromModelTypes.COMPARTMENT_TYPE:
                return '#f5d77f';
            case CromModelTypes.ROLE_TYPE:
                return '#e3e3e3';
            default:
                return '#ffffff';
        }
    }

    private hasCustomColor(cssClasses: string[] | undefined): boolean {
        return this.readCustomColor(cssClasses) !== undefined;
    }

    private readCustomColor(cssClasses: string[] | undefined): string | undefined {
        const colorClass = cssClasses?.find(cssClass => /^crom-background-color-[0-9a-f]{6}$/i.test(cssClass));
        return colorClass ? `#${colorClass.slice('crom-background-color-'.length)}` : undefined;
    }
}
