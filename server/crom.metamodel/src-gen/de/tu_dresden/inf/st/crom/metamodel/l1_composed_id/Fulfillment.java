/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fulfillment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFilled <em>Filled</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFiller <em>Filler</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getFulfillment()
 * @model
 * @generated
 */
public interface Fulfillment extends Relation {
   /**
    * Returns the value of the '<em><b>Filled</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Filled</em>' reference.
    * @see #setFilled(AbstractRole)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getFulfillment_Filled()
    * @model required="true"
    * @generated
    */
   AbstractRole getFilled();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFilled <em>Filled</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Filled</em>' reference.
    * @see #getFilled()
    * @generated
    */
   void setFilled(AbstractRole value);

   /**
    * Returns the value of the '<em><b>Filler</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Filler</em>' reference.
    * @see #setFiller(Type)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getFulfillment_Filler()
    * @model required="true"
    * @generated
    */
   Type getFiller();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFiller <em>Filler</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Filler</em>' reference.
    * @see #getFiller()
    * @generated
    */
   void setFiller(Type value);

} // Fulfillment
