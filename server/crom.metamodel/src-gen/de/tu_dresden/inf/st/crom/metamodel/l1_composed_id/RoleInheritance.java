/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role Inheritance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSuper <em>Super</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSub <em>Sub</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRoleInheritance()
 * @model
 * @generated
 */
public interface RoleInheritance extends Inheritance {
   /**
    * Returns the value of the '<em><b>Super</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Super</em>' reference.
    * @see #setSuper(RoleType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRoleInheritance_Super()
    * @model required="true"
    * @generated
    */
   RoleType getSuper();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSuper <em>Super</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Super</em>' reference.
    * @see #getSuper()
    * @generated
    */
   void setSuper(RoleType value);

   /**
    * Returns the value of the '<em><b>Sub</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Sub</em>' reference.
    * @see #setSub(RoleType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRoleInheritance_Sub()
    * @model required="true"
    * @generated
    */
   RoleType getSub();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSub <em>Sub</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Sub</em>' reference.
    * @see #getSub()
    * @generated
    */
   void setSub(RoleType value);

} // RoleInheritance
