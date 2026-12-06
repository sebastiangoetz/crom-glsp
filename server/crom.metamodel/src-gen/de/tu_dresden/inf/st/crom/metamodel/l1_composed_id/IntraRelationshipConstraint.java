/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Intra Relationship Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint#getRelation <em>Relation</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getIntraRelationshipConstraint()
 * @model
 * @generated
 */
public interface IntraRelationshipConstraint extends RelationshipConstraint {
   /**
    * Returns the value of the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Relation</em>' reference.
    * @see #setRelation(Relationship)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getIntraRelationshipConstraint_Relation()
    * @model
    * @generated
    */
   Relationship getRelation();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint#getRelation <em>Relation</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Relation</em>' reference.
    * @see #getRelation()
    * @generated
    */
   void setRelation(Relationship value);

} // IntraRelationshipConstraint
