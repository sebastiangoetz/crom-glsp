/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import {
    Action,
    Anchor,
    bindAsService,
    EditorContextService,
    FocusStateChangedAction,
    findParentByFeature,
    GModelElement,
    IActionDispatcher,
    IContextMenuService,
    MenuItem,
    MouseListener,
    TYPES
} from '@eclipse-glsp/client';
import { ContainerModule, inject, injectable } from 'inversify';
import { CromModelTypes, SetBackgroundColorOperation } from 'crom-common';
import { ChooseBackgroundColorAction } from './background-color';
import { isCromNode } from '../model';

@injectable()
export class CromVscodeContextMenuService implements IContextMenuService {
    @inject(TYPES.IActionDispatcher)
    protected actionDispatcher: IActionDispatcher;

    private menu?: HTMLDivElement;
    private onHide?: () => void;

    show(items: MenuItem[], anchor: Anchor, onHide?: () => void): void {
        this.close();

        const visibleItems = items
            .filter(item => this.getBooleanValue(item.isVisible, true))
            .sort((left, right) => (left.sortString ?? '').localeCompare(right.sortString ?? ''));
        if (visibleItems.length === 0) {
            onHide?.();
            return;
        }

        const menu = document.createElement('div');
        menu.className = 'crom-context-menu';
        menu.setAttribute('role', 'menu');
        menu.tabIndex = -1;

        let previousGroup: string | undefined;
        for (const item of visibleItems) {
            if (previousGroup !== undefined && item.group !== previousGroup) {
                const separator = document.createElement('div');
                separator.className = 'crom-context-menu-separator';
                separator.setAttribute('role', 'separator');
                menu.appendChild(separator);
            }
            menu.appendChild(this.createMenuItem(item));
            previousGroup = item.group;
        }

        this.menu = menu;
        this.onHide = onHide;
        document.body.appendChild(menu);

        const { x, y } = anchor;
        const bounds = menu.getBoundingClientRect();
        menu.style.left = `${Math.max(0, Math.min(x, window.innerWidth - bounds.width))}px`;
        menu.style.top = `${Math.max(0, Math.min(y, window.innerHeight - bounds.height))}px`;
        menu.focus();

        document.addEventListener('pointerdown', this.handleOutsidePointerDown, true);
        document.addEventListener('keydown', this.handleKeyDown, true);
    }

    private createMenuItem(item: MenuItem): HTMLButtonElement {
        const button = document.createElement('button');
        button.className = 'crom-context-menu-item';
        button.type = 'button';
        button.setAttribute('role', 'menuitem');
        button.textContent = item.label;
        button.disabled = !this.getBooleanValue(item.isEnabled, true);
        button.addEventListener('click', () => {
            this.close();
            for (const action of item.actions ?? []) {
                void this.actionDispatcher.dispatch(action).catch(error => {
                    console.error(`Failed to execute context menu action "${item.label}".`, error);
                });
            }
        });
        return button;
    }

    private readonly handleOutsidePointerDown = (event: PointerEvent): void => {
        if (this.menu && !this.menu.contains(event.target as Node)) {
            this.close();
        }
    };

    private readonly handleKeyDown = (event: KeyboardEvent): void => {
        if (event.key === 'Escape') {
            event.preventDefault();
            this.close();
        }
    };

    private close(): void {
        if (!this.menu) {
            return;
        }
        this.menu.remove();
        this.menu = undefined;
        document.removeEventListener('pointerdown', this.handleOutsidePointerDown, true);
        document.removeEventListener('keydown', this.handleKeyDown, true);
        const onHide = this.onHide;
        this.onHide = undefined;
        onHide?.();
    }

    private getBooleanValue(value: (() => boolean) | boolean | undefined, defaultValue: boolean): boolean {
        return typeof value === 'function' ? value() : (value ?? defaultValue);
    }
}

@injectable()
class CromVscodeContextMenuMouseListener extends MouseListener {
    @inject(TYPES.IContextMenuService)
    protected contextMenuService: IContextMenuService;

    @inject(TYPES.IActionDispatcher)
    protected actionDispatcher: IActionDispatcher;

    @inject(EditorContextService)
    protected editorContext: EditorContextService;

    override contextMenu(target: GModelElement, event: MouseEvent): Action[] {
        const element = findParentByFeature(target, isCromNode);
        if (!element || !this.isColorableType(element.type)) {
            return [];
        }

        const items: MenuItem[] = [
            {
                id: 'set-background-color',
                label: 'Set background color...',
                actions: [
                    ChooseBackgroundColorAction.create({
                        elementId: element.id,
                        color: this.getCurrentColor(element.type, element.cssClasses)
                    })
                ],
                isEnabled: () => !this.editorContext.isReadonly
            }
        ];
        if (this.hasCustomColor(element.cssClasses)) {
            items.push({
                id: 'reset-background-color',
                label: 'Reset background color',
                actions: [SetBackgroundColorOperation.create({ elementId: element.id, color: '' })],
                isEnabled: () => !this.editorContext.isReadonly
            });
        }

        this.contextMenuService.show(items, event, () => {
            const svg = event.target instanceof SVGElement ? event.target.closest('svg') : undefined;
            svg?.focus();
            void this.actionDispatcher.dispatch(FocusStateChangedAction.create(true));
        });
        void this.actionDispatcher.dispatch(FocusStateChangedAction.create(false));
        return [];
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

export const cromVscodeContextMenuModule = new ContainerModule((bind, unbind, isBound, rebind) => {
    const context = { bind, unbind, isBound, rebind };
    bind(TYPES.IContextMenuService).to(CromVscodeContextMenuService).inSingletonScope();
    bindAsService(context, TYPES.MouseListener, CromVscodeContextMenuMouseListener);
});
