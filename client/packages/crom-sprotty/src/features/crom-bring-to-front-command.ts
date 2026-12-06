/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import { BringToFrontCommand, ZOrderElement } from '@eclipse-glsp/client';
import { injectable } from 'inversify';

import { CromModelTypes } from 'crom-common';

@injectable()
export class CromBringToFrontCommand extends BringToFrontCommand {
    protected override bringToFront(selection: ZOrderElement): void {
        const element = selection.element;

        if (element.parent.type === CromModelTypes.STRUCTURED_COMPARTMENT) {
            const childrenLength = element.parent.children.length;
            element.parent.move(element, childrenLength - 1);
        }
    }
}
