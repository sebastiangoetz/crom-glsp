/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Relationship</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getFirst <em>First</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getSecond <em>Second</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getDirection <em>Direction</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getTr_constraints <em>Tr constraints</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationship()
 * @model
 * @generated
 */
public interface Relationship extends Relation, NamedElement {
   /**
    * Returns the value of the '<em><b>First</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>First</em>' containment reference.
    * @see #setFirst(Place)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationship_First()
    * @model containment="true" required="true"
    * @generated
    */
   Place getFirst();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getFirst <em>First</em>}' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>First</em>' containment reference.
    * @see #getFirst()
    * @generated
    */
   void setFirst(Place value);

   /**
    * Returns the value of the '<em><b>Second</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Second</em>' containment reference.
    * @see #setSecond(Place)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationship_Second()
    * @model containment="true" required="true"
    * @generated
    */
   Place getSecond();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getSecond <em>Second</em>}' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Second</em>' containment reference.
    * @see #getSecond()
    * @generated
    */
   void setSecond(Place value);

   /**
    * Returns the value of the '<em><b>Direction</b></em>' attribute.
    * The literals are from the enumeration {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Direction</em>' attribute.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction
    * @see #setDirection(Direction)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationship_Direction()
    * @model required="true"
    * @generated
    */
   Direction getDirection();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getDirection <em>Direction</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Direction</em>' attribute.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction
    * @see #getDirection()
    * @generated
    */
   void setDirection(Direction value);

   /**
    * Returns the value of the '<em><b>Tr constraints</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Tr constraints</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getRelationship_Tr_constraints()
    * @model containment="true" ordered="false"
    * @generated
    */
   EList<IntraRelationshipConstraint> getTr_constraints();

} // Relationship
