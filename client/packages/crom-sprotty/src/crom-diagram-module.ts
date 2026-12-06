/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/

/**
 * This file configures the dependency injection (DI) container for the Sprotty/GLSP-based diagram editor.
 * It registers model elements, their views, and features for the CROM diagram types.
 * The configuration is encapsulated in a ContainerModule and can be initialized via the exported function.
 */

import {
    bindAsService,
    BringToFrontCommand,
    configureActionHandler,
    configureDefaultModelElements,
    configureModelElement,
    ConsoleLogger,
    ContainerConfiguration, defaultModule,
    DefaultTypes,
    GCompartment,
    GCompartmentView,
    GEdge,
    GEdgeView,
    GLabelView,
    GModelElement,
    GShapedPreRenderedElement, helperLineModule, HelperLineType,
    initializeDiagramContainer,
    layoutableChildFeature,
    LogLevel,
    overrideModelElement,
    PreRenderedView,
    StructureCompartmentView,
    TYPES
} from '@eclipse-glsp/client';
import { Container, ContainerModule } from 'inversify';

import {
    CromModelTypes,
    TransformationAction,
    TransformationResponseAction
} from 'crom-common';

import 'balloon-css/balloon.min.css';
import '../css/diagram.css';

import { DoubleArrowEdgeView, RoleProhibitionEdgeView, SingleArrowEdgeView } from './edge-views';
import { CromBringToFrontCommand } from './features/crom-bring-to-front-command';
import { BackgroundColorActionHandler, ChooseBackgroundColorAction } from './features/background-color';
import { CromFreeformSnapper } from './features/crom-freeform-snapper';
import { FeatureCompartmentSelectionFeedback } from './features/feedback';
import {
    CromCompartmentTypeNode,
    CromRoleGroupNode,
    CromRoleTypeNode,
    CromTypeNode,
    EditableGLabel,
    FeatureCompartment,
    isCromNode
} from './model';
import { CompartmentTypeNodeView, CromTypeNodeView, RoleGroupNodeView, RoleTypeNodeView } from './node-views';
import { CromContextMenuItemProvider } from './features/crom-context-menu-item-provider';
import { TransformationActionHandler, TransformationResponseActionHandler } from './features/transformation-action-handler';

/**
 * Container module that binds and configures all model elements, views, and features
 * required for the CROM diagram editor.
 */
const cromDiagramModule = new ContainerModule((bind, unbind, isBound, rebind) => {
    const context = {bind, unbind, isBound, rebind};
    rebind(TYPES.ILogger).to(ConsoleLogger).inSingletonScope();
    rebind(TYPES.LogLevel).toConstantValue(LogLevel.warn);

    bind(TYPES.IVNodePostprocessor).to(FeatureCompartmentSelectionFeedback);
    bind(TYPES.ISnapper).to(CromFreeformSnapper);
    bind(TYPES.IHelperLineOptions).toConstantValue({
        elementLines: [
            HelperLineType.Left, HelperLineType.Center, HelperLineType.Right,
            HelperLineType.Top, HelperLineType.Middle, HelperLineType.Bottom
        ],
        viewportLines: [], // do not show alignment lines for viewport
        alignmentElementFilter: (element: GModelElement) => isCromNode(element),
        minimumMoveDelta: { x: 10, y: 10 },
        alignmentEpsilon: 0.5
    });

    rebind(BringToFrontCommand).to(CromBringToFrontCommand);

    bindAsService(context, TYPES.IContextMenuItemProvider, CromContextMenuItemProvider);
    configureActionHandler(context, ChooseBackgroundColorAction.KIND, BackgroundColorActionHandler);
    configureActionHandler(context, TransformationAction.KIND, TransformationActionHandler);
    configureActionHandler(context, TransformationResponseAction.KIND, TransformationResponseActionHandler);

    configureDefaultModelElements(context);
    overrideModelElement(context, DefaultTypes.SHAPE_PRE_RENDERED, GShapedPreRenderedElement, PreRenderedView, {
        enable: [layoutableChildFeature]
    });
    configureModelElement(context, CromModelTypes.STRUCTURED_COMPARTMENT, GCompartment, StructureCompartmentView);

    // Register custom CROM model elements and their views
    configureModelElement(context, CromModelTypes.NATURAL_TYPE, CromTypeNode, CromTypeNodeView);
    configureModelElement(context, CromModelTypes.DATA_TYPE, CromTypeNode, CromTypeNodeView);
    configureModelElement(context, CromModelTypes.COMPARTMENT_TYPE, CromCompartmentTypeNode, CompartmentTypeNodeView);
    configureModelElement(context, CromModelTypes.ROLE_TYPE, CromRoleTypeNode, RoleTypeNodeView);
    configureModelElement(context, CromModelTypes.ROLE_GROUP, CromRoleGroupNode, RoleGroupNodeView);

    configureModelElement(context, CromModelTypes.ATTRIBUTE, FeatureCompartment, GCompartmentView);
    configureModelElement(context, CromModelTypes.OPERATION, FeatureCompartment, GCompartmentView);
    configureModelElement(context, CromModelTypes.PARAMETER, FeatureCompartment, GCompartmentView);

    configureModelElement(context, CromModelTypes.HEADER_NAME, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.TYPED_ELEMENT_NAME, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.TYPED_ELEMENT_TYPE, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.ROLE_GROUP_MULTIPLICITY, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.EDGE_NAME, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.EDGE_MULTIPLICITY, EditableGLabel, GLabelView);
    configureModelElement(context, CromModelTypes.PART_AMOUNT, EditableGLabel, GLabelView, { disable: [layoutableChildFeature] });

    configureModelElement(context, CromModelTypes.INHERITANCE, GEdge, SingleArrowEdgeView);
    configureModelElement(context, CromModelTypes.FULFILLMENT, GEdge, SingleArrowEdgeView);
    configureModelElement(context, CromModelTypes.ASSOCIATION, GEdge, GEdgeView);
    configureModelElement(context, CromModelTypes.NATURAL_ASSOCIATION, GEdge, GEdgeView);
    configureModelElement(context, CromModelTypes.ROLE_IMPLICATION, GEdge, SingleArrowEdgeView);
    configureModelElement(context, CromModelTypes.ROLE_EQUIVALENCE, GEdge, DoubleArrowEdgeView);
    configureModelElement(context, CromModelTypes.ROLE_PROHIBITION, GEdge, RoleProhibitionEdgeView);
    configureModelElement(context, CromModelTypes.IRREFLEXIVE_RELATION_CONSTRAINT, GEdge, GEdgeView);
    configureModelElement(context, CromModelTypes.CYCLIC_RELATION_CONSTRAINT, GEdge, GEdgeView);
    configureModelElement(context, CromModelTypes.TOTAL_RELATION_CONSTRAINT, GEdge, GEdgeView);
});

/**
 * Initializes the diagram DI container with the CROM diagram module and all required Sprotty/GLSP modules.
 *
 * @param container The InversifyJS container to configure.
 * @param containerConfiguration Additional container configuration modules.
 * @returns The initialized container.
 */
export function initializeCromDiagramContainer(container: Container, ...containerConfiguration: ContainerConfiguration): Container {
    return initializeDiagramContainer(container, defaultModule, helperLineModule, cromDiagramModule, ...containerConfiguration);
}
