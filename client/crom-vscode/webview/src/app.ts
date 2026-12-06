/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import 'reflect-metadata';

import { ContainerConfiguration } from '@eclipse-glsp/client';
import { GLSPStarter } from '@eclipse-glsp/vscode-integration-webview';
import '@eclipse-glsp/vscode-integration-webview/css/glsp-vscode.css';
import { cromVscodeContextMenuModule, initializeCromDiagramContainer } from 'crom-sprotty';
import { Container } from 'inversify';

class CompartmentRoleObjectModelStarter extends GLSPStarter {
    protected override getContainerConfiguration(): ContainerConfiguration {
        return [...super.getContainerConfiguration(), { add: [cromVscodeContextMenuModule] }];
    }

    createContainer(...containerConfiguration: ContainerConfiguration): Container {
        return initializeCromDiagramContainer(new Container(), ...containerConfiguration);
    }
}

export function launch(): void {
     new CompartmentRoleObjectModelStarter();
}
