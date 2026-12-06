/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType#getTr_extends <em>Tr extends</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRoleType()
 * @model
 * @generated
 */
public interface RoleType extends AntiRigidType, AbstractRole {
   /**
    * Returns the value of the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Tr extends</em>' reference.
    * @see #setTr_extends(RoleType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRoleType_Tr_extends()
    * @model
    * @generated
    */
   RoleType getTr_extends();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType#getTr_extends <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Tr extends</em>' reference.
    * @see #getTr_extends()
    * @generated
    */
   void setTr_extends(RoleType value);

} // RoleType
