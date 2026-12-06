/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Part</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole <em>Whole</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getLower <em>Lower</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getUpper <em>Upper</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getRole <em>Role</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPart()
 * @model
 * @generated
 */
public interface Part extends Identifiable {
   /**
    * Returns the value of the '<em><b>Whole</b></em>' container reference.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getParts <em>Parts</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Whole</em>' container reference.
    * @see #setWhole(CompartmentType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPart_Whole()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getParts
    * @model opposite="parts" required="true" transient="false"
    * @generated
    */
   CompartmentType getWhole();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole <em>Whole</em>}' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Whole</em>' container reference.
    * @see #getWhole()
    * @generated
    */
   void setWhole(CompartmentType value);

   /**
    * Returns the value of the '<em><b>Lower</b></em>' attribute.
    * The default value is <code>"0"</code>.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Lower</em>' attribute.
    * @see #setLower(int)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPart_Lower()
    * @model default="0" required="true"
    * @generated
    */
   int getLower();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getLower <em>Lower</em>}' attribute.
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
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPart_Upper()
    * @model default="-1" required="true"
    * @generated
    */
   int getUpper();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getUpper <em>Upper</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Upper</em>' attribute.
    * @see #getUpper()
    * @generated
    */
   void setUpper(int value);

   /**
    * Returns the value of the '<em><b>Role</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Role</em>' containment reference.
    * @see #setRole(AbstractRole)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getPart_Role()
    * @model containment="true" required="true"
    * @generated
    */
   AbstractRole getRole();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getRole <em>Role</em>}' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Role</em>' containment reference.
    * @see #getRole()
    * @generated
    */
   void setRole(AbstractRole value);

} // Part
