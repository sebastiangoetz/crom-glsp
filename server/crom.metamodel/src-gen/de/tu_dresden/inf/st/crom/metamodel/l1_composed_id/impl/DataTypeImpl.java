/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Data Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl#isSerializable <em>Serializable</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl#getTr_extends <em>Tr extends</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DataTypeImpl extends RigidTypeImpl implements DataType {
   /**
    * The default value of the '{@link #isSerializable() <em>Serializable</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #isSerializable()
    * @generated
    * @ordered
    */
   protected static final boolean SERIALIZABLE_EDEFAULT = false;

   /**
    * The cached value of the '{@link #isSerializable() <em>Serializable</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #isSerializable()
    * @generated
    * @ordered
    */
   protected boolean serializable = SERIALIZABLE_EDEFAULT;

   /**
    * The cached value of the '{@link #getTr_extends() <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getTr_extends()
    * @generated
    * @ordered
    */
   protected DataType tr_extends;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected DataTypeImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.DATA_TYPE;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public boolean isSerializable() {
      return serializable;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setSerializable(boolean newSerializable) {
      boolean oldSerializable = serializable;
      serializable = newSerializable;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.DATA_TYPE__SERIALIZABLE, oldSerializable, serializable));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public DataType getTr_extends() {
      if (tr_extends != null && tr_extends.eIsProxy()) {
         InternalEObject oldTr_extends = (InternalEObject)tr_extends;
         tr_extends = (DataType)eResolveProxy(oldTr_extends);
         if (tr_extends != oldTr_extends) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.DATA_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
         }
      }
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public DataType basicGetTr_extends() {
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setTr_extends(DataType newTr_extends) {
      DataType oldTr_extends = tr_extends;
      tr_extends = newTr_extends;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.DATA_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.DATA_TYPE__ID:
            return getId();
         case CromPackage.DATA_TYPE__NAME:
            return getName();
         case CromPackage.DATA_TYPE__INCOMING:
            return getIncoming();
         case CromPackage.DATA_TYPE__OUTGOING:
            return getOutgoing();
         case CromPackage.DATA_TYPE__ATTRIBUTES:
            return getAttributes();
         case CromPackage.DATA_TYPE__OPERATIONS:
            return getOperations();
         case CromPackage.DATA_TYPE__SERIALIZABLE:
            return isSerializable();
         case CromPackage.DATA_TYPE__TR_EXTENDS:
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
         case CromPackage.DATA_TYPE__ID:
            setId((String)newValue);
            return;
         case CromPackage.DATA_TYPE__NAME:
            setName((String)newValue);
            return;
         case CromPackage.DATA_TYPE__INCOMING:
            getIncoming().clear();
            getIncoming().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.DATA_TYPE__OUTGOING:
            getOutgoing().clear();
            getOutgoing().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.DATA_TYPE__ATTRIBUTES:
            getAttributes().clear();
            getAttributes().addAll((Collection<? extends Attribute>)newValue);
            return;
         case CromPackage.DATA_TYPE__OPERATIONS:
            getOperations().clear();
            getOperations().addAll((Collection<? extends Operation>)newValue);
            return;
         case CromPackage.DATA_TYPE__SERIALIZABLE:
            setSerializable((Boolean)newValue);
            return;
         case CromPackage.DATA_TYPE__TR_EXTENDS:
            setTr_extends((DataType)newValue);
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
         case CromPackage.DATA_TYPE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.DATA_TYPE__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.DATA_TYPE__INCOMING:
            getIncoming().clear();
            return;
         case CromPackage.DATA_TYPE__OUTGOING:
            getOutgoing().clear();
            return;
         case CromPackage.DATA_TYPE__ATTRIBUTES:
            getAttributes().clear();
            return;
         case CromPackage.DATA_TYPE__OPERATIONS:
            getOperations().clear();
            return;
         case CromPackage.DATA_TYPE__SERIALIZABLE:
            setSerializable(SERIALIZABLE_EDEFAULT);
            return;
         case CromPackage.DATA_TYPE__TR_EXTENDS:
            setTr_extends((DataType)null);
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
         case CromPackage.DATA_TYPE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.DATA_TYPE__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.DATA_TYPE__INCOMING:
            return incoming != null && !incoming.isEmpty();
         case CromPackage.DATA_TYPE__OUTGOING:
            return outgoing != null && !outgoing.isEmpty();
         case CromPackage.DATA_TYPE__ATTRIBUTES:
            return attributes != null && !attributes.isEmpty();
         case CromPackage.DATA_TYPE__OPERATIONS:
            return operations != null && !operations.isEmpty();
         case CromPackage.DATA_TYPE__SERIALIZABLE:
            return serializable != SERIALIZABLE_EDEFAULT;
         case CromPackage.DATA_TYPE__TR_EXTENDS:
            return tr_extends != null;
      }
      return eDynamicIsSet(featureID);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public String toString() {
      if (eIsProxy()) return super.toString();

      StringBuilder result = new StringBuilder(super.toString());
      result.append(" (serializable: ");
      result.append(serializable);
      result.append(')');
      return result.toString();
   }

} //DataTypeImpl
