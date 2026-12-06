# CROM GLSP Server

This directory contains the Java-based server implementation for the CROM Diagram Editor. The server consists of three main modules that work together to provide diagram editing and model transformation capabilities.

## Architecture

**Language**: Java  
**Framework**: Eclipse GLSP Server, Eclipse EMF, Eclipse Epsilon  
**Model Foundation**: Based on Thomas Kühn's CROM metamodel ([GitHub](https://github.com/Eden-06/CROM))

## Modules

### 1. GLSP Server (`crom.glsp/`)

**Purpose**: Eclipse GLSP server implementation for diagram editing

The main server module handles all diagram-specific logic and user interactions:

-   **`CromDiagramModule.java`**: Main dependency injection and configuration module
-   **`actions/`**: Custom GLSP actions including transformation support
-   **`gmodel/`**: Graphical model factory and utilities for converting source models to visual representations
-   **`handler/`**: Action handlers for diagram operations (create, update, delete, layout)
-   **`launch/`**: Server launcher and configuration
-   **`palette/`**: Palette item provider for diagram elements

### 2. Metamodel (`crom.metamodel/`)

**Purpose**: EMF-based CROM metamodel definition

Contains the core model definitions:

-   **`model/crom_l1_composed_id.ecore`**: CROM metamodel definition
-   **`model/crom_l1_composed_id.genmodel`**: EMF code generation configuration
-   **`src-gen/`**: EMF-generated Java classes (model interfaces, implementations, factories)

### 3. Transformation (`crom.transformation/`)

**Purpose**: Model-to-code transformation using Eclipse Epsilon

Provides transformation capabilities to generate executable code from CROM models:

-   **`CromToContextsJlGenerator.java`**: Julia code generator using Contexts.jl
-   **`ResourceLoader.java`**: Template and resource management
-   **`templates/`**: EGL and EOL templates for code generation
    -   `main.egl`: Main template orchestrator
    -   `naturalType.egl`, `compartmentType.egl`, `roleType.egl`: Element-specific templates
    -   `util.eol`, `fulfillment.eol`, `inheritance.eol`: Utility operations

See **[Model Transformation Documentation](../documentation/model_transformation.md)** for details.

## Building

### Prerequisites

-   Java ≥17
-   Maven ≥3.6.0

### Build Commands

Build all modules from the server root:

```bash
cd server
mvn clean verify
```

Build individual modules:

```bash
# Build only metamodel
cd server/crom.metamodel
mvn clean install

# Build only transformation
cd server/crom.transformation
mvn clean install

# Build only GLSP server
cd server/crom.glsp
mvn clean verify
```

The compiled server JAR will be available at `crom.glsp/target/crom.glsp-0.0.4-glsp.jar`.

## Running

### Standalone Server

```bash
cd server/crom.glsp
java -jar target/crom.glsp-0.0.4-glsp.jar
```

The server will start on port 5007 by default.

### IDE Integration

-   **IntelliJ IDEA**: Use the "Launch CROM GLSP Server" run configuration
-   **VS Code**: Use the "Launch CROM GLSP Server" launch configuration

## Development

### Key Extension Points

-   **Action Handlers**: Implement `ActionHandler` for custom diagram operations
-   **Model Factory**: Extend `GModelFactory` for custom visual elements
-   **Palette Provider**: Customize `PaletteItemProvider` for available tools
-   **Transformation Templates**: Add EGL/EOL templates in `crom.transformation/src/main/resources/templates/`

### Integration with Client

The server communicates with client applications via JSON-RPC over WebSocket. Client implementations are available for:

-   Theia (`../client/crom-theia/`)
-   VS Code (`../client/crom-vscode/`)

### Command Contributions

The server supports custom commands triggered from the client:

-   **New Diagram**: Creates new `.crom` and `.notation` files
-   **Transform Model**: Generates code from CROM models using Eclipse Epsilon

See **[Command Contributions Documentation](../documentation/command_contributions.md)** for details.

## Configuration

Server configuration is handled through:

-   `crom.glsp/pom.xml`: GLSP server dependencies and build lifecycle
-   `crom.metamodel/build.properties`: EMF build-time configuration
-   `crom.metamodel/plugin.xml`: OSGi plugin definition
-   `crom.transformation/pom.xml`: Epsilon dependencies and configuration
