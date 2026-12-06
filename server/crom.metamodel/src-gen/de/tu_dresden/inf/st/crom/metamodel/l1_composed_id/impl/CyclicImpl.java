/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Cyclic;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cyclic</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class CyclicImpl extends IntraRelationshipConstraintImpl implements Cyclic {
   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected CyclicImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.CYCLIC;
   }

} //CyclicImpl
