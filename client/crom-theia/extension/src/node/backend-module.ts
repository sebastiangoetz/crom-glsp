/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { GLSPServerContribution } from '@eclipse-glsp/theia-integration/lib/node';
import { ContainerModule } from '@theia/core/shared/inversify';
import { CromGLSPServerContribution } from './glsp-server-contribution';

export default new ContainerModule(bind => {
    bind(CromGLSPServerContribution).toSelf().inSingletonScope();
    bind(GLSPServerContribution).toService(CromGLSPServerContribution);
});
