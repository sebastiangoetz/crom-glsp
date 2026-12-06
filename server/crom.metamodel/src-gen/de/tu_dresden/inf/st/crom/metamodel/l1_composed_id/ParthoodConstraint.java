/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Parthood Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint#getKind <em>Kind</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getParthoodConstraint()
 * @model
 * @generated
 */
public interface ParthoodConstraint extends IntraRelationshipConstraint {
   /**
    * Returns the value of the '<em><b>Kind</b></em>' attribute.
    * The literals are from the enumeration {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Kind</em>' attribute.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood
    * @see #setKind(Parthood)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getParthoodConstraint_Kind()
    * @model required="true"
    * @generated
    */
   Parthood getKind();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint#getKind <em>Kind</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Kind</em>' attribute.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood
    * @see #getKind()
    * @generated
    */
   void setKind(Parthood value);

} // ParthoodConstraint
