/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { Action, GLSPActionDispatcher, hasStringProp, IActionHandler, ICommand, TYPES } from '@eclipse-glsp/client';
import { inject, injectable } from 'inversify';
import { SetBackgroundColorOperation } from 'crom-common';

interface ChooseBackgroundColorAction extends Action {
    kind: typeof ChooseBackgroundColorAction.KIND;
    elementId: string;
    color: string;
}

namespace ChooseBackgroundColorAction {
    export const KIND = 'chooseBackgroundColor';

    export function is(action: Action): action is ChooseBackgroundColorAction {
        return (
            Action.hasKind(action, KIND) &&
            hasStringProp(action, 'elementId') &&
            hasStringProp(action, 'color')
        );
    }

    export function create(options: { elementId: string; color: string }): ChooseBackgroundColorAction {
        return { kind: KIND, ...options };
    }
}

@injectable()
export class BackgroundColorActionHandler implements IActionHandler {
    @inject(TYPES.IActionDispatcher)
    protected actionDispatcher: GLSPActionDispatcher;

    handle(action: Action): ICommand | Action | void {
        if (!ChooseBackgroundColorAction.is(action)) {
            return;
        }

        const backdrop = document.createElement('div');
        backdrop.className = 'crom-color-picker-backdrop';

        const dialog = document.createElement('div');
        dialog.className = 'crom-color-picker-dialog';
        dialog.setAttribute('role', 'dialog');
        dialog.setAttribute('aria-modal', 'true');
        dialog.setAttribute('aria-labelledby', 'crom-color-picker-title');

        const title = document.createElement('h2');
        title.id = 'crom-color-picker-title';
        title.textContent = 'Background color';

        const input = document.createElement('input');
        input.type = 'color';
        input.value = action.color;
        input.setAttribute('aria-label', 'Choose diagram element background color');
        input.className = 'crom-color-picker-input';

        const buttons = document.createElement('div');
        buttons.className = 'crom-color-picker-buttons';

        const cancelButton = document.createElement('button');
        cancelButton.type = 'button';
        cancelButton.textContent = 'Cancel';

        const applyButton = document.createElement('button');
        applyButton.type = 'button';
        applyButton.className = 'crom-color-picker-apply';
        applyButton.textContent = 'Apply';

        const previousFocus = document.activeElement instanceof HTMLElement ? document.activeElement : undefined;
        const close = (): void => {
            backdrop.remove();
            previousFocus?.focus();
        };

        cancelButton.addEventListener('click', close);
        applyButton.addEventListener('click', () => {
            const color = input.value;
            close();
            void this.actionDispatcher
                .dispatch(SetBackgroundColorOperation.create({ elementId: action.elementId, color }))
                .catch(error => console.error('Failed to save the diagram element background color.', error));
        });
        backdrop.addEventListener('keydown', event => {
            if (event.key === 'Escape') {
                event.preventDefault();
                close();
            }
        });

        buttons.append(cancelButton, applyButton);
        dialog.append(title, input, buttons);
        backdrop.appendChild(dialog);
        document.body.appendChild(backdrop);
        input.focus();
    }
}

export { ChooseBackgroundColorAction };
