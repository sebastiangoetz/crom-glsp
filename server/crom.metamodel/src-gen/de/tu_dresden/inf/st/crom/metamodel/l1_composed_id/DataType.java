/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Data Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#isSerializable <em>Serializable</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#getTr_extends <em>Tr extends</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getDataType()
 * @model
 * @generated
 */
public interface DataType extends RigidType {
   /**
    * Returns the value of the '<em><b>Serializable</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Serializable</em>' attribute.
    * @see #setSerializable(boolean)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getDataType_Serializable()
    * @model required="true"
    * @generated
    */
   boolean isSerializable();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#isSerializable <em>Serializable</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Serializable</em>' attribute.
    * @see #isSerializable()
    * @generated
    */
   void setSerializable(boolean value);

   /**
    * Returns the value of the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Tr extends</em>' reference.
    * @see #setTr_extends(DataType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getDataType_Tr_extends()
    * @model
    * @generated
    */
   DataType getTr_extends();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#getTr_extends <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Tr extends</em>' reference.
    * @see #getTr_extends()
    * @generated
    */
   void setTr_extends(DataType value);

} // DataType
