/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Relation Target</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getIncoming <em>Incoming</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getOutgoing <em>Outgoing</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationTarget()
 * @model abstract="true"
 * @generated
 */
public interface RelationTarget extends NamedElement {
   /**
    * Returns the value of the '<em><b>Incoming</b></em>' reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Incoming</em>' reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationTarget_Incoming()
    * @model ordered="false"
    * @generated
    */
   EList<Relation> getIncoming();

   /**
    * Returns the value of the '<em><b>Outgoing</b></em>' reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Outgoing</em>' reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationTarget_Outgoing()
    * @model ordered="false"
    * @generated
    */
   EList<Relation> getOutgoing();

} // RelationTarget
