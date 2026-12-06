# Creating Custom Models and Views in Sprotty

## Overview

This guide covers the essential patterns and techniques for creating custom model classes and view renderers in Sprotty/GLSP-based diagram editors. It demonstrates how to leverage inheritance, feature composition, and rendering strategies to build powerful and flexible diagram elements.

## Custom Model Classes

### The Power of Model Extension

Model classes in Sprotty provide a powerful mechanism for extending base functionality through inheritance and feature composition. This approach enables developers to create reusable, feature-rich components without repetitive configuration.

### Feature-Enhanced Models

**Problem**: Default GLSP elements often lack desired features that need to be enabled individually for each element.

**Solution**: Create custom model classes that include features by default.

#### Example: EditableGLabel

```typescript
export class EditableGLabel extends GLabel implements EditableLabel {
    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === editLabelFeature;
    }
}
```

**Benefits**:

-   **No Repetition**: Avoid enabling `editLabelFeature` for every label element in the diagram module
-   **Consistency**: Ensures all labels of this type have consistent behavior
-   **Maintainability**: Changes to feature set only need to be made in one place

**Registration Simplification**:

```typescript
// Instead of repeating feature configuration:
// configureModelElement(context, CromModelTypes.HEADER_NAME, GLabel, GLabelView, { enable: [editLabelFeature] });
// configureModelElement(context, CromModelTypes.TYPED_ELEMENT_NAME, GLabel, GLabelView, { enable: [editLabelFeature] });

// Use the enhanced model:
configureModelElement(context, CromModelTypes.HEADER_NAME, EditableGLabel, GLabelView);
configureModelElement(context, CromModelTypes.TYPED_ELEMENT_NAME, EditableGLabel, GLabelView);
```

### Accessing Sub-Elements in Models

Model classes can provide convenient getters for accessing child elements, making them easily available in views and other parts of the application.

#### Example: CromTypeNode with Container Getters

```typescript
export class CromTypeNode extends LabeledNode {
    get headerContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT_HEADER && element.id.endsWith('_header'))
        );
    }

    get attributesContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_attributes'))
        );
    }

    get operationsContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_operations'))
        );
    }
}
```

**Usage in Views**: These getters enable precise positioning of visual elements based on sub-element bounds:

```typescript
protected renderFirstSeparatorLine(node: CromTypeNode): VNode {
    return (
        <line
            x1={0}
            y1={Math.max(0, node.headerContainer.bounds.height)}
            x2={Math.max(0, node.bounds.width)}
            y2={Math.max(0, node.headerContainer.bounds.height)}
            class-separator-line={true}
        />
    );
}
```

## View Rendering Strategies

### renderChildren() vs renderElement()

Understanding the difference between rendering methods is crucial for maintaining element functionality.

**renderChildren(node)**:

-   **Purpose**: Renders all child elements of a node
-   **Features**: Preserves all element features (selectability, resizing, interaction)
-   **Usage**: Standard approach for most container elements

**renderElement(specificElement)**:

-   **Purpose**: Renders a specific element directly
-   **Limitations**: May lose features like selectability and resizability
-   **Usage**: Should be used carefully, typically for static content

**Example Problem**:

```typescript
// INCORRECT - Features may be lost:
render(node: CromTypeNode, context: RenderingContext): VNode {
    return (
        <g>
            <rect />
            {context.renderElement(node.attributesContainer)} // Loses interactivity
        </g>
    );
}

// CORRECT - Preserves all features:
render(node: CromTypeNode, context: RenderingContext): VNode {
    return (
        <g>
            <rect />
            {context.renderChildren(node)} // Maintains all element features
        </g>
    );
}
```

**Key Takeaway**: Use `renderChildren()` unless you have a specific reason to render individual elements and understand the feature implications.

## Layout Control with layoutableChildFeature

The `layoutableChildFeature` controls whether elements participate in automatic layout algorithms. Understanding when to enable or disable this feature is essential for proper element positioning.

### Example 1: Filler Elements

**Use Case**: Empty compartments need visual space to remain visible and clickable.

**Implementation**: Use pre-rendered shapes as filler elements:

```typescript
// In diagram module:
overrideModelElement(context, DefaultTypes.SHAPE_PRE_RENDERED, GShapedPreRenderedElement, PreRenderedView, {
    enable: [layoutableChildFeature] // Enable layout participation
});
```

**Result**: The 4px filler element participates in compartment layout, ensuring empty compartments have minimum height.

### Example 2: Manually Positioned Labels

**Use Case**: Part amount labels need custom positioning above role nodes, outside normal layout flow.

**Implementation**: Disable layout and use manual positioning:

```typescript
// In diagram module - disable layout participation:
configureModelElement(context, CromModelTypes.PART_AMOUNT, EditableGLabel, GLabelView, { 
    disable: [layoutableChildFeature] 
});

// In view - manual positioning:
private renderPartAmountLabel(node: CromRoleTypeNode, context: RenderingContext): VNode | undefined {
    if (!node.partAmountLabel || !this.isVisible(node.partAmountLabel, context)) {
        return undefined;
    }

    return (
        <text
            class-part-amount-label={true}
            x={node.bounds.width / 2}
            y={-5} // Position above the node
            transform={`translate(${node.partAmountLabel.position.x}, ${node.partAmountLabel.position.y})`}
        >
            {node.partAmountLabel.text}
        </text>
    );
}
```

**Result**: Label appears above the node without affecting the node's internal layout.

## Custom Edge Views

### Trimming Edge Endpoints

Edge views often need to trim endpoints to prevent visual overlap with node shapes or to create clean arrow connections.

**Base Implementation**: Create a trimmed edge view base class:

```typescript
@injectable()
export abstract class TrimmedGEdgeView extends GEdgeView {
    protected abstract readonly shortenDistance: number;
    protected abstract readonly trimFirstSegment: boolean;

    protected trimSegmentEndpoints(segments: Point[], offset: number): Point[] {
        if (segments.length < 2) return segments;

        const trimmed: Point[] = [...segments];

        // Trim first segment if enabled
        if (this.trimFirstSegment) {
            const startDir = Point.normalize(Point.subtract(segments[1], segments[0]));
            trimmed[0] = Point.add(segments[0], { x: startDir.x * offset, y: startDir.y * offset });
        }

        // Trim last segment
        const endDir = Point.normalize(Point.subtract(segments[segments.length - 2], segments[segments.length - 1]));
        trimmed[trimmed.length - 1] = Point.add(segments[segments.length - 1], { x: endDir.x * offset, y: endDir.y * offset });

        return trimmed;
    }
}
```

### Using renderAdditionals for Decorations

The `renderAdditionals` method is the standard way to add arrowheads, decorations, and other elements to edges.

#### Example: Single Arrow Edge

```typescript
@injectable()
export class SingleArrowEdgeView extends TrimmedGEdgeView {
    protected override shortenDistance = 2;
    protected override trimFirstSegment = false;

    protected override renderAdditionals(edge: GEdge, segments: Point[], context: RenderingContext): VNode[] {
        const additionals = super.renderAdditionals(edge, segments, context);
        const p1 = segments[segments.length - 2];
        const p2 = segments[segments.length - 1];

        const arrowPath = 'M 9,-5 L 0,0 L 9,5 Z';
        const offset = 1;

        const arrow = (
            <path
                class-sprotty-edge={true}
                class-triangle={true}
                d={arrowPath}
                transform={`rotate(${toDegrees(angleOfPoint(Point.subtract(p1, p2)))} ${p2.x} ${p2.y}) 
                              translate(${p2.x} ${p2.y})
                              translate(${offset}, 0)`}
            />
        );
        additionals.push(arrow);
        return additionals;
    }
}
```

**Benefits**:

-   **Clean Connections**: Trimmed edges don't overlap with node shapes
-   **Professional Appearance**: Proper arrowhead positioning and rotation
-   **Reusability**: Base class can be extended for different arrow types

## CSS Styling Strategies

### Hierarchical Styling with context-fill

Sprotty uses a hierarchical CSS approach that allows dynamic styling while maintaining clean separation of concerns.

### Base Context Styling

**Foundation CSS**: Start with context-aware base styles:

```css
.sprotty-node,
.sprotty-comp,
.sprotty-label,
.sprotty-edge {
    fill: context-fill; /* Allows dynamic color assignment */
}
```

**Benefits**:

-   **Dynamic Colors**: Sprotty can programmatically change colors
-   **Consistency**: Ensures all elements respond to theme changes
-   **Flexibility**: Provides foundation for more specific styling

### Specific Node Type Styling

**Layer specific styles on top of base styles**:

```css
/* Base context-fill is overridden for specific node types */
.natural-type-node > .sprotty-node,
.data-type-node > .sprotty-node,
.compartment-type-node > .sprotty-node {
    fill: white;
    stroke: black;
    stroke-width: 1px;
}

.role-type-node > .sprotty-node {
    fill: #e3e3e3;
    stroke: black;
    stroke-width: 1px;
}

.role-group-node > .sprotty-node {
    fill: context-fill;
    stroke: black;
    stroke-width: 1px;
    stroke-dasharray: 4, 2; /* Dashed outline for role groups */
}
```

### State-Based Styling

**Interactive states override base styles**:

```css
.sprotty-node.selected {
    stroke-width: 2px !important; /* Emphasize selection */
}

.selection-feedback {
    fill: none;
    stroke: grey;
    stroke-width: 0;
}

.selection-feedback.selected {
    stroke-width: 0.5; /* Subtle selection indicator */
}
```

### Typography Hierarchy

**Consistent text styling across the diagram**:

```css
/* Base font size */
.sprotty text {
    font-size: 12px;
}

/* Specialized text styles */
.bold-title {
    font-size: 14px !important;
    font-weight: bold;
}

.part-amount-label {
    font-size: 8px !important;
    font-weight: normal;
    text-anchor: middle !important;
}
```

## Best Practices and Design Patterns

### Model Design Principles

1. **Feature Composition**: Use inheritance to bundle commonly used features
2. **Convenient Access**: Provide getter methods for frequently accessed child elements
3. **Type Safety**: Use specific return types for child element getters
4. **Documentation**: Document the purpose and usage of custom model classes

### View Implementation Guidelines

1. **Preserve Features**: Use `renderChildren()` to maintain element interactivity
2. **Layout Awareness**: Understand when to enable/disable `layoutableChildFeature`
3. **Clean Rendering**: Use trimmed edges and proper positioning for professional appearance
4. **Separation of Concerns**: Keep styling in CSS, positioning logic in views

### CSS Organization

1. **Hierarchical Structure**: Start with base styles, add specificity progressively
2. **Context Awareness**: Use `context-fill` for dynamic theming support
3. **State Management**: Handle interactive states (selected, hover) consistently
4. **Performance**: Use efficient selectors and avoid overly complex rules

## Conclusion

Creating effective custom models and views in Sprotty requires understanding the interplay between inheritance, features, rendering strategies, and styling. By following these patterns, you can build maintainable, feature-rich diagram editors that provide excellent user experiences while remaining flexible and extensible.

The key is to leverage Sprotty's architecture rather than fighting against it: use inheritance for feature composition, respect the rendering pipeline, and structure CSS for both immediate needs and future flexibility.
