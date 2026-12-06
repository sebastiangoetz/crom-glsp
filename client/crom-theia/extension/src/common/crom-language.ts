/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { GLSPDiagramLanguage } from '@eclipse-glsp/theia-integration/lib/common';

export const CromLanguage: GLSPDiagramLanguage = {
    contributionId: 'Crom',
    label: 'Compartment Role Object Models Diagram',
    diagramType: 'crom-diagram',
    iconClass: 'codicon codicon-crom',
    fileExtensions: ['.crom']
};
