/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import { Action, hasStringProp, ResponseAction, SetContextActions } from '@eclipse-glsp/client';

export interface TransformationResponseAction extends ResponseAction {
    kind: typeof TransformationResponseAction.KIND;
    outputFilePath?: string;
}

export namespace TransformationResponseAction {
    export const KIND = 'transformationResponse';

    export function is(object: any): object is SetContextActions {
        return (
            Action.hasKind(object, KIND) &&
            hasStringProp(object, 'outputFilePath')
        );
    }

    export function create(options: { responseId?: string, outputFilePath?: string } = {}): TransformationResponseAction {
        return <TransformationResponseAction>{
            kind: KIND,
            ...options
        };
    }
}
