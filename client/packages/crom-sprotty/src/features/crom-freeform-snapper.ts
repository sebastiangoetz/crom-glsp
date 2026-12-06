/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import { GModelElement, ISnapper, Point } from '@eclipse-glsp/client';
import { injectable } from 'inversify';

import { CromModelTypes } from 'crom-common';

/**
 * Snapper implementation for freeform elements in the Crom model.
 * This snapper ensures that freeform elements cannot be placed outside the canvas area,
 * and applies additional padding if the element has a multiplicity label.
 */
@injectable()
export class CromFreeformSnapper implements ISnapper {
    private readonly topPadding = 4; // padding from the top of the canvas
    private readonly leftPadding = 8; // padding from the left of the canvas

    private isFreeformElement(element: GModelElement): boolean {
        return element.type === CromModelTypes.ROLE_TYPE || element.type === CromModelTypes.ROLE_GROUP;
    }

    private needsAdditionalPadding(element: GModelElement): boolean {
        return !!(element.cssClasses && element.cssClasses.includes('has-multiplicity'));
    }

    snap(position: Point, element: GModelElement): Point {
        let additionalPadding = 0;

        if (element && this.isFreeformElement(element)) {
            if (this.needsAdditionalPadding(element)) {
                additionalPadding = 8; // add additional padding if the element has a multiplicity label
            }

            // if the x or y position is less than the padding, snap it to the padding value
            return {
                x: Math.max(position.x, this.leftPadding),
                y: Math.max(position.y, this.topPadding + additionalPadding)
            };
        }
        return position; // no snapping for other elements
    }
}
