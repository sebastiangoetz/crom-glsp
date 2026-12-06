/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import { Action, hasStringProp, RequestAction } from '@eclipse-glsp/client';
import { TransformationResponseAction } from './transformation-response-action';

export interface TransformationAction extends RequestAction<TransformationResponseAction> {
    kind: typeof TransformationAction.KIND;
    inputFilePath: string;
    transformationType: string;
}

export namespace TransformationAction {
    export const KIND = 'transformationRequest';
    export function is(object: any): object is TransformationAction {
        return (
            Action.hasKind(object, KIND) &&
            hasStringProp(object, 'inputFilePath') &&
            hasStringProp(object, 'transformationType') &&
            Object.values(TransformationType).includes((object as any).transformationType)
        );
    }

    export function create(options: {
        inputFilePath?: string,
        transformationType?: string
    } = {}): TransformationAction {
        return <TransformationAction>{
            kind: KIND,
            ...options
        };
    }
}

export enum TransformationType {
    ContextsJL = 'Contexts.jl',
    SCROLL = 'SCROLL',
}
