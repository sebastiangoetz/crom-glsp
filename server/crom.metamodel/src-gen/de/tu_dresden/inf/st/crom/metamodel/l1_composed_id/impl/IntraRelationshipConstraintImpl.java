/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Intra Relationship Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IntraRelationshipConstraintImpl#getRelation <em>Relation</em>}</li>
 * </ul>
 *
 * @generated
 */
public class IntraRelationshipConstraintImpl extends RelationshipConstraintImpl implements IntraRelationshipConstraint {
   /**
    * The cached value of the '{@link #getRelation() <em>Relation</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getRelation()
    * @generated
    * @ordered
    */
   protected Relationship relation;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected IntraRelationshipConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.INTRA_RELATIONSHIP_CONSTRAINT;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * Here, it returns the first role of the relation.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      if (relation != null) {
         return relation.getFirst().getHolder();
      } else {
         throw new IllegalStateException("No relation defined for this constraint, therefore source cannot be determined.");
      }
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * Here, it returns the second role of the relation.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      if (relation != null) {
         return relation.getSecond().getHolder();
      } else {
         throw new IllegalStateException("No relation defined for this constraint, therefore target cannot be determined.");
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Relationship getRelation() {
      if (relation != null && relation.eIsProxy()) {
         InternalEObject oldRelation = (InternalEObject)relation;
         relation = (Relationship)eResolveProxy(oldRelation);
         if (relation != oldRelation) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION, oldRelation, relation));
         }
      }
      return relation;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Relationship basicGetRelation() {
      return relation;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setRelation(Relationship newRelation) {
      Relationship oldRelation = relation;
      relation = newRelation;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION, oldRelation, relation));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__ID:
            return getId();
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION:
            if (resolve) return getRelation();
            return basicGetRelation();
      }
      return eDynamicGet(featureID, resolve, coreType);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void eSet(int featureID, Object newValue) {
      switch (featureID) {
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__ID:
            setId((String)newValue);
            return;
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION:
            setRelation((Relationship)newValue);
            return;
      }
      eDynamicSet(featureID, newValue);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void eUnset(int featureID) {
      switch (featureID) {
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION:
            setRelation((Relationship)null);
            return;
      }
      eDynamicUnset(featureID);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public boolean eIsSet(int featureID) {
      switch (featureID) {
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT__RELATION:
            return relation != null;
      }
      return eDynamicIsSet(featureID);
   }

} //IntraRelationshipConstraintImpl
