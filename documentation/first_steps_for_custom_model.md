# Getting Started: Adding Custom Model Elements to a GLSP Project

## Overview

This comprehensive guide walks through the complete process of adding custom model elements to a GLSP-based project. It covers both server-side and client-side implementation, providing a structured approach for developers new to the GLSP framework. The guide demonstrates the bidirectional flow between model definition, operation handling, and graphical representation.

## Understanding the GLSP Model Architecture

### The Model-View Separation

GLSP follows a clear separation between the source model (business logic) and the graphical model (visual representation):

-   **Source Model**: Contains the actual business data and relationships
-   **Graphical Model (GModel)**: Represents the visual elements displayed in the editor
-   **Transformation Layer**: Converts between source and graphical models

### The Request-Response Flow

When users interact with the diagram editor, the following flow occurs:

1. **User Action**: User clicks on a tool palette item or performs an edit operation
2. **Client Request**: Client sends an operation request to the server
3. **Server Processing**: Server executes the appropriate operation handler
4. **Model Update**: Both source model and notation data are updated
5. **GModel Generation**: Server transforms the updated model into a GModel
6. **Client Rendering**: Client receives the GModel and renders the visual representation

## Implementation Steps

### Step 1: Define Reusable Model Types

Start by defining reusable type constants for your model elements. These types serve as unique identifiers throughout the project and ensure consistency between server and client implementations. The types should follow a hierarchical naming convention that extends GLSP's default types.

**Server-Side Implementation** (`CromModelTypes.java`):

```java
public final class CromModelTypes {
    public static final String NATURAL_TYPE = DefaultTypes.NODE + ":natural_type";
    public static final String DATA_TYPE = DefaultTypes.NODE + ":data_type";
    
    public static final String INHERITANCE = DefaultTypes.EDGE + ":inheritance";
    public static final String ASSOCIATION = DefaultTypes.EDGE + ":association";
    
    public static final String HEADER_NAME = DefaultTypes.LABEL + ":header_name";
}
```

**Client-Side Implementation** (`crom-model-types.ts`):

```typescript
export namespace CromModelTypes {
    export const NATURAL_TYPE = `${DefaultTypes.NODE}:natural_type`;
    export const DATA_TYPE = `${DefaultTypes.NODE}:data_type`;
    
    export const INHERITANCE = `${DefaultTypes.EDGE}:inheritance`;
    export const ASSOCIATION = `${DefaultTypes.EDGE}:association`;
    
    export const HEADER_NAME = `${DefaultTypes.LABEL}:header_name`;
}
```

**Key Design Principles**:

-   **Hierarchical Naming**: Extend GLSP's `DefaultTypes` with specific suffixes (e.g., `node:role_type`)
-   **Mirror Structure**: Maintain identical type definitions between server (Java) and client (TypeScript)
-   **Comprehensive Coverage**: Define types for nodes, edges, labels, and compartments
-   **Namespace Organization**: Use final classes (Java) and namespaces (TypeScript) to prevent instantiation

### Step 2: Extend the Tool Palette

Update the `ToolPaletteItemProvider` to add new entries for your model elements. This makes your custom elements available to users through the diagram editor's tool palette.

**Key Considerations**:

-   Use the model types defined in Step 1 to ensure unique references
-   Group related tools logically within the palette

**Important**: Adding an entry here triggers a `CreateNodeOperation` or `CreateEdgeOperation`, but GLSP doesn't yet know how to create your custom elements until you implement the corresponding operation handlers.

### Step 3: Implement Custom Operation Handlers

Create custom `OperationHandler` classes that define how your model elements are created and modified. These handlers form the core business logic for your custom elements.

**Handler Responsibilities**:

-   Creating model elements in the backend
-   Managing corresponding GLSP graphical elements
-   Handling element-specific business rules and constraints

**Project-Specific Note**: This project uses `EMFNotation` as the base source model, requiring separate creation of both model data and notation data. The `OperationHandler` manages both aspects.

### Step 4: Register Operation Handlers

Register your custom operation handlers in the `DiagramModule` to integrate them with the GLSP framework.

**Registration Process**:

-   Add handlers to the `configureOperationHandlers` method
-   Ensure proper binding between tool palette items and handlers
-   Verify that model types match between palette and handlers

When the client sends a Create request, the framework automatically routes it to the correct handler based on the references established in previous steps.

### Step 5: Transform Source Model to GModel

Implement the transformation logic that converts your source model into the graphical representation that the client can render.

**GModelFactory Implementation**:

-   Update the registered `GModelFactory` in the `DiagramModule`
-   Implement the `fillRootElement` method to handle your custom elements
-   Build hierarchical `GModel` element trees based on the source model
-   Ensure the resulting `GModel` contains all necessary visual information

The GLSP framework calls this factory whenever it needs to generate the graphical representation for client rendering.

### Step 6: Implement Client-Side Model Types

Create corresponding client-side implementations to handle the graphical representation of your custom elements.

**Client-Side Requirements**:

-   Extend the `GModelElement` class for your custom elements
-   Implement client-side model factories for element creation
-   Register elements in the diagram module (e.g., `crom-diagram-module.ts`)
-   Ensure type consistency between server and client implementations

### Step 7: Leverage GLSP Base Types

Choose appropriate base types for your custom elements to inherit existing GLSP functionality.

**Type Selection Options**:

-   Use predefined GLSP types (`GNode`, `GEdge`, `GCompartment`, etc.)
-   Extend base types to add custom properties, behavior and features
-   Reference the project's `model.ts` file for implementation examples

**Design Consideration**: Inheriting from appropriate base types provides built-in functionality while allowing customization for specific requirements.

### Step 8: Add Custom Client-Side Rendering

Implement custom rendering logic to control how your model elements appear in the diagram editor.

**Rendering Approaches**:

-   Create custom renderers extending existing GLSP renderers
-   Implement new renderers that return SVG elements
-   Use React-like component structures for complex elements
-   Apply custom styling and interaction behaviors

These renderers determine the visual appearance and user interaction patterns for your custom elements.

## Implementation Workflow

The complete implementation follows this sequence:

1. **Define Types**: Establish consistent identifiers
2. **Extend Palette**: Make elements available to users
3. **Implement Handlers**: Define creation and modification logic
4. **Register Handlers**: Integrate with GLSP framework
5. **Transform Models**: Convert source to graphical representation
6. **Client Types**: Mirror server types on client-side
7. **Base Types**: Choose appropriate GLSP foundations
8. **Custom Rendering**: Control visual appearance and behavior

## Key Success Factors

-   **Consistency**: Maintain type consistency between server and client
-   **Separation of Concerns**: Keep model logic separate from rendering logic
-   **Incremental Development**: Test each step before proceeding to the next
-   **Code Reuse**: Leverage existing GLSP patterns and base types
-   **Documentation**: Reference existing implementations for guidance

## Conclusion

Adding custom model elements to a GLSP project requires coordinated implementation across multiple layers. By following this structured approach, you ensure that your custom elements integrate seamlessly with the GLSP framework while maintaining consistency and extensibility. Each step builds upon the previous ones, creating a complete implementation that handles both business logic and visual representation.
