/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Role Ref</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef#getRef <em>Ref</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getAbstractRoleRef()
 * @model
 * @generated
 */
public interface AbstractRoleRef extends RoleGroupElement {
   /**
    * Returns the value of the '<em><b>Ref</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Ref</em>' reference.
    * @see #setRef(AbstractRole)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getAbstractRoleRef_Ref()
    * @model required="true"
    * @generated
    */
   AbstractRole getRef();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef#getRef <em>Ref</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Ref</em>' reference.
    * @see #getRef()
    * @generated
    */
   void setRef(AbstractRole value);

} // AbstractRoleRef
