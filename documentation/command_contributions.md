# Command Contributions in CROM GLSP

This document explains how commands are implemented and contributed to both Theia and VS Code extensions in the CROM GLSP project, enabling users to interact with CROM diagrams through IDE-specific interfaces.

## Overview

Command contributions provide the user-facing functionality for creating and transforming CROM diagrams. The project implements a shared command architecture that is adapted for both Theia and VS Code platforms.

## Architecture

### Shared Core (`crom-common`)

The `crom-common` package defines platform-independent elements:

```typescript
// Actions
export class TransformationAction extends RequestAction<TransformationResponseAction>
export class TransformationResponseAction extends ResponseAction

// UI Constants
export const FORM_TEXTS = {
    newDiagramPrompt: 'Enter name of new Compartment Role Object Model',
    transformInfo: (type: string) => `Transform model to ${type}`,
    // ... validation messages
}

export const TRANSFORMATION_TYPE_PICKS = [
    { label: 'Contexts.jl' }
]

// Templates
export const CROM_FILE_TEMPLATE = '<?xml version="1.0" encoding="UTF-8"?>...'
export const NOTATION_FILE_TEMPLATE = '<?xml version="1.0" encoding="UTF-8"?>...'
```

This shared code ensures consistent behavior across IDE platforms.

### Platform-Specific Implementations

```
client/
├── packages/
│   ├── crom-common/              # Shared definitions
│   ├── crom-command-contribution/ # Theia implementation
│   └── crom-vscode-commands/      # VS Code implementation
```

## Theia Command Contributions

### Package Structure

```
crom-command-contribution/
├── src/
│   ├── commands/
│   │   ├── new-diagram-command.ts         # Command definition
│   │   └── transformation-command.ts       # Command definition
│   ├── theia/
│   │   └── crom-command-contribution.ts    # Theia integration
│   └── index.ts                            # Package exports
└── package.json
```

### Implementation

#### 1. Command Definitions

Commands are defined as Theia `Command` objects:

```typescript
// commands/new-diagram-command.ts
import { Command } from '@theia/core';

export const NEW_DIAGRAM_COMMAND: Command = {
    id: 'crom.newDiagram',
    category: 'CROM',
    label: 'New Compartment Role Object Model'
};

// commands/transformation-command.ts
export const TRANSFORMATION_COMMAND: Command = {
    id: 'crom.transformation',
    category: 'CROM',
    label: 'Transform CROM'
};
```

#### 2. Command Contribution Class

The `CromCommandContribution` class implements two interfaces:

-   **`CommandContribution`**: Registers command handlers
-   **`MenuContribution`**: Adds commands to menus

```typescript
@injectable()
export class CromCommandContribution implements CommandContribution, MenuContribution {
    @inject(QuickInputService) protected readonly quickInputService: QuickInputService;
    @inject(WorkspaceService) protected readonly workspaceService: WorkspaceService;
    @inject(FileService) protected readonly fileService: FileService;
    @inject(OpenerService) protected readonly openerService: OpenerService;
    @inject(ApplicationShell) protected shell: ApplicationShell;
    @inject(MessageService) protected readonly messageService: MessageService;

    registerCommands(registry: CommandRegistry): void {
        // Register command handlers
    }

    registerMenus(menus: MenuModelRegistry): void {
        // Add commands to menus
    }
}
```

#### 3. Dependency Injection

Theia uses InversifyJS for dependency injection:

```typescript
// Injected services
@inject(QuickInputService) -   User input dialogs
@inject(WorkspaceService) -   Workspace access
@inject(FileService)      -   File system operations
@inject(OpenerService)    -   Opening files in editors
@inject(ApplicationShell) -   Access to active widgets
@inject(MessageService)   -   User notifications
```

#### 4. Command Implementations

##### New Diagram Command

```typescript
registerCommands(registry: CommandRegistry): void {
    registry.registerCommand(NEW_DIAGRAM_COMMAND, {
        execute: async () => {
            await this.createNewDiagramFromPrompt();
        }
    });
}

async createNewDiagramFromPrompt(): Promise<void> {
    // 1. Prompt for diagram name
    const modelName = await this.showInput(
        FORM_TEXTS.newDiagramPrompt,
        FORM_TEXTS.newDiagramPlaceholder
    );
    
    // 2. Get workspace root
    const workspaceUri = await this.getWorkspaceRoot();
    
    // 3. Create file URIs
    const cromFileUri = workspaceUri.resolve(modelName + '.crom');
    const notationFileUri = workspaceUri.resolve(modelName + '.notation');
    
    // 4. Check if files exist
    if (await this.fileService.exists(cromFileUri)) {
        await this.messageService.error(FORM_TEXTS.fileExistsError(cromFileUri.path.toString()));
        return;
    }
    
    // 5. Create files from templates
    await this.fileService.create(cromFileUri, CROM_FILE_TEMPLATE);
    await this.fileService.create(notationFileUri, NOTATION_FILE_TEMPLATE);
    
    // 6. Open the diagram
    const opener = await this.openerService.getOpener(cromFileUri);
    opener.open(cromFileUri);
    
    this.messageService.info(FORM_TEXTS.fileCreateInfo(cromFileUri.path.toString()));
}
```

##### Transformation Command

```typescript
async transformActiveDiagram(): Promise<void> {
    // 1. Get active GLSP diagram widget
    if (this.glspDiagramWidget && this.actionDispatcher) {
        // 2. Ensure output directory exists
        const workspaceUri = await this.getWorkspaceRoot();
        const outFolderUri = workspaceUri.resolve('out');
        if (!await this.fileService.exists(outFolderUri)) {
            await this.fileService.createFolder(outFolderUri);
        }
        
        // 3. Get input file path
        const inputFilePath = this.glspDiagramWidget.uri.path.toString();
        
        // 4. Prompt for transformation type
        const selection = await this.quickInputService.pick(
            TRANSFORMATION_TYPE_PICKS,
            { placeHolder: FORM_TEXTS.transformInfo('') }
        );
        const transformationType = selection ? selection.label : undefined;
        
        // 5. Dispatch transformation action to GLSP server
        const action = TransformationAction.create({
            inputFilePath: inputFilePath,
            transformationType: transformationType
        });
        await this.actionDispatcher.dispatch(action);
        
        this.messageService.info(FORM_TEXTS.transformInfo(transformationType));
    } else {
        this.messageService.error(FORM_TEXTS.noActiveDiagramError);
    }
}
```

#### 5. Menu Registration

Commands are added to various menus:

```typescript
registerMenus(menus: MenuModelRegistry): void {
    // File > New menu
    menus.registerMenuAction(CommonMenus.FILE_NEW, {
        commandId: NEW_DIAGRAM_COMMAND.id,
        label: NEW_DIAGRAM_COMMAND.label,
        order: '0'
    });

    // Navigator context menu (right-click in file explorer)
    menus.registerMenuAction(NavigatorContextMenu.NAVIGATION, {
        commandId: NEW_DIAGRAM_COMMAND.id,
        label: NEW_DIAGRAM_COMMAND.label,
        order: '0'
    });

    // Diagram menu (when CROM diagram is active)
    menus.registerMenuAction(GLSPDiagramMenus.DIAGRAM, {
        commandId: TRANSFORMATION_COMMAND.id,
        label: TRANSFORMATION_COMMAND.label,
    });
}
```

#### 6. Module Registration

The contribution is registered in the Theia extension module:

```typescript
// crom-theia/extension/src/browser/frontend-module.ts
import { CromCommandContribution } from 'crom-command-contribution';

export default new ContainerModule(bind => {
    bind(CommandContribution).to(CromCommandContribution);
    bind(MenuContribution).to(CromCommandContribution);
});
```

## VS Code Command Contributions

### Package Structure

```
crom-vscode-commands/
├── src/
│   ├── crom-command-contribution.ts    # VS Code implementation
│   └── index.ts                        # Package exports
└── package.json
```

### Implementation

#### 1. Command Registration Function

VS Code uses a different registration approach without dependency injection:

```typescript
export function configureCromCommandContributions(context: CommandContext) {
    const { extensionContext, diagramPrefix, connector } = context;

    extensionContext.subscriptions.push(
        vscode.commands.registerCommand(
            `${diagramPrefix}.newDiagram`,
            async () => await createNewDiagramFromPrompt()
        ),
        vscode.commands.registerCommand(
            `${diagramPrefix}.transformation`,
            async () => await transformActiveDiagram(extensionContext, connector)
        ),
    );
}
```

#### 2. Command Implementations

##### New Diagram Command

```typescript
async function createNewDiagramFromPrompt(): Promise<void> {
    // 1. Prompt for diagram name with validation
    const modelName = await showInput(
        FORM_TEXTS.newDiagramPrompt,
        FORM_TEXTS.newDiagramPlaceholder
    );

    // 2. Get workspace root
    const workspaceUri = getWorkspaceRoot();
    
    if (modelName) {
        // 3. Create file URIs
        const cromFileUri = vscode.Uri.joinPath(workspaceUri, `${modelName}.crom`);
        const notationFileUri = vscode.Uri.joinPath(workspaceUri, `${modelName}.notation`);

        // 4. Check file existence using fs.access
        try {
            await fs.access(cromFileUri.fsPath);
            vscode.window.showErrorMessage(FORM_TEXTS.fileExistsError(cromFileUri.fsPath));
            return;
        } catch {
            // File does not exist, continue
        }

        // 5. Create files using fs
        try {
            await fs.writeFile(cromFileUri.fsPath, CROM_FILE_TEMPLATE, 'utf8');
            await fs.writeFile(notationFileUri.fsPath, NOTATION_FILE_TEMPLATE, 'utf8');
            await vscode.workspace.openTextDocument(cromFileUri);
        } catch (error) {
            vscode.window.showErrorMessage(FORM_TEXTS.fileCreateError(error));
            return;
        }

        vscode.window.showInformationMessage(FORM_TEXTS.fileCreateInfo(cromFileUri.fsPath));
    }
}
```

##### Transformation Command

```typescript
async function transformActiveDiagram(
    extensionContext: vscode.ExtensionContext,
    connector: GlspVscodeConnector
): Promise<void> {
    // 1. Ensure output directory exists
    const workspaceUri = getWorkspaceRoot();
    const outFolderUri = vscode.Uri.joinPath(workspaceUri, 'out');
    try {
        await fs.mkdir(outFolderUri.fsPath, { recursive: true });
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.outputDirError(error));
        return;
    }
    
    // 2. List all .crom files in workspace
    let cromFiles: string[] = [];
    try {
        const files = await fs.readdir(workspaceUri.fsPath);
        cromFiles = files.filter(file => file.endsWith('.crom'));
    } catch (error) {
        vscode.window.showErrorMessage(FORM_TEXTS.workspaceReadError(error));
        return;
    }

    if (cromFiles.length === 0) {
        vscode.window.showErrorMessage(FORM_TEXTS.noCromFilesError);
        return;
    }

    // 3. Prompt for file selection
    const filePicks = cromFiles.map(f => ({ label: f }));
    const fileSelection = await vscode.window.showQuickPick(filePicks, {
        placeHolder: FORM_TEXTS.newDiagramPrompt,
        canPickMany: false,
        ignoreFocusOut: true
    });
    const inputFile = fileSelection ? fileSelection.label : undefined;
    if (!inputFile) return;
    
    const inputFilePath = vscode.Uri.joinPath(workspaceUri, inputFile).toString(true);

    // 4. Prompt for transformation type
    const transformationSelection = await vscode.window.showQuickPick(
        TRANSFORMATION_TYPE_PICKS,
        { placeHolder: FORM_TEXTS.transformInfo('') }
    );
    const transformationType = transformationSelection ? transformationSelection.label : undefined;

    // 5. Dispatch action via GLSP connector
    const action = TransformationAction.create({
        inputFilePath: inputFilePath,
        transformationType: transformationType
    });
    connector.dispatchAction(action);
    
    vscode.window.showInformationMessage(FORM_TEXTS.transformInfo(transformationType));
}
```

#### 3. Utility Functions

```typescript
async function showInput(prefix: string, hint: string): Promise<string | undefined> {
    return vscode.window.showInputBox({
        prompt: prefix,
        placeHolder: hint,
        ignoreFocusOut: true,
        validateInput: async input => {
            if (!input || input.trim().length === 0) {
                return FORM_TEXTS.emptyNameError;
            }
            const invalidChars = /[<>:"/\\|?*\x00-\x1F\x7F]|[\u{FDD0}-\u{FDEF}]|[\u{FFFE}\u{FFFF}]/gu;
            if (invalidChars.test(input)) {
                return FORM_TEXTS.invalidNameError;
            }
            return undefined;
        }
    });
}

function getWorkspaceRoot(): vscode.Uri {
    const workspaceFolders = vscode.workspace.workspaceFolders;
    if (!workspaceFolders || workspaceFolders.length === 0) {
        vscode.window.showErrorMessage(FORM_TEXTS.noWorkspaceFolderError);
        return vscode.Uri.file('');
    }
    return workspaceFolders[0].uri;
}
```

#### 4. Extension Integration

Commands are configured in the VS Code extension activation:

```typescript
// crom-vscode/extension/src/crom-extension.ts
import { configureCromCommandContributions } from 'crom-vscode-commands';

export async function activate(context: vscode.ExtensionContext) {
    const cromServer = /* ... GLSP server setup ... */;
    
    const commandContext: CommandContext = {
        extensionContext: context,
        diagramPrefix: 'crom',
        connector: cromServer.glspVscodeConnector
    };
    
    configureCromCommandContributions(commandContext);
}
```

#### 5. Package.json Contributions

Commands are declared in the extension manifest:

```json
{
  "contributes": {
    "commands": [
      {
        "command": "crom.newDiagram",
        "title": "New Compartment Role Object Model",
        "category": "CROM"
      },
      {
        "command": "crom.transformation",
        "title": "Transform CROM",
        "category": "CROM"
      }
    ],
    "menus": {
      "commandPalette": [
        {
          "command": "crom.newDiagram"
        },
        {
          "command": "crom.transformation"
        }
      ]
    }
  }
}
```

## Action Flow

### Client to Server Communication

```
User Action (IDE)
    ↓
Command Handler (TypeScript)
    ↓
TransformationAction (GLSP Action)
    ↓
JSON-RPC
    ↓
TransformationActionHandler (Java)
    ↓
CromToContextsJlGenerator (Transformation)
    ↓
TransformationResponseAction
    ↓
JSON-RPC
    ↓
Client receives response
    ↓
User notification (IDE)
```

### Action Classes

**Client-Side (TypeScript):**

```typescript
class TransformationAction extends RequestAction<TransformationResponseAction> {
    inputFilePath: string;
    transformationType: string;
}

class TransformationResponseAction extends ResponseAction {
    outputFilePath: string;
}
```

**Server-Side (Java):**

```java
public class TransformationAction extends RequestAction<TransformationResponseAction> {
    private String inputFilePath;
    private String transformationType;
    // getters and setters
}

public class TransformationResponseAction extends ResponseAction {
    private String outputFilePath;
    // getters and setters
}
```

## Key Differences: Theia vs VS Code

| Aspect | Theia | VS Code |
|--------|-------|---------|
| **Dependency Injection** | InversifyJS with `@inject` decorators | Direct API access via imports |
| **Command Registration** | `CommandRegistry.registerCommand()` | `vscode.commands.registerCommand()` |
| **File System API** | `FileService` (Theia abstraction) | Node.js `fs.promises` |
| **URI Handling** | `URI.resolve()` | `vscode.Uri.joinPath()` |
| **User Input** | `QuickInputService` | `vscode.window.showInputBox()` |
| **Notifications** | `MessageService` | `vscode.window.showInformationMessage()` |
| **Active Widget** | `ApplicationShell.activeWidget` | N/A (commands check context) |
| **Action Dispatch** | Direct `actionDispatcher.dispatch()` | Via `GlspVscodeConnector` |
| **Module System** | `ContainerModule` with bindings | Extension activation function |

## Input Validation

Both implementations share the same validation logic via `FORM_TEXTS`:

```typescript
validateInput: async input => {
    // Empty check
    if (!input || input.trim().length === 0) {
        return FORM_TEXTS.emptyNameError;
    }
    
    // Invalid characters for filenames
    const invalidChars = /[<>:"/\\|?*\x00-\x1F\x7F]|[\u{FDD0}-\u{FDEF}]|[\u{FFFE}\u{FFFF}]/gu;
    if (invalidChars.test(input)) {
        return FORM_TEXTS.invalidNameError;
    }
    
    return undefined;
}
```

## Error Handling

Both implementations provide consistent error handling:

1. **File Existence**: Check before creating files
2. **Workspace Validation**: Ensure workspace is open
3. **File Operations**: Catch and report I/O errors
4. **User Feedback**: Show appropriate error messages

## Testing Commands

### Theia

1. Start the Theia application
2. **File** → **New Compartment Role Object Model**
3. Open a `.crom` file
4. **Diagram** → **Transform CROM**

### VS Code

1. Install the extension
2. Open Command Palette (`Ctrl+Shift+P`)
3. Run `CROM: New Compartment Role Object Model`
4. Run `CROM: Transform CROM`

## Adding New Commands

To add a new command to both platforms:

1. **Define shared constants** in `crom-common/src/form-data/form-data.ts`
2. **Create command definition** in `crom-command-contribution/src/commands/`
3. **Implement Theia handler** in `crom-command-contribution/src/theia/crom-command-contribution.ts`
4. **Implement VS Code handler** in `crom-vscode-commands/src/crom-command-contribution.ts`
5. **Register in menus** (Theia: `registerMenus()`, VS Code: `package.json`)
6. **Add server-side handler** if needed in `server/crom.glsp/src/.../actions/`

## Resources

-   [Theia Command Contribution](https://theia-ide.org/docs/commands_keybindings/)
-   [VS Code Extension API](https://code.visualstudio.com/api/references/vscode-api)
-   [GLSP Protocol](https://eclipse.dev/glsp/documentation/)
