/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Attribute</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AttributeImpl#getOwner <em>Owner</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AttributeImpl extends TypedElementImpl implements Attribute {
   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected AttributeImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.ATTRIBUTE;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Type getOwner() {
      if (eContainerFeatureID() != CromPackage.ATTRIBUTE__OWNER) return null;
      return (Type)eInternalContainer();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public NotificationChain basicSetOwner(Type newOwner, NotificationChain msgs) {
      msgs = eBasicSetContainer((InternalEObject)newOwner, CromPackage.ATTRIBUTE__OWNER, msgs);
      return msgs;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setOwner(Type newOwner) {
      if (newOwner != eInternalContainer() || (eContainerFeatureID() != CromPackage.ATTRIBUTE__OWNER && newOwner != null)) {
         if (EcoreUtil.isAncestor(this, newOwner))
            throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
         NotificationChain msgs = null;
         if (eInternalContainer() != null)
            msgs = eBasicRemoveFromContainer(msgs);
         if (newOwner != null)
            msgs = ((InternalEObject)newOwner).eInverseAdd(this, CromPackage.TYPE__ATTRIBUTES, Type.class, msgs);
         msgs = basicSetOwner(newOwner, msgs);
         if (msgs != null) msgs.dispatch();
      }
      else if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.ATTRIBUTE__OWNER, newOwner, newOwner));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.ATTRIBUTE__OWNER:
            if (eInternalContainer() != null)
               msgs = eBasicRemoveFromContainer(msgs);
            return basicSetOwner((Type)otherEnd, msgs);
      }
      return eDynamicInverseAdd(otherEnd, featureID, msgs);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.ATTRIBUTE__OWNER:
            return basicSetOwner(null, msgs);
      }
      return eDynamicInverseRemove(otherEnd, featureID, msgs);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
      switch (eContainerFeatureID()) {
         case CromPackage.ATTRIBUTE__OWNER:
            return eInternalContainer().eInverseRemove(this, CromPackage.TYPE__ATTRIBUTES, Type.class, msgs);
      }
      return eDynamicBasicRemoveFromContainer(msgs);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.ATTRIBUTE__ID:
            return getId();
         case CromPackage.ATTRIBUTE__NAME:
            return getName();
         case CromPackage.ATTRIBUTE__TYPE:
            if (resolve) return getType();
            return basicGetType();
         case CromPackage.ATTRIBUTE__OWNER:
            return getOwner();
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
         case CromPackage.ATTRIBUTE__ID:
            setId((String)newValue);
            return;
         case CromPackage.ATTRIBUTE__NAME:
            setName((String)newValue);
            return;
         case CromPackage.ATTRIBUTE__TYPE:
            setType((RigidType)newValue);
            return;
         case CromPackage.ATTRIBUTE__OWNER:
            setOwner((Type)newValue);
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
         case CromPackage.ATTRIBUTE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.ATTRIBUTE__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.ATTRIBUTE__TYPE:
            setType((RigidType)null);
            return;
         case CromPackage.ATTRIBUTE__OWNER:
            setOwner((Type)null);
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
         case CromPackage.ATTRIBUTE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.ATTRIBUTE__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.ATTRIBUTE__TYPE:
            return type != null;
         case CromPackage.ATTRIBUTE__OWNER:
            return getOwner() != null;
      }
      return eDynamicIsSet(featureID);
   }

} //AttributeImpl
