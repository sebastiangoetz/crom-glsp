/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import {
    Action, GLSPActionDispatcher,
    IActionHandler,
    ICommand,
    TYPES
} from '@eclipse-glsp/client';
import { inject, injectable } from 'inversify';

import { TransformationAction, TransformationResponseAction } from 'crom-common';

@injectable()
export class TransformationActionHandler implements IActionHandler {

    @inject(TYPES.IActionDispatcher) protected actionDispatcher: GLSPActionDispatcher;

    handle(action: Action): ICommand | Action | void {
        if (TransformationAction.is(action)) {
            console.log('Handling transformation action:', action);
            // Send the action to the backend
            this.actionDispatcher.request<TransformationResponseAction>(action)
                .then(r => {
                    console.log('Received transformation response:', r);
                });
        }
    }
}

@injectable()
export class TransformationResponseActionHandler implements IActionHandler {
    handle(action: Action): ICommand | Action | void {
        if (TransformationResponseAction.is(action)) {
            console.log('Received transformation response:', action);
        }
    }
}
