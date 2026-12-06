/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Role Inheritance</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl#getSuper <em>Super</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl#getSub <em>Sub</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoleInheritanceImpl extends InheritanceImpl implements RoleInheritance {
   /**
    * The cached value of the '{@link #getSuper() <em>Super</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getSuper()
    * @generated
    * @ordered
    */
   protected RoleType super_;

   /**
    * The cached value of the '{@link #getSub() <em>Sub</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getSub()
    * @generated
    * @ordered
    */
   protected RoleType sub;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected RoleInheritanceImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.ROLE_INHERITANCE;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * Here, it returns the sub element, which is the source in this case.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      return getSub();
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * Here, it returns the super element, which is the target in this case.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      return getSuper();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleType getSuper() {
      if (super_ != null && super_.eIsProxy()) {
         InternalEObject oldSuper = (InternalEObject)super_;
         super_ = (RoleType)eResolveProxy(oldSuper);
         if (super_ != oldSuper) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.ROLE_INHERITANCE__SUPER, oldSuper, super_));
         }
      }
      return super_;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public RoleType basicGetSuper() {
      return super_;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setSuper(RoleType newSuper) {
      RoleType oldSuper = super_;
      super_ = newSuper;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.ROLE_INHERITANCE__SUPER, oldSuper, super_));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleType getSub() {
      if (sub != null && sub.eIsProxy()) {
         InternalEObject oldSub = (InternalEObject)sub;
         sub = (RoleType)eResolveProxy(oldSub);
         if (sub != oldSub) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.ROLE_INHERITANCE__SUB, oldSub, sub));
         }
      }
      return sub;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public RoleType basicGetSub() {
      return sub;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setSub(RoleType newSub) {
      RoleType oldSub = sub;
      sub = newSub;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.ROLE_INHERITANCE__SUB, oldSub, sub));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.ROLE_INHERITANCE__ID:
            return getId();
         case CromPackage.ROLE_INHERITANCE__SUPER:
            if (resolve) return getSuper();
            return basicGetSuper();
         case CromPackage.ROLE_INHERITANCE__SUB:
            if (resolve) return getSub();
            return basicGetSub();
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
         case CromPackage.ROLE_INHERITANCE__ID:
            setId((String)newValue);
            return;
         case CromPackage.ROLE_INHERITANCE__SUPER:
            setSuper((RoleType)newValue);
            return;
         case CromPackage.ROLE_INHERITANCE__SUB:
            setSub((RoleType)newValue);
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
         case CromPackage.ROLE_INHERITANCE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.ROLE_INHERITANCE__SUPER:
            setSuper((RoleType)null);
            return;
         case CromPackage.ROLE_INHERITANCE__SUB:
            setSub((RoleType)null);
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
         case CromPackage.ROLE_INHERITANCE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.ROLE_INHERITANCE__SUPER:
            return super_ != null;
         case CromPackage.ROLE_INHERITANCE__SUB:
            return sub != null;
      }
      return eDynamicIsSet(featureID);
   }

} //RoleInheritanceImpl
