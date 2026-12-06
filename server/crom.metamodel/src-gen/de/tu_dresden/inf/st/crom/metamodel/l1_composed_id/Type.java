/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getAttributes <em>Attributes</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getOperations <em>Operations</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getType()
 * @model
 * @generated
 */
public interface Type extends RelationTarget {
   /**
    * Returns the value of the '<em><b>Attributes</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute}.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner <em>Owner</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Attributes</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getType_Attributes()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner
    * @model opposite="owner" containment="true"
    * @generated
    */
   EList<Attribute> getAttributes();

   /**
    * Returns the value of the '<em><b>Operations</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation}.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner <em>Owner</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Operations</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getType_Operations()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner
    * @model opposite="owner" containment="true"
    * @generated
    */
   EList<Operation> getOperations();

} // Type
