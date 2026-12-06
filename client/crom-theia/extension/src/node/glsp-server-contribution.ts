/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

import { getPort, GLSPSocketServerContribution, GLSPSocketServerContributionOptions } from '@eclipse-glsp/theia-integration/lib/node';
import { injectable } from '@theia/core/shared/inversify';
import { join, resolve } from 'path';
import { CromLanguage } from '../common/crom-language';

export const DEFAULT_PORT = 0;
export const PORT_ARG_KEY = 'GLSP_SERVER_PORT';
export const LOG_DIR = join(__dirname, '..', '..', '..', '..', 'logs');
const JAR_FILE = resolve(
    join(__dirname, '..', '..', '..', '..', '..', 'server', 'crom.glsp', 'target', 'crom.glsp-0.0.4-glsp.jar')
);

@injectable()
export class CromGLSPServerContribution extends GLSPSocketServerContribution {
    readonly id = CromLanguage.contributionId;

    createContributionOptions(): Partial<GLSPSocketServerContributionOptions> {
        return {
            executable: JAR_FILE,
            additionalArgs: [
                '--consoleLog', 'true',
                '--fileLog', 'false',
                '--logDir', LOG_DIR
            ],
            socketConnectionOptions: {
                port: getPort(PORT_ARG_KEY, DEFAULT_PORT)
            }
        };
    }

    protected override processLogInfo(line: string): void {
        super.processLogInfo(line);
        console.info(`${this.id}: ${line}`);
    }
}
