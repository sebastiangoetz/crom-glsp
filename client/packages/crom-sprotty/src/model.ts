/****************************************************************************
 *
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 *
 ****************************************************************************/
import {
    DefaultTypes,
    Deletable,
    deletableFeature,
    EditableLabel,
    editLabelFeature,
    GCompartment,
    GLabel,
    GModelElement,
    Hoverable,
    hoverFeedbackFeature,
    layoutableChildFeature,
    layoutContainerFeature,
    Nameable,
    nameFeature,
    RectangularNode,
    Selectable,
    selectFeature,
    WithEditableLabel,
    withEditLabelFeature
} from '@eclipse-glsp/client';
import { CromModelTypes } from 'crom-common';

/**
 * This file defines model classes for diagram nodes used in the client application.
 * It provides TypeScript classes representing rectangular nodes with compartments
 * (such as header, attributes, operations, and roles) for use with Sprotty and GLSP.
 * The classes include convenience getters for accessing compartment elements and
 * calculating their dimensions, supporting advanced diagram editing features.
 */

export class LabeledNode extends RectangularNode implements WithEditableLabel, Nameable, Deletable, Selectable {
    /**
     * Returns the editable label element from the header compartment, if present.
     */
    get editableLabel(): (EditableLabel & GModelElement) | undefined {
        const headerComp = this.children.find(element => element.type === DefaultTypes.COMPARTMENT_HEADER);
        if (headerComp) {
            const label = headerComp.children.find(element => element.type === DefaultTypes.LABEL);
            if (label && label instanceof GLabel) {
                return label;
            }
        }
        return undefined;
    }

    /**
     * Returns the name of the node, taken from the editable label if available,
     * otherwise falls back to the node's id.
     */
    get name(): string {
        if (this.editableLabel) {
            return this.editableLabel.text;
        }
        return this.id;
    }

    /**
     * Returns the header compartment element.
     */
    get headerContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT_HEADER && element.id.endsWith('_header'))
        );
    }

    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === nameFeature || feature === withEditLabelFeature || feature === selectFeature;
    }
}

export class EditableGLabel extends GLabel implements EditableLabel {
    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === editLabelFeature;
    }
}

export class FeatureCompartment extends GCompartment implements Selectable, Deletable, Hoverable {
    selected = false;
    hoverFeedback = false;

    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === selectFeature || feature === deletableFeature || feature === hoverFeedbackFeature;
    }
}

/**
 * Represents a rectangular node type in the diagram model, with support for
 * compartments such as header, attributes, and operations. Provides
 * convenience getters for accessing and calculating properties related to
 * these compartments, such as their height, width, and contained elements.
 *
 * This class is designed for use with Sprotty and GLSP-based diagram editors.
 */
export class CromTypeNode extends LabeledNode {
    /**
     * Returns the attributes compartment element.
     */
    get attributesContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_attributes'))
        );
    }

    /**
     * Returns the operations compartment element.
     */
    get operationsContainer(): GCompartment {
        return <GCompartment>(
            this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_operations'))
        );
    }
}

/**
 * Extends CromTypeNode to add support for a role compartment.
 * Provides a getter for the roles compartment and overrides the height
 * calculation to include the role compartment.
 */
export class CromCompartmentTypeNode extends CromTypeNode {
    /**
     * Returns the roles compartment element.
     */
    get rolesContainer(): GCompartment {
        return <GCompartment>this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_roles'));
    }
}

export class CromRoleTypeNode extends CromTypeNode {
    /**
     * Returns the amount of the part object for a role type.
     */
    get partAmountLabel(): GLabel {
        return <GLabel>(
            this.children.find(element => element.type === CromModelTypes.PART_AMOUNT && element.id.endsWith('_part_amount_label'))
        );
    }

    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === layoutableChildFeature;
    }
}

export class CromRoleGroupNode extends LabeledNode {
    get rolesContainer(): GCompartment {
        return <GCompartment>this.children.find(element => element.type === DefaultTypes.COMPARTMENT && element.id.endsWith('_comp_roles'));
    }

    /**
     * Returns the amount of the part object for a role type.
     */
    get partAmountLabel(): GLabel {
        return <GLabel>(
            this.children.find(element => element.type === CromModelTypes.PART_AMOUNT && element.id.endsWith('_part_amount_label'))
        );
    }

    override hasFeature(feature: symbol): boolean {
        return super.hasFeature(feature) || feature === layoutContainerFeature || feature === layoutableChildFeature;
    }
}

export function isCromNode(element: GModelElement):
    element is CromTypeNode | CromCompartmentTypeNode | CromRoleTypeNode | CromRoleGroupNode {
    return (
        element instanceof CromTypeNode || element instanceof CromCompartmentTypeNode ||
        element instanceof CromRoleTypeNode || element instanceof CromRoleGroupNode
    );
}
