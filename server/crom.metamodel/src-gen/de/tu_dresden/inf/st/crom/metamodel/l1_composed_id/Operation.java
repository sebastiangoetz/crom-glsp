/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Operation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getParams <em>Params</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOperation <em>Operation</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner <em>Owner</em>}</li>
 * </ul>
 *
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getOperation()
 * @model
 * @generated
 */
public interface Operation extends TypedElement {
   /**
    * Returns the value of the '<em><b>Params</b></em>' containment reference list.
    * The list contents are of type {@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter}.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Params</em>' containment reference list.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getOperation_Params()
    * @model containment="true"
    * @generated
    */
   EList<Parameter> getParams();

   /**
    * Returns the value of the '<em><b>Operation</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Operation</em>' attribute.
    * @see #setOperation(String)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getOperation_Operation()
    * @model
    * @generated
    */
   String getOperation();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOperation <em>Operation</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Operation</em>' attribute.
    * @see #getOperation()
    * @generated
    */
   void setOperation(String value);

   /**
    * Returns the value of the '<em><b>Owner</b></em>' container reference.
    * It is bidirectional and its opposite is '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getOperations <em>Operations</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the value of the '<em>Owner</em>' container reference.
    * @see #setOwner(Type)
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage#getOperation_Owner()
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getOperations
    * @model opposite="operations" required="true" transient="false"
    * @generated
    */
   Type getOwner();

   /**
    * Sets the value of the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner <em>Owner</em>}' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @param value the new value of the '<em>Owner</em>' container reference.
    * @see #getOwner()
    * @generated
    */
   void setOwner(Type value);

} // Operation
