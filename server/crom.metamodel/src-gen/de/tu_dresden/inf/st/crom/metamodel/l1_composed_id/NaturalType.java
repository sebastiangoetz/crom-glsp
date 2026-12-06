/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Natural Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType#getTr_extends <em>Tr extends</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getNaturalType()
 * @model
 * @generated
 */
public interface NaturalType extends RigidType {
   /**
    * Returns the value of the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Tr extends</em>' reference.
    * @see #setTr_extends(NaturalType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getNaturalType_Tr_extends()
    * @model
    * @generated
    */
   NaturalType getTr_extends();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType#getTr_extends <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Tr extends</em>' reference.
    * @see #getTr_extends()
    * @generated
    */
   void setTr_extends(NaturalType value);

} // NaturalType
