# CROM GLSP Client

This directory contains the TypeScript/JavaScript client applications and IDE integrations for the CROM Diagram Editor. The client provides diagram rendering, user interactions, and integrations for multiple development environments.

## Architecture

**Language**: TypeScript/JavaScript  
**Framework**: Sprotty, GLSP Client, Lerna (monorepo management)  
**Build System**: Yarn workspaces with Lerna for package coordination

## Monorepo Structure

This client directory is organized as a monorepo containing multiple related packages:

```text
client/
├── crom-theia/                        # Theia integration
│   ├── crom-browser-app/              # Standalone Theia application
│   └── extension/                     # Theia extension
├── crom-vscode/                       # VS Code integration
│   ├── extension/                     # Extension host process
│   └── webview/                       # Webview diagram editor
├── packages/                          # Shared packages
│   ├── crom-common/                   # Shared types and utilities
│   ├── crom-command-contribution/     # Theia command handlers
│   ├── crom-sprotty/                  # Core diagram rendering
│   └── crom-vscode-commands/          # VS Code command handlers
├── workspace/                         # Example workspace
├── lerna.json                         # Lerna monorepo configuration
├── package.json                       # Root package configuration
├── tsconfig.eslint.json               # ESLint TypeScript configuration
└── tsconfig.json                      # TypeScript configuration
```

## Core Components

### 1. CROM Common Package (`packages/crom-common/`)

**Purpose**: Shared types, constants, and utilities for all client applications

**Key Features**:

-   GLSP action definitions (TransformationAction, TransformationResponseAction)
-   UI constants and user prompts (FORM_TEXTS)
-   File templates for `.crom` and `.notation` files
-   Type-safe model definitions synchronized with server
-   Transformation type definitions

### 2. CROM Sprotty Package (`packages/crom-sprotty/`)

**Purpose**: Core diagram rendering and interaction logic shared across all client applications

**Key Features**:

-   Custom model classes extending Sprotty's base models
-   Specialized view components for CROM elements (compartments, roles, relationships)
-   Custom features (selection, deletion, hover feedback)
-   Freeform compartment positioning with snapping
-   Context menu integration
-   Transformation action handling
-   Bring-to-front command for element layering

### 3. Command Contribution Packages

#### Theia Commands (`packages/crom-command-contribution/`)

**Purpose**: Theia-specific command implementations

**Features**:

-   New diagram creation command
-   Model transformation command
-   Dependency injection integration
-   Menu contributions (File menu, Navigator context menu, Diagram menu)

#### VS Code Commands (`packages/crom-vscode-commands/`)

**Purpose**: VS Code-specific command implementations

**Features**:

-   New diagram creation command
-   Duplication diagram command
-   Model transformation command
-   Command palette integration
-   File system operations via Node.js APIs

See **[Command Contributions Documentation](../documentation/command_contributions.md)** for details.

### 4. Theia Integration (`crom-theia/`)

#### Browser Application (`crom-theia/crom-browser-app/`)

**Purpose**: Standalone Theia application with embedded CROM editor

**Features**:

-   Complete web-based IDE experience
-   File management and project structure
-   Integrated CROM diagram editor
-   No installation required - runs in browser

#### Extension (`crom-theia/extension/`)

**Purpose**: Theia extension providing CROM diagram editing capabilities

**Architecture**:

-   **Frontend** (`src/browser/`): UI components and diagram integration
-   **Backend** (`src/node/`): File handling and GLSP server communication
-   **Common** (`src/common/`): Shared interfaces and protocols

**Features**:

-   File association for `.crom` files
-   Menu contributions via command contribution package
-   Project explorer integration
-   GLSP server integration

### 5. VS Code Extension (`crom-vscode/`)

**Purpose**: Complete VS Code integration with extension and webview components

**Structure**:

-   **Extension** (`extension/`): VS Code extension host process
-   **Webview** (`webview/`): Embedded diagram editor component

**Features**:

-   Native VS Code extension experience
-   Custom editor for `.crom` files
-   Integrated debugging support
-   Command palette integration
-   Extension marketplace distribution

## Building

### Prerequisites

-   Node.js ≥18
-   Yarn ≥1.7.0 <2

### Build Commands

```bash
# Install all dependencies
yarn

# Build all packages
yarn build

# Build specific targets
yarn build:theia     # Build Theia application
yarn build:vscode    # Build VS Code extension

# Clean build artifacts
yarn clean
```

### Package Management

The monorepo uses Yarn workspaces for dependency management and Lerna for package coordination:

-   **Yarn Workspaces**: Manages dependencies and enables cross-package linking
-   **Lerna**: Coordinates package versioning and publishing
-   **TypeScript Project References**: Enables incremental compilation

## Running

### Theia Browser Application

```bash
# Start Theia browser application with embedded server
cd crom-theia/crom-browser-app
yarn start

# Start Theia browser application with external server
yarn start:external
```

Access at `http://localhost:3000`

### VS Code Extension Development

```bash
# Package extension
cd crom-vscode/extension
yarn package

# Install locally
code --install-extension crom-vscode.vsix
```

Or use VS Code's launch configurations for debugging:

-   **Extension with embedded server**: Launches extension with embedded GLSP server
-   **Extension with external server**: Launches extension connecting to external GLSP server

## User Commands

Both Theia and VS Code provide the following commands:

### New CROM Diagram

Creates a new CROM diagram with corresponding `.crom` and `.notation` files.

-   **Theia**: File → New Compartment Role Object Model, or right-click in Explorer → New Compartment Role Object Model
-   **VS Code**: Command Palette → "CROM: New Compartment Role Object Model"

### Transform CROM

Transforms a CROM model to executable code using Eclipse Epsilon templates.

-   **Theia**: Open diagram → Diagram → Transform CROM
-   **VS Code**: Command Palette → "CROM: Transform CROM"

Currently supported transformations:

-   **Contexts.jl**: Generates Julia code using the Contexts.jl library

Output is saved to `workspace/out/<filename>.jl`

### Customize Element Backgrounds

Select a compartment type, role type, or natural type and open its context menu to set a background color. Choose a color, then select **Apply** to save it to the diagram's `.notation` file; **Cancel** discards the selection. Colors are restored when the diagram is reopened. Use **Reset background color** in the context menu to restore the default color.

## Deployment

### Theia Application

```bash
# Build production bundle
yarn theia-extension build:prod
```

### VS Code Extension

```bash
# Package for marketplace
yarn package

# Publish to marketplace
vsce publish
```

## Configuration

### TypeScript Configuration

-   Root `tsconfig.json`: Shared TypeScript project references
-   Package-specific configs: Override settings per package
-   ESLint integration: Consistent code style across packages

### Build Configuration

-   Webpack configs: Bundling for web deployment
-   Lerna config: Package management and versioning
-   Yarn workspaces: Dependency resolution and linking

### IDE Integration

-   VS Code settings: Debugging and development configurations
-   Launch configurations: Multi-target debugging setup

This client architecture enables consistent diagram editing experiences across multiple IDE platforms while maintaining shared core functionality and development efficiency through the monorepo structure.
