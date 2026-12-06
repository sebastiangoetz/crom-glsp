/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

/**
 * This file defines custom Sprotty/GLSP node views for the CROM diagram editor.
 * It provides React-like SVG renderers for different node types, including
 * type nodes, role nodes, and compartment nodes, with custom rendering logic
 * for separators and compartment layouts.
 */

import { GLabel, GLabelView, RectangularNodeView, RenderingContext } from '@eclipse-glsp/client';
import { injectable } from 'inversify';
import { VNode } from 'snabbdom';
import { svg } from 'sprotty';
import { CromCompartmentTypeNode, CromRoleGroupNode, CromRoleTypeNode, CromTypeNode } from './model';

function getBackgroundColor(node: CromTypeNode | CromCompartmentTypeNode): string | undefined {
    const colorClass = node.cssClasses?.find(cssClass => /^crom-background-color-([0-9a-f]{6})$/i.test(cssClass));
    return colorClass ? `#${colorClass.slice('crom-background-color-'.length)}` : undefined;
}

// Workaround for typing issues: Creating elements returns a `JSX.Element` instead of a `VNode`, which causes compilation errors.
// Therefore, type the VNode elements as `any` to avoid these problems.
// See also: https://github.com/eclipse/sprotty/issues/178
// The solutions described there did not work in this case.
// eslint-disable-next-line @typescript-eslint/no-unused-vars
const JSX = { createElement: svg };

/**
 * View for rendering a CROM type node.
 * Renders a rectangular node with separator lines and compartments for header, attributes, and operations.
 */
@injectable()
export class CromTypeNodeView extends RectangularNodeView {
    /**
     * Returns the corner radius for the node's rectangle.
     * For rigid types, this is 0 (no rounded corners).
     * @protected
     */
    protected getCornerRadius(): number {
        return 0; // No rounded corners for rigid types
    }

    /**
     * Renders the first separator line below the header compartment.
     * @param node The CromTypeNode model element to render.
     * @protected
     */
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

    /**
     * Renders the second separator line below the attributes' compartment.
     * @param node The CromTypeNode model element to render.
     * @protected
     */
    protected renderSecondSeparatorLine(node: CromTypeNode): VNode {
        return (
            <line
                x1={this.getCornerRadius() > 0 && Math.max(0, node.operationsContainer.bounds.height) <= 4 ? 2 : 0}
                y1={Math.max(0, node.headerContainer.bounds.height + node.attributesContainer.bounds.height + 1)}
                x2={
                    this.getCornerRadius() > 0 && node.operationsContainer.bounds.height <= 4
                        ? Math.max(0, node.bounds.width) - 2
                        : Math.max(0, node.bounds.width)
                }
                y2={Math.max(0, node.headerContainer.bounds.height + node.attributesContainer.bounds.height + 1)}
                class-separator-line={true}
            />
        );
    }

    /**
     * Renders the SVG representation of the node, including the main rectangle,
     * separator lines, and its compartments.
     * @param node The CromTypeNode model element to render.
     * @param context The rendering context.
     * @returns The SVG VNode or undefined if not visible.
     */
    override render(node: CromTypeNode, context: RenderingContext): VNode | undefined {
        if (!this.isVisible(node, context)) {
            return undefined;
        }

        const cornerRadius = this.getCornerRadius();
        const backgroundColor = getBackgroundColor(node);

        return (
            <g>
                <rect
                    x={0}
                    y={0}
                    rx={cornerRadius}
                    ry={cornerRadius}
                    width={Math.max(0, node.bounds.width)}
                    height={Math.max(0, node.bounds.height)}
                    class-sprotty-node={true}
                    class-selected={node.selected}
                    class-mouseover={node.hoverFeedback}
                    style={backgroundColor ? { fill: backgroundColor } : undefined}
                />

                {this.renderFirstSeparatorLine(node)}
                {this.renderSecondSeparatorLine(node)}

                {context.renderChildren(node)}
            </g>
        );
    }
}

/**
 * View for rendering a CROM compartment type node.
 * Renders a rectangular node with three separator lines and compartments for header, attributes, operations, and roles.
 */
@injectable()
export class CompartmentTypeNodeView extends RectangularNodeView {
    /**
     * Renders the SVG representation of the compartment type node, including
     * the main rectangle, separator lines, and all compartments.
     * @param node The CromCompartmentTypeNode model element to render.
     * @param context The rendering context.
     * @returns The SVG VNode or undefined if not visible.
     */
    override render(node: CromCompartmentTypeNode, context: RenderingContext): VNode | undefined {
        if (!this.isVisible(node, context)) {
            return undefined;
        }

        const backgroundColor = getBackgroundColor(node);
        return (
            <g>
                <rect
                    x={0}
                    y={0}
                    width={Math.max(0, node.bounds.width)}
                    height={Math.max(0, node.bounds.height)}
                    class-sprotty-node={true}
                    class-selected={node.selected}
                    class-mouseover={node.hoverFeedback}
                    style={backgroundColor ? { fill: backgroundColor } : undefined}
                />

                <line
                    x1={0}
                    y1={Math.max(0, node.headerContainer.bounds.height)}
                    x2={Math.max(0, node.bounds.width)}
                    y2={Math.max(0, node.headerContainer.bounds.height)}
                    class-separator-line={true}
                />

                <line
                    x1={0}
                    y1={Math.max(0, node.headerContainer.bounds.height + node.attributesContainer.bounds.height + 1)}
                    x2={Math.max(0, node.bounds.width)}
                    y2={Math.max(0, node.headerContainer.bounds.height + node.attributesContainer.bounds.height + 1)}
                    class-separator-line={true}
                />

                <line
                    x1={0}
                    y1={Math.max(
                        0,
                        node.headerContainer.bounds.height +
                            node.attributesContainer.bounds.height +
                            node.operationsContainer.bounds.height +
                            2
                    )}
                    x2={Math.max(0, node.bounds.width)}
                    y2={Math.max(
                        0,
                        node.headerContainer.bounds.height +
                            node.attributesContainer.bounds.height +
                            node.operationsContainer.bounds.height +
                            2
                    )}
                    class-separator-line={true}
                />

                {context.renderChildren(node)}
            </g>
        );
    }
}

/**
 * View for rendering a CROM role type node.
 * Inherits from CromTypeNodeView but uses rounded corners.
 */
@injectable()
export class RoleTypeNodeView extends CromTypeNodeView {
    /**
     * Returns the corner radius for the node's rectangle.
     * For role types, this is 8 (rounded corners).
     */
    override getCornerRadius(): number {
        return 8; // Rounded corners for role types
    }

    private renderPartAmountLabel(node: CromRoleTypeNode, context: RenderingContext): VNode | undefined {
        if (!node.partAmountLabel || !this.isVisible(node.partAmountLabel, context)) {
            return undefined;
        }

        return <g transform={`translate(${node.bounds.width / 2 - 6.671875}, -9)`}>{context.renderElement(node.partAmountLabel)}</g>;
    }

    override render(node: CromRoleTypeNode, context: RenderingContext): VNode | undefined {
        const vnode = super.render(node, context);

        if (vnode) {
            const partAmountLabel = this.renderPartAmountLabel(node, context);
            if (partAmountLabel && vnode.sel === 'g' && Array.isArray(vnode.children) && vnode.children.length > 0) {
                vnode.children[vnode.children.length - 1] = partAmountLabel;
            }
        }

        return vnode;
    }
}

@injectable()
export class RoleGroupNodeView extends RectangularNodeView {
    private renderPartAmountLabel(node: CromRoleGroupNode, context: RenderingContext): VNode | undefined {
        if (!node.partAmountLabel || !this.isVisible(node.partAmountLabel, context)) {
            return undefined;
        }

        return <g transform={`translate(${node.bounds.width / 2 - 6.671875}, -9)`}>{context.renderElement(node.partAmountLabel)}</g>;
    }

    override render(node: CromRoleGroupNode, context: RenderingContext): VNode | undefined {
        if (!this.isVisible(node, context)) {
            return undefined;
        }

        const cornerRadius = 8; // rounded corners for role groups

        const vnode: VNode = (
            <g>
                <rect
                    x={0}
                    y={0}
                    rx={cornerRadius}
                    ry={cornerRadius}
                    width={node.bounds.width}
                    height={node.bounds.height}
                    class-sprotty-node={true}
                    class-selected={node.selected}
                    class-mouseover={node.hoverFeedback}
                />

                {context.renderChildren(node)}
            </g>
        );

        // if the node is not undefined, add the part amount label
        if (vnode) {
            const partAmountLabel = this.renderPartAmountLabel(node, context);
            if (partAmountLabel && vnode.sel === 'g' && Array.isArray(vnode.children) && vnode.children.length >= 4) {
                vnode.children[3] = partAmountLabel;
            }
        }

        return vnode;
    }
}

@injectable()
export class PartAmountLabelView extends GLabelView {
    override render(label: Readonly<GLabel>, context: RenderingContext): VNode | undefined {
        if (!this.isVisible(label, context)) {
            return undefined;
        }

        const parent = label.parent as CromRoleTypeNode | CromRoleGroupNode;
        return (
            <g transform={`translate(${parent.bounds.width / 2 - 6.671875}, -9)`}>
                <text class-sprotty-label={true}>{label.text}</text>
            </g>
        );
    }
}
