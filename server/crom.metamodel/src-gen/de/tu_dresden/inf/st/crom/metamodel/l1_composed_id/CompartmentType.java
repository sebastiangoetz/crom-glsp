/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Compartment Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getParts <em>Parts</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getConstraints <em>Constraints</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getTr_extends <em>Tr extends</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getContains <em>Contains</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getFulfillments <em>Fulfillments</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType()
 * @model
 * @generated
 */
public interface CompartmentType extends RigidType {
   /**
    * Returns the value of the '<em><b>Parts</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part}.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole <em>Whole</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Parts</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Parts()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole
    * @model opposite="whole" containment="true" ordered="false"
    * @generated
    */
   EList<Part> getParts();

   /**
    * Returns the value of the '<em><b>Relationships</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Relationships</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Relationships()
    * @model containment="true"
    * @generated
    */
   EList<Relationship> getRelationships();

   /**
    * Returns the value of the '<em><b>Constraints</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Constraint}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Constraints</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Constraints()
    * @model containment="true"
    * @generated
    */
   EList<Constraint> getConstraints();

   /**
    * Returns the value of the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Tr extends</em>' reference.
    * @see #setTr_extends(CompartmentType)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Tr_extends()
    * @model
    * @generated
    */
   CompartmentType getTr_extends();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getTr_extends <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Tr extends</em>' reference.
    * @see #getTr_extends()
    * @generated
    */
   void setTr_extends(CompartmentType value);

   /**
    * Returns the value of the '<em><b>Contains</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Contains</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Contains()
    * @model containment="true"
    * @generated
    */
   EList<CompartmentType> getContains();

   /**
    * Returns the value of the '<em><b>Fulfillments</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Fulfillments</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getCompartmentType_Fulfillments()
    * @model containment="true"
    * @generated
    */
   EList<Fulfillment> getFulfillments();

} // CompartmentType
