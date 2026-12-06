# Future Goals and Improvements

## Infrastructure and Quality Assurance

-   **Docker Container**: Containerize the application for easier deployment and development environment setup
-   **Unit Tests**: Implement comprehensive unit test coverage for both server and client components
-   **E2E Playwright Tests**: Create end-to-end testing suite using Playwright for UI interaction testing
-   **Compatibility Tests via Pipeline**: Set up CI/CD pipeline with automated compatibility testing across different environments

## User Experience Enhancements

-   **Type Auto-Complete**: Implement intelligent auto-completion for model types and properties
-   **Keyboard Navigation**: Enable moving elements using arrow keys for accessibility and power user workflows
-   **Property Panel**: Create a dedicated panel for editing element properties and attributes
-   **Shortcut Keys**: Implement keyboard shortcuts for common operations (copy, paste, delete, select all, etc.)
-   **Smart Context Menu**: Implement intelligent right-click context menus with:
    -   Standard operations (cut, copy, paste, delete)
    -   Element-specific actions (e.g., convert relation constraint types: cyclic to irreflexive)
    -   Context-aware options based on selected element type and current diagram state

## Advanced Diagram Features

-   **Improved Edge Handling**:
    -   Implement polyline edges with anchor points on element borders
    -   Add Manhattan-style routing without buggy behavior inside compartments
    -   Address issues discussed in [GLSP Discussion #1555](https://github.com/eclipse-glsp/glsp/discussions/1555)
-   **Dynamic Label Placement**: Automatic and intelligent positioning of edge labels to avoid overlaps
-   **Model Validation**: Real-time validation of CROM model constraints and business rules

## Advanced Features

-   **Export/Import Capabilities**: Support for various diagram export formats (SVG, PNG, PDF)
-   **Advanced Layout Algorithms**: Additional automatic layout options (ELK)
