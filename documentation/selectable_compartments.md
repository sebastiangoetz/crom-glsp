# Implementing Selectable Compartments in GLSP

## Overview

This guide explains how to implement selectable, hoverable, and deletable compartments in a GLSP-based diagram editor. It covers the architectural decisions behind using `GCompartment` instead of `GNode` for certain elements, the implementation of custom features, and the necessary bug fixes to ensure proper behavior.

## Understanding Compartments vs Nodes in Auto-Layout

### The Layout Challenge

When implementing auto-layouted sub-elements within a container (such as attributes within a class), the choice between `GNode` and `GCompartment` significantly impacts layout behavior:

**GNode Characteristics**:

-   Requires explicit bounds (size and position) to be rendered properly
-   Must be _manually_ positioned and sized
-   Does not integrate well with automatic layout algorithms
-   Suitable for freeform positioning scenarios

**GCompartment Characteristics**:

-   Automatically positioned by layout algorithms (e.g., `vbox`, `hbox`)
-   Works seamlessly with `resizeContainer()` behavior
-   Ideal for structured, auto-layouted content
-   No explicit bounds required

### Design Decision: Compartments for Auto-Layout

For elements that need to be auto-layouted within a parent container, using `GCompartment` is the correct architectural choice:

```typescript
// Instead of defining an attribute as a GNode:
// configureModelElement(context, CromModelTypes.ATTRIBUTE, GNode, GNodeView);

// Use GCompartment for auto-layout compatibility:
configureModelElement(context, CromModelTypes.ATTRIBUTE, FeatureCompartment, GCompartmentView);
```

**Example**: In a UML-like class diagram, attributes should be compartments within the attributes section, not independent nodes, to ensure they stack vertically and resize the parent container appropriately.

## Implementing Interactive Compartments

### The Feature Gap

By default, `GCompartment` lacks interactive features that users expect from diagram elements:

-   **Not Selectable**: Cannot be clicked and highlighted
-   **Not Hoverable**: No visual feedback on mouse hover
-   **Not Deletable**: Cannot be removed via keyboard shortcuts or context menus

### Custom Model Extension

Create a custom compartment class that extends `GCompartment` with the necessary features:

```typescript
export class FeatureCompartment extends GCompartment implements Selectable, Deletable, Hoverable {
    selected = false;
    hoverFeedback = false;

    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || 
               feature === selectFeature || 
               feature === deletableFeature || 
               feature === hoverFeedbackFeature;
    }
}
```

**Key Implementation Details**:

-   **Feature Declaration**: Implement the required interfaces (`Selectable`, `Deletable`, `Hoverable`)
-   **State Properties**: Add `selected` and `hoverFeedback` boolean properties
-   **Feature Override**: Override `hasFeature()` to declare support for the new features

### Registration in Dependency Injection

Register the custom compartment in the diagram module:

```typescript
configureModelElement(context, CromModelTypes.ATTRIBUTE, FeatureCompartment, GCompartmentView);
configureModelElement(context, CromModelTypes.OPERATION, FeatureCompartment, GCompartmentView);
configureModelElement(context, CromModelTypes.PARAMETER, FeatureCompartment, GCompartmentView);
```

## Visual Feedback Implementation

### The Feedback Challenge

Standard GLSP selection feedback is designed for nodes with bounds. Compartments need custom visual feedback to indicate selection and hover states.

### Custom VNode Postprocessor

The `FeatureCompartmentSelectionFeedback` class implements `IVNodePostprocessor` to add visual feedback:

```typescript
@injectable()
export class FeatureCompartmentSelectionFeedback implements IVNodePostprocessor {
    decorate(vnode: VNode, element: GModelElement): VNode {
        if (element instanceof FeatureCompartment && (element.hoverFeedback || element.selected)) {
            const vPadding = 1;
            const hPadding = 2;

            const feedback: any = (
                <rect
                    x={-hPadding}
                    y={-vPadding}
                    width={element.bounds.width + 2 * hPadding}
                    height={element.bounds.height + 2 * vPadding}
                    class-selection-feedback={true}
                    class-hover={element.hoverFeedback}
                    class-selected={element.selected}
                />
            );
            
            if (!vnode.children) {
                vnode.children = [];
            }
            vnode.children.push(feedback);
        }
        return vnode;
    }
}
```

**Implementation Details**:

-   **Conditional Rendering**: Only adds feedback when element is selected or hovered
-   **Dynamic Sizing**: Calculates feedback rectangle based on element bounds (automatically generated)
-   **CSS Classes**: Uses CSS classes for styling (`class-selection-feedback`, `class-hover`, `class-selected`)
-   **Padding**: Adds visual padding around the element for better visibility

### Registration and CSS Styling

Register the postprocessor in the diagram module:

```typescript
bind(TYPES.IVNodePostprocessor).to(FeatureCompartmentSelectionFeedback);
```

Add corresponding CSS for visual styling.

## Bug Fix: Custom BringToFront Command

### The Problem

The default `BringToFrontCommand` moves selected elements to the end of their parent's children array. This behavior causes issues with compartments, particularly when the parent element is configured as **resizable**.

**Standard Behavior**:

-   **Nodes with Bounds**: Moving to end of children array has no visual effect due to absolute positioning
-   **Compartments**: Moving to end of children array changes the visual order in layout algorithms

**Root Cause**: The problem is specifically triggered when a parent element has the **resizable** feature enabled. When an element is selected within a resizable parent, GLSP triggers a rerendering of the GModel, which processes the `BringToFrontCommand` and causes the unexpected reordering.

**Problematic Scenario**:

1. Parent element is configured as resizable
2. User selects an attribute compartment within the resizable parent
3. GLSP automatically executes `BringToFrontCommand` due to selection
4. GModel rerendering is triggered by the resizable parent
5. Attribute moves to bottom of the attributes list
6. Visual order changes unexpectedly

### The Solution

Implement a custom `BringToFrontCommand` that prevents reordering for compartments within structured containers:

```typescript
@injectable()
export class CromBringToFrontCommand extends BringToFrontCommand {
    protected override bringToFront(selection: ZOrderElement): void {
        const element = selection.element;

        if (element.parent.type === CromModelTypes.STRUCTURED_COMPARTMENT) {
            const childrenLength = element.parent.children.length;
            element.parent.move(element, childrenLength - 1);
        }
    }
}
```

**Key Features**:

-   **Conditional Logic**: Only applies custom behavior to structured compartments
-   **Preservation of Order**: Prevents unexpected reordering of auto-layouted elements
-   **Selective Override**: Maintains standard behavior for other element types

### Command Registration

Replace the default command in the diagram module:

```typescript
rebind(BringToFrontCommand).to(CromBringToFrontCommand);
```

### Related Discussion

This bug fix addresses issues discussed in the GLSP community:

-   **Discussion**: [Selected item moves to the bottom of a compartment](https://github.com/eclipse-glsp/glsp/discussions/1550)
-   **Issue**: [Remove moving selectable sub items to the bottom of a compartment when it is resizable](https://github.com/eclipse-glsp/glsp/issues/1554)

These references provide additional context and community insights into the problem and potential alternative solutions.

## Integration and Best Practices

### Complete Implementation Checklist

1. **Define Custom Compartment Class**
   -   Extend `GCompartment`
   -   Implement required feature interfaces
   -   Override `hasFeature()` method

2. **Register Model Elements**
   -   Use `configureModelElement()` in diagram module
   -   Map custom compartment to appropriate view

3. **Implement Visual Feedback**
   -   Create `IVNodePostprocessor` implementation
   -   Register postprocessor in DI container
   -   Add CSS styling for feedback states

4. **Fix Selection Behavior**
   -   Implement custom `BringToFrontCommand`
   -   Rebind command in diagram module
   -   Test with structured compartments

## Conclusion

Implementing selectable compartments in GLSP requires careful consideration of layout behavior, feature implementation, and interaction patterns. By using `GCompartment` for auto-layout compatibility, extending it with interactive features, implementing custom visual feedback, and fixing selection behavior, you can create intuitive and responsive diagram elements that integrate seamlessly with GLSP's architecture.

This approach provides the best of both worlds: the automatic layout benefits of compartments with the interactive capabilities users expect from diagram elements.
