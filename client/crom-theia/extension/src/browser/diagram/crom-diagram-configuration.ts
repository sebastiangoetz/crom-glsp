/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { ContainerConfiguration } from '@eclipse-glsp/client';
import { GLSPDiagramConfiguration } from '@eclipse-glsp/theia-integration/lib/browser';
import { Container, injectable } from '@theia/core/shared/inversify';
import { initializeCromDiagramContainer } from 'crom-sprotty';
import { CromLanguage } from '../../common/crom-language';

@injectable()
export class CromDiagramConfiguration extends GLSPDiagramConfiguration {
    readonly diagramType = CromLanguage.diagramType;

    override configureContainer(container: Container, ...containerConfiguration: ContainerConfiguration): void {
        initializeCromDiagramContainer(container, ...containerConfiguration);
    }
}
