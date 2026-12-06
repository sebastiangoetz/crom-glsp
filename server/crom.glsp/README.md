# CROM GLSP Server

This directory contains the Java-based GLSP server implementation for the CROM Diagram Editor. The server handles all diagram-specific logic, model management, and server-side operations using the Eclipse GLSP framework and Eclipse EMF.

## Architecture

**Language**: Java  
**Framework**: Eclipse GLSP Server, Eclipse EMF  
**Model Foundation**: Based on Thomas Kühn's CROM metamodel ([GitHub](https://github.com/Eden-06/CROM))

## Key Components

### Model Definitions (`model/`)

-   `crom_l1_composed_id.ecore`: CROM metamodel definition
-   `crom_l1_composed_id.genmodel`: EMF code generation configuration

### Source Code (`src/main/java/de/tu_dresden/inf/st/glsp/crom/`)

-   **`CromDiagramModule.java`**: Main dependency injection and configuration module
-   **`gmodel/`**: Graphical model factory and utilities for converting source models to visual representations
-   **`handler/`**: Action handlers for diagram operations (create, update, delete, layout)
-   **`launch/`**: Server launcher and configuration
-   **`palette/`**: Palette item provider for diagram elements

### Generated Code (`src-gen/`)

-   EMF-generated Java classes from the CROM metamodel
-   Model interfaces, implementations, and factory classes

## Building

### Prerequisites

-   Java ≥17
-   Maven ≥3.6.0

### Build Commands

```bash
# Build and verify
mvn clean verify

# Clean build artifacts
mvn clean
```

The compiled server JAR will be available at `target/crom.glsp-0.0.4-glsp.jar`.

## Running

### Standalone Server

```bash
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

### Integration with Client

The server communicates with client applications via JSON-RPC over WebSocket. Client implementations are available for:

-   Theia (`../client/crom-theia/`)
-   VS Code (`../client/crom-vscode/`)

## Configuration

Server configuration is handled through:

-   `build.properties`: Build-time configuration
-   `plugin.xml`: OSGi plugin definition
-   `pom.xml`: Maven dependencies and build lifecycle
