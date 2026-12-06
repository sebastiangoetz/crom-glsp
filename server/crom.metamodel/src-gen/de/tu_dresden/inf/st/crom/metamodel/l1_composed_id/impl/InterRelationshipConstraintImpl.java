/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Inter Relationship Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl#getFirst <em>First</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl#getSecond <em>Second</em>}</li>
 * </ul>
 *
 * @generated
 */
public class InterRelationshipConstraintImpl extends RelationshipConstraintImpl implements InterRelationshipConstraint {
   /**
    * The cached value of the '{@link #getFirst() <em>First</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getFirst()
    * @generated
    * @ordered
    */
   protected Relationship first;

   /**
    * The cached value of the '{@link #getSecond() <em>Second</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getSecond()
    * @generated
    * @ordered
    */
   protected Relationship second;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected InterRelationshipConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.INTER_RELATIONSHIP_CONSTRAINT;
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
      throw new UnsupportedOperationException("A InterRelationshipConstraint cannot have a source. A Relationship is not a RelationTarget.");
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
      throw new UnsupportedOperationException("A InterRelationshipConstraint cannot have a target. A Relationship is not a RelationTarget.");
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Relationship getFirst() {
      if (first != null && first.eIsProxy()) {
         InternalEObject oldFirst = (InternalEObject)first;
         first = (Relationship)eResolveProxy(oldFirst);
         if (first != oldFirst) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST, oldFirst, first));
         }
      }
      return first;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Relationship basicGetFirst() {
      return first;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setFirst(Relationship newFirst) {
      Relationship oldFirst = first;
      first = newFirst;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST, oldFirst, first));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Relationship getSecond() {
      if (second != null && second.eIsProxy()) {
         InternalEObject oldSecond = (InternalEObject)second;
         second = (Relationship)eResolveProxy(oldSecond);
         if (second != oldSecond) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND, oldSecond, second));
         }
      }
      return second;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Relationship basicGetSecond() {
      return second;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setSecond(Relationship newSecond) {
      Relationship oldSecond = second;
      second = newSecond;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND, oldSecond, second));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__ID:
            return getId();
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST:
            if (resolve) return getFirst();
            return basicGetFirst();
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND:
            if (resolve) return getSecond();
            return basicGetSecond();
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
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__ID:
            setId((String)newValue);
            return;
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST:
            setFirst((Relationship)newValue);
            return;
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND:
            setSecond((Relationship)newValue);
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
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST:
            setFirst((Relationship)null);
            return;
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND:
            setSecond((Relationship)null);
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
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__FIRST:
            return first != null;
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT__SECOND:
            return second != null;
      }
      return eDynamicIsSet(featureID);
   }

} //InterRelationshipConstraintImpl
