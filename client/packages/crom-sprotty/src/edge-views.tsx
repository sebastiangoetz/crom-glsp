/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

/**
 * This file defines custom Sprotty/GLSP edge views for the CROM diagram editor.
 * It provides React-like SVG renderers for different edge types, including
 * single arrow, double arrow, and constraint edges, with custom rendering logic
 * for arrowheads and edge layouts.
 */

import { GEdge, GEdgeView, Point, RenderingContext, angleOfPoint, toDegrees } from '@eclipse-glsp/client';
import { injectable } from 'inversify';
import { VNode } from 'snabbdom';
import { svg } from 'sprotty';

// Workaround for typing issues: Creating elements returns a `JSX.Element` instead of a `VNode`, which causes compilation errors.
// Therefore, type the VNode elements as `any` to avoid these problems.
// See also: https://github.com/eclipse/sprotty/issues/178
// The solutions described there did not work in this case.
// eslint-disable-next-line @typescript-eslint/no-unused-vars
const JSX = { createElement: svg };

@injectable()
export abstract class TrimmedGEdgeView extends GEdgeView {
    protected abstract readonly shortenDistance: number; // distance to trim at both ends
    protected abstract readonly trimFirstSegment: boolean; // whether to trim the first segment

    protected override renderLine(_edge: GEdge, segments: Point[], _context: RenderingContext): VNode {
        if (this.shortenDistance <= 0 || segments.length < 2) {
            // If no shortening is needed or not enough segments, return the original path
            return <path d={this.createPathForSegments(segments)} />;
        }
        // Trim the endpoints of the segments to shorten the edge
        const trimmedSegments = this.trimSegmentEndpoints(segments, this.shortenDistance);
        return <path d={this.createPathForSegments(trimmedSegments)} />;
    }

    protected trimSegmentEndpoints(segments: Point[], offset: number): Point[] {
        if (segments.length < 2) {
            return segments;
        }

        const trimmed: Point[] = [...segments];

        // shorten the first segment
        if (this.trimFirstSegment) {
            const startDir = Point.normalize(Point.subtract(segments[1], segments[0]));
            trimmed[0] = Point.add(segments[0], { x: startDir.x * offset, y: startDir.y * offset });
        }

        // shorten the last segment
        const endDir = Point.normalize(Point.subtract(segments[segments.length - 2], segments[segments.length - 1]));
        trimmed[trimmed.length - 1] = Point.add(segments[segments.length - 1], { x: endDir.x * offset, y: endDir.y * offset });

        return trimmed;
    }
}

@injectable()
export class SingleArrowEdgeView extends TrimmedGEdgeView {
    protected override shortenDistance = 2;
    protected override trimFirstSegment = false;

    protected override renderAdditionals(edge: GEdge, segments: Point[], context: RenderingContext): VNode[] {
        const additionals = super.renderAdditionals(edge, segments, context);
        const p1 = segments[segments.length - 2];
        const p2 = segments[segments.length - 1];

        const arrowPath = 'M 9,-5 L 0,0 L 9,5 Z'; // triangle path
        const offset = 1; // offset to move the arrow away from the target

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

@injectable()
export class DoubleArrowEdgeView extends TrimmedGEdgeView {
    protected override shortenDistance = 2;
    protected override trimFirstSegment = true;

    protected override renderAdditionals(edge: GEdge, segments: Point[], context: RenderingContext): VNode[] {
        const additionals = super.renderAdditionals(edge, segments, context);
        const source1 = segments[0];
        const source2 = segments[1];
        const target1 = segments[segments.length - 2];
        const target2 = segments[segments.length - 1];

        const arrowPath = 'M 9,-5 L 0,0 L 9,5 Z'; // triangle path
        const offset = 1; // offset to move the arrow away from the target

        const sourceArrow = (
            <path
                class-sprotty-edge={true}
                class-triangle={true}
                d={arrowPath}
                transform={`rotate(${toDegrees(angleOfPoint(Point.subtract(source2, source1)))} ${source1.x} ${source1.y}) 
                              translate(${source1.x} ${source1.y})
                              translate(${offset}, 0)`}
            />
        );
        const targetArrow = (
            <path
                class-sprotty-edge={true}
                class-triangle={true}
                d={arrowPath}
                transform={`rotate(${toDegrees(angleOfPoint(Point.subtract(target1, target2)))} ${target2.x} ${target2.y}) 
                              translate(${target2.x} ${target2.y})
                              translate(${offset}, 0)`}
            />
        );
        additionals.push(sourceArrow);
        additionals.push(targetArrow);
        return additionals;
    }
}

@injectable()
export class RoleProhibitionEdgeView extends TrimmedGEdgeView {
    protected readonly shortenDistance = 8;
    protected override trimFirstSegment = true;

    protected override renderAdditionals(edge: GEdge, segments: Point[], context: RenderingContext): VNode[] {
        const additionals = super.renderAdditionals(edge, segments, context);
        const source1 = segments[0];
        const source2 = segments[1];
        const target1 = segments[segments.length - 2];
        const target2 = segments[segments.length - 1];

        const arrowPath = 'M 6,-6 L 0,0 L 6,6'; // open triangle path (only two sides, no base)
        const offset = 8; // offset to move the arrow away from the line

        const sourceArrow = (
            <path
                class-sprotty-edge={true}
                class-triangle={true}
                d={arrowPath}
                transform={`rotate(${toDegrees(angleOfPoint(Point.subtract(source2, source1)))} ${source1.x} ${source1.y}) 
                              translate(${source1.x} ${source1.y})
                              translate(${offset}, 0)
                              scale(-1, -1)`} // flip the arrow horizontally
            />
        );
        const targetArrow = (
            <path
                class-sprotty-edge={true}
                class-triangle={true}
                d={arrowPath}
                transform={`rotate(${toDegrees(angleOfPoint(Point.subtract(target1, target2)))} ${target2.x} ${target2.y}) 
                              translate(${target2.x} ${target2.y})
                              translate(${offset}, 0)
                              scale(-1, -1)`} // flip the arrow horizontally
            />
        );

        additionals.push(sourceArrow);
        additionals.push(targetArrow);
        return additionals;
    }
}
