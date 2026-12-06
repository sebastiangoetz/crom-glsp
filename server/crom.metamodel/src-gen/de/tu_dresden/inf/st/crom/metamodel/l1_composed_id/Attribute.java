/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Attribute</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner <em>Owner</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getAttribute()
 * @model
 * @generated
 */
public interface Attribute extends TypedElement {
   /**
    * Returns the value of the '<em><b>Owner</b></em>' container reference.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getAttributes <em>Attributes</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Owner</em>' container reference.
    * @see #setOwner(Type)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getAttribute_Owner()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getAttributes
    * @model opposite="attributes" required="true" transient="false"
    * @generated
    */
   Type getOwner();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner <em>Owner</em>}' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Owner</em>' container reference.
    * @see #getOwner()
    * @generated
    */
   void setOwner(Type value);

} // Attribute
