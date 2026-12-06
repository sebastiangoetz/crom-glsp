/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { ContainerContext, DiagramConfiguration, GLSPTheiaFrontendModule } from '@eclipse-glsp/theia-integration';
import { CommandContribution, MenuContribution } from '@theia/core';

import { CromCommandContribution } from 'crom-command-contribution';
import { CromLanguage } from '../common/crom-language';
import { CromDiagramConfiguration } from './diagram/crom-diagram-configuration';

export class CromTheiaFrontendModule extends GLSPTheiaFrontendModule {
    readonly diagramLanguage = CromLanguage;

    bindDiagramConfiguration(context: ContainerContext): void {
        context.bind(DiagramConfiguration).to(CromDiagramConfiguration);
    }

    override configure(context: ContainerContext) {
        super.configure(context);
        context.bind(CromCommandContribution).toSelf().inSingletonScope();
        context.bind(CommandContribution).toService(CromCommandContribution);
        context.bind(MenuContribution).toService(CromCommandContribution);
    }
}

export default new CromTheiaFrontendModule();
