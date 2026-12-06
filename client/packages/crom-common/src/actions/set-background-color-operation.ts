/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { Action, hasStringProp, Operation } from '@eclipse-glsp/client';

export interface SetBackgroundColorOperation extends Operation {
    kind: typeof SetBackgroundColorOperation.KIND;
    elementId: string;
    color: string;
}

export namespace SetBackgroundColorOperation {
    export const KIND = 'setBackgroundColor';

    export function is(object: unknown): object is SetBackgroundColorOperation {
        return (
            Action.hasKind(object, KIND) &&
            hasStringProp(object, 'elementId') &&
            hasStringProp(object, 'color')
        );
    }

    export function create(options: { elementId: string; color: string }): SetBackgroundColorOperation {
        return {
            kind: KIND,
            isOperation: true,
            ...options
        };
    }
}
