/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Natural Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalTypeImpl#getTr_extends <em>Tr extends</em>}</li>
 * </ul>
 *
 * @generated
 */
public class NaturalTypeImpl extends RigidTypeImpl implements NaturalType {
   /**
    * The cached value of the '{@link #getTr_extends() <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getTr_extends()
    * @generated
    * @ordered
    */
   protected NaturalType tr_extends;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected NaturalTypeImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.NATURAL_TYPE;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NaturalType getTr_extends() {
      if (tr_extends != null && tr_extends.eIsProxy()) {
         InternalEObject oldTr_extends = (InternalEObject)tr_extends;
         tr_extends = (NaturalType)eResolveProxy(oldTr_extends);
         if (tr_extends != oldTr_extends) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.NATURAL_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
         }
      }
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public NaturalType basicGetTr_extends() {
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setTr_extends(NaturalType newTr_extends) {
      NaturalType oldTr_extends = tr_extends;
      tr_extends = newTr_extends;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.NATURAL_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.NATURAL_TYPE__ID:
            return getId();
         case CromPackage.NATURAL_TYPE__NAME:
            return getName();
         case CromPackage.NATURAL_TYPE__INCOMING:
            return getIncoming();
         case CromPackage.NATURAL_TYPE__OUTGOING:
            return getOutgoing();
         case CromPackage.NATURAL_TYPE__ATTRIBUTES:
            return getAttributes();
         case CromPackage.NATURAL_TYPE__OPERATIONS:
            return getOperations();
         case CromPackage.NATURAL_TYPE__TR_EXTENDS:
            if (resolve) return getTr_extends();
            return basicGetTr_extends();
      }
      return eDynamicGet(featureID, resolve, coreType);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @SuppressWarnings("unchecked")
   @Override
   public void eSet(int featureID, Object newValue) {
      switch (featureID) {
         case CromPackage.NATURAL_TYPE__ID:
            setId((String)newValue);
            return;
         case CromPackage.NATURAL_TYPE__NAME:
            setName((String)newValue);
            return;
         case CromPackage.NATURAL_TYPE__INCOMING:
            getIncoming().clear();
            getIncoming().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.NATURAL_TYPE__OUTGOING:
            getOutgoing().clear();
            getOutgoing().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.NATURAL_TYPE__ATTRIBUTES:
            getAttributes().clear();
            getAttributes().addAll((Collection<? extends Attribute>)newValue);
            return;
         case CromPackage.NATURAL_TYPE__OPERATIONS:
            getOperations().clear();
            getOperations().addAll((Collection<? extends Operation>)newValue);
            return;
         case CromPackage.NATURAL_TYPE__TR_EXTENDS:
            setTr_extends((NaturalType)newValue);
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
         case CromPackage.NATURAL_TYPE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.NATURAL_TYPE__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.NATURAL_TYPE__INCOMING:
            getIncoming().clear();
            return;
         case CromPackage.NATURAL_TYPE__OUTGOING:
            getOutgoing().clear();
            return;
         case CromPackage.NATURAL_TYPE__ATTRIBUTES:
            getAttributes().clear();
            return;
         case CromPackage.NATURAL_TYPE__OPERATIONS:
            getOperations().clear();
            return;
         case CromPackage.NATURAL_TYPE__TR_EXTENDS:
            setTr_extends((NaturalType)null);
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
         case CromPackage.NATURAL_TYPE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.NATURAL_TYPE__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.NATURAL_TYPE__INCOMING:
            return incoming != null && !incoming.isEmpty();
         case CromPackage.NATURAL_TYPE__OUTGOING:
            return outgoing != null && !outgoing.isEmpty();
         case CromPackage.NATURAL_TYPE__ATTRIBUTES:
            return attributes != null && !attributes.isEmpty();
         case CromPackage.NATURAL_TYPE__OPERATIONS:
            return operations != null && !operations.isEmpty();
         case CromPackage.NATURAL_TYPE__TR_EXTENDS:
            return tr_extends != null;
      }
      return eDynamicIsSet(featureID);
   }

} //NaturalTypeImpl
