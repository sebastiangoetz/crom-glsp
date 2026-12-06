/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Place</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getLower <em>Lower</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getUpper <em>Upper</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getHolder <em>Holder</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPlace()
 * @model
 * @generated
 */
public interface Place extends Identifiable {
   /**
    * Returns the value of the '<em><b>Lower</b></em>' attribute.
    * The default value is <code>"0"</code>.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Lower</em>' attribute.
    * @see #setLower(int)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPlace_Lower()
    * @model default="0" required="true"
    * @generated
    */
   int getLower();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getLower <em>Lower</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Lower</em>' attribute.
    * @see #getLower()
    * @generated
    */
   void setLower(int value);

   /**
    * Returns the value of the '<em><b>Upper</b></em>' attribute.
    * The default value is <code>"-1"</code>.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Upper</em>' attribute.
    * @see #setUpper(int)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPlace_Upper()
    * @model default="-1" required="true"
    * @generated
    */
   int getUpper();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getUpper <em>Upper</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Upper</em>' attribute.
    * @see #getUpper()
    * @generated
    */
   void setUpper(int value);

   /**
    * Returns the value of the '<em><b>Holder</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Holder</em>' reference.
    * @see #setHolder(Type)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPlace_Holder()
    * @model required="true"
    * @generated
    */
   Type getHolder();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getHolder <em>Holder</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Holder</em>' reference.
    * @see #getHolder()
    * @generated
    */
   void setHolder(Type value);

} // Place
