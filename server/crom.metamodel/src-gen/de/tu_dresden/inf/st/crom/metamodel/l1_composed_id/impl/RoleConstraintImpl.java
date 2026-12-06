/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Role Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl#getFirst <em>First</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl#getSecond <em>Second</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoleConstraintImpl extends ConstraintImpl implements RoleConstraint {
   /**
    * The cached value of the '{@link #getFirst() <em>First</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getFirst()
    * @generated
    * @ordered
    */
   protected AbstractRole first;

   /**
    * The cached value of the '{@link #getSecond() <em>Second</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getSecond()
    * @generated
    * @ordered
    */
   protected AbstractRole second;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected RoleConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.ROLE_CONSTRAINT;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * Here, it returns the first role of the constraint.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      AbstractRole source = getFirst();
      if (source instanceof RelationTarget) {
         return (RelationTarget) source;
      } else {
         throw new IllegalStateException("Source is not a RelationTarget: " + source.getClass().getSimpleName());
      }
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * Here, it returns the second role of the constraint.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      AbstractRole target = getSecond();
      if (target instanceof RelationTarget) {
         return (RelationTarget) target;
      } else {
         throw new IllegalStateException("Target is not a RelationTarget: " + target.getClass().getSimpleName());
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AbstractRole getFirst() {
      if (first != null && first.eIsProxy()) {
         InternalEObject oldFirst = (InternalEObject)first;
         first = (AbstractRole)eResolveProxy(oldFirst);
         if (first != oldFirst) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.ROLE_CONSTRAINT__FIRST, oldFirst, first));
         }
      }
      return first;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public AbstractRole basicGetFirst() {
      return first;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setFirst(AbstractRole newFirst) {
      AbstractRole oldFirst = first;
      first = newFirst;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.ROLE_CONSTRAINT__FIRST, oldFirst, first));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AbstractRole getSecond() {
      if (second != null && second.eIsProxy()) {
         InternalEObject oldSecond = (InternalEObject)second;
         second = (AbstractRole)eResolveProxy(oldSecond);
         if (second != oldSecond) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.ROLE_CONSTRAINT__SECOND, oldSecond, second));
         }
      }
      return second;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public AbstractRole basicGetSecond() {
      return second;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setSecond(AbstractRole newSecond) {
      AbstractRole oldSecond = second;
      second = newSecond;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.ROLE_CONSTRAINT__SECOND, oldSecond, second));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.ROLE_CONSTRAINT__ID:
            return getId();
         case CromPackage.ROLE_CONSTRAINT__FIRST:
            if (resolve) return getFirst();
            return basicGetFirst();
         case CromPackage.ROLE_CONSTRAINT__SECOND:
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
         case CromPackage.ROLE_CONSTRAINT__ID:
            setId((String)newValue);
            return;
         case CromPackage.ROLE_CONSTRAINT__FIRST:
            setFirst((AbstractRole)newValue);
            return;
         case CromPackage.ROLE_CONSTRAINT__SECOND:
            setSecond((AbstractRole)newValue);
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
         case CromPackage.ROLE_CONSTRAINT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.ROLE_CONSTRAINT__FIRST:
            setFirst((AbstractRole)null);
            return;
         case CromPackage.ROLE_CONSTRAINT__SECOND:
            setSecond((AbstractRole)null);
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
         case CromPackage.ROLE_CONSTRAINT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.ROLE_CONSTRAINT__FIRST:
            return first != null;
         case CromPackage.ROLE_CONSTRAINT__SECOND:
            return second != null;
      }
      return eDynamicIsSet(featureID);
   }

} //RoleConstraintImpl
