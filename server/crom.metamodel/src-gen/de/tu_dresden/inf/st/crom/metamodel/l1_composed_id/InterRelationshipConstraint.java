/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Inter Relationship Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getFirst <em>First</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getSecond <em>Second</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getInterRelationshipConstraint()
 * @model
 * @generated
 */
public interface InterRelationshipConstraint extends RelationshipConstraint {
   /**
    * Returns the value of the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>First</em>' reference.
    * @see #setFirst(Relationship)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getInterRelationshipConstraint_First()
    * @model required="true"
    * @generated
    */
   Relationship getFirst();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getFirst <em>First</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>First</em>' reference.
    * @see #getFirst()
    * @generated
    */
   void setFirst(Relationship value);

   /**
    * Returns the value of the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Second</em>' reference.
    * @see #setSecond(Relationship)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getInterRelationshipConstraint_Second()
    * @model required="true"
    * @generated
    */
   Relationship getSecond();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getSecond <em>Second</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Second</em>' reference.
    * @see #getSecond()
    * @generated
    */
   void setSecond(Relationship value);

} // InterRelationshipConstraint
