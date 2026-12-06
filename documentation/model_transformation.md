# CROM Model Transformation

This document describes the model transformation capabilities of the CROM GLSP project, which enables automatic code generation from CROM models using Eclipse Epsilon.

## Overview

The `crom.transformation` module provides functionality to transform CROM (Compartment Role Object Model) diagrams into executable code. Currently, it supports transformation to Julia code using the [Contexts.jl](https://github.com/cgutsche/Contexts.jl) library for context-oriented programming.

## Architecture

### Technology Stack

-   **Eclipse Epsilon**: Template-based model transformation framework
    -   **EGL (Epsilon Generation Language)**: Template engine for code generation
    -   **EOL (Epsilon Object Language)**: Scripting language for model operations
    -   **EMC (Epsilon Model Connectivity)**: Model loading and management
-   **EMF (Eclipse Modeling Framework)**: CROM metamodel representation

### Key Components

```
server/crom.transformation/
├── src/main/java/
│   └── de/tu_dresden/inf/st/crom/transformation/
│       ├── CromToContextsJlGenerator.java    # Main transformation logic
│       └── ResourceLoader.java                # Template and model resource handling
└── src/main/resources/
    └── templates/
        ├── main.egl                           # Main EGL entry point
        ├── naturalType.egl                    # Natural type generation
        ├── dataType.egl                       # Data type generation
        ├── compartmentType.egl                # Compartment type generation
        ├── roleType.egl                       # Role type generation
        ├── relationship.egl                   # Relationship generation
        ├── attribute.egl                      # Attribute generation
        ├── operation.egl                      # Operation generation
        ├── parameter.egl                      # Parameter generation
        ├── roleGroup.egl                      # Role group generation
        ├── fulfillment.eol                    # Fulfillment constraints (EOL)
        ├── inheritance.eol                    # Inheritance logic (EOL)
        ├── roleGroup.eol                      # Role group logic (EOL)
        └── util.eol                           # Utility functions (EOL)
```

## Transformation Process

### 1. Model Loading

The transformation begins by loading the CROM metamodel and the source model instance:

```java
EmfModel model = getCromModel(inputModelPath);
model.setMetamodelFile("crom_l1_composed_id.ecore");
model.load();
```

The CROM metamodel (`crom_l1_composed_id.ecore`) defines the structure of CROM models, including:

-   **Model Elements**: Natural Types, Data Types, Compartment Types, Role Types
-   **Relationships**: Associations, Fulfillments, Inheritance
-   **Constraints**: Role Groups, Intra-Relationship Constraints, Role Constraints

### 2. Template Processing

The EGL template engine processes the loaded model:

1. **Template Parsing**: Load and parse the main EGL template (`main.egl`)
2. **Model Binding**: Bind the CROM model to the template context
3. **Template Execution**: Execute the template to generate code
4. **Post-Processing**: Clean up extra blank lines and format output

### 3. Code Generation

The main template (`main.egl`) orchestrates the generation process:

```egl
using Contexts    # Julia dependency

[% for (naturalType in CROM!NaturalType.all()) { %]
[%=naturalType.createNaturalType()%]
[% } %]

[% for (compartmentType in CROM!CompartmentType.all()) { %]
[%=compartmentType.createCompartmentType()%]
[% } %]
```

Each CROM element is transformed using specialized templates:

-   **Natural Types**: Converted to Julia structs with attributes and operations
-   **Compartment Types**: Converted to dynamic context types
-   **Data Types**: Converted to Julia type definitions
-   **Role Types**: Embedded within compartment definitions
-   **Relationships**: Converted to associations between types

### 4. Output Generation

The generated code is written to the specified output location:

```java
Path outputPath = Paths.get(outputFileUrl.toURI());
Files.createDirectories(outputPath.getParent());
Files.writeString(outputPath, generatedCode);
```

## Using the Transformation

### Programmatic API

```java
// Using file paths
CromToContextsJlGenerator.generate(
    "path/to/model.crom",
    "path/to/output.jl"
);

// Using URIs
URI inputUri = new URI("file:///path/to/model.crom");
URI outputUri = new URI("file:///path/to/output.jl");
CromToContextsJlGenerator.generate(inputUri, outputUri);

// Using URLs
URL inputUrl = new URL("file:///path/to/model.crom");
URL outputUrl = new URL("file:///path/to/output.jl");
CromToContextsJlGenerator.generate(inputUrl, outputUrl);
```

### IDE Integration

The transformation is integrated into both Theia and VS Code through command contributions:

#### Theia

1. Open a `.crom` file in the diagram editor
2. Go to **Diagram** menu → **Transform CROM**
3. Select transformation type: `Contexts.jl`
4. Generated code will be saved to `workspace/out/<filename>.jl`

#### VS Code

1. Open a workspace with `.crom` files
2. Run command: **CROM: Transform CROM** (via Command Palette)
3. Select the source `.crom` file
4. Select transformation type: `Contexts.jl`
5. Generated code will be saved to `workspace/out/<filename>.jl`

### Server Integration

The transformation is triggered via GLSP actions:

```typescript
// Client sends TransformationAction
const action = TransformationAction.create({
    inputFilePath: '/path/to/model.crom',
    transformationType: 'Contexts.jl'
});
await actionDispatcher.dispatch(action);

// Server processes and responds with TransformationResponseAction
```

## EGL Templates

### Template Structure

Each EGL template follows a consistent pattern:

1. **Import Dependencies**: Import other templates and utility modules
2. **Operation Definition**: Define EGL operations for code generation
3. **Code Generation**: Generate Julia code with proper formatting

Example from `naturalType.egl`:

```egl
[% operation NaturalType createNaturalType() {
    var name = self.name;
    var attributes = self.attributes;
    var operations = self.operations;
%]
struct [%=name%]
[% for (attr in attributes) { %]
    [%=attr.createAttribute()%]
[% } %]
end
[% } %]
```

### EOL Utility Functions

EOL scripts provide reusable logic for transformation:

-   **`util.eol`**: Common utilities for type checking, name formatting
-   **`fulfillment.eol`**: Processing role fulfillment relationships
-   **`inheritance.eol`**: Handling inheritance hierarchies
-   **`roleGroup.eol`**: Managing role group constraints

### Extending Templates

To add support for new target languages or frameworks:

1. **Create New Templates**: Add `.egl` and `.eol` files in `src/main/resources/templates/`
2. **Implement Generator**: Create a new generator class similar to `CromToContextsJlGenerator`
3. **Register Transformation Type**: Add to `TRANSFORMATION_TYPE_PICKS` in `form-data.ts`
4. **Update Action Handler**: Extend `TransformationActionHandler` with new case

## Transformation Features

### Supported CROM Elements

**Fully Supported:**

-   Natural Types with attributes and operations
-   Data Types
-   Compartment Types with role types
-   Associations
-   Fulfillment relationships
-   Inheritance (Natural, Data, Roles)

**Partially Supported:**

-   Role Group constraints (limited to basic constraints)
-   Complex constraints (may require manual adjustments)

**Not Supported:**

-   Compartment Inheritance (structural limitation)
-   Intra-relationship constraints (not included in transformation)
-   Role constraints (not included in transformation)

### Output Characteristics

The generated Julia code includes:

-   **Type Definitions**: Structs for natural types and data types
-   **Context Definitions**: Dynamic teams for compartments using Contexts.jl
-   **Relationships**: Associations between types
-   **Inheritance**: Mix of inheritance and composition
-   **Comments**: TODO markers for manual adjustments
-   **Disclaimer**: Header warning about potential manual adjustments

### Known Limitations

1. **Manual Adjustments Required**: The generated code may need refinement for complex models
2. **Instantiation Order**: Type dependencies may require reordering
3. **Constraint Translation**: Some CROM constraints don't map directly to Julia
4. **Role Groups**: Represented as dynamic teams but with limited constraint support

## Resources

-   [Eclipse Epsilon Documentation](https://eclipse.dev/epsilon/)
-   [EGL Language Reference](https://eclipse.dev/epsilon/doc/egl/)
-   [EOL Language Reference](https://eclipse.dev/epsilon/doc/eol/)
-   [Contexts.jl Repository](https://github.com/cgutsche/Contexts.jl)
-   [CROM Metamodel (Original)](https://github.com/Eden-06/CROM)
