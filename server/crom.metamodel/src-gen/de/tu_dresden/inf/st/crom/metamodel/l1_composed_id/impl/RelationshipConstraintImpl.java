/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipConstraint;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Relationship Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class RelationshipConstraintImpl extends ConstraintImpl implements RelationshipConstraint {
   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected RelationshipConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.RELATIONSHIP_CONSTRAINT;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      throw new UnsupportedOperationException("getSource() must be implemented by subclasses");
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      throw new UnsupportedOperationException("getTarget() must be implemented by subclasses");
   }

} //RelationshipConstraintImpl
