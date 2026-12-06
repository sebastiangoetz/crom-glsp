/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getElements <em>Elements</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getRelations <em>Relations</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getModel()
 * @model
 * @generated
 */
public interface Model extends Identifiable {
   /**
    * Returns the value of the '<em><b>Elements</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Elements</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getModel_Elements()
    * @model containment="true" ordered="false"
    * @generated
    */
   EList<ModelElement> getElements();

   /**
    * Returns the value of the '<em><b>Relations</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Relations</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getModel_Relations()
    * @model containment="true" ordered="false"
    * @generated
    */
   EList<Relation> getRelations();

} // Model
