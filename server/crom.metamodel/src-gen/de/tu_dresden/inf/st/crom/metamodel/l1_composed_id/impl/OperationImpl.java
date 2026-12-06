/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Operation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl#getParams <em>Params</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl#getOperation <em>Operation</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl#getOwner <em>Owner</em>}</li>
 * </ul>
 *
 * @generated
 */
public class OperationImpl extends TypedElementImpl implements Operation {
   /**
    * The cached value of the '{@link #getParams() <em>Params</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getParams()
    * @generated
    * @ordered
    */
   protected EList<Parameter> params;

   /**
    * The default value of the '{@link #getOperation() <em>Operation</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getOperation()
    * @generated
    * @ordered
    */
   protected static final String OPERATION_EDEFAULT = null;

   /**
    * The cached value of the '{@link #getOperation() <em>Operation</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getOperation()
    * @generated
    * @ordered
    */
   protected String operation = OPERATION_EDEFAULT;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected OperationImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.OPERATION;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Parameter> getParams() {
      if (params == null) {
         params = new EObjectContainmentEList<Parameter>(Parameter.class, this, CromPackage.OPERATION__PARAMS);
      }
      return params;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public String getOperation() {
      return operation;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setOperation(String newOperation) {
      String oldOperation = operation;
      operation = newOperation;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.OPERATION__OPERATION, oldOperation, operation));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Type getOwner() {
      if (eContainerFeatureID() != CromPackage.OPERATION__OWNER) return null;
      return (Type)eInternalContainer();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public NotificationChain basicSetOwner(Type newOwner, NotificationChain msgs) {
      msgs = eBasicSetContainer((InternalEObject)newOwner, CromPackage.OPERATION__OWNER, msgs);
      return msgs;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setOwner(Type newOwner) {
      if (newOwner != eInternalContainer() || (eContainerFeatureID() != CromPackage.OPERATION__OWNER && newOwner != null)) {
         if (EcoreUtil.isAncestor(this, newOwner))
            throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
         NotificationChain msgs = null;
         if (eInternalContainer() != null)
            msgs = eBasicRemoveFromContainer(msgs);
         if (newOwner != null)
            msgs = ((InternalEObject)newOwner).eInverseAdd(this, CromPackage.TYPE__OPERATIONS, Type.class, msgs);
         msgs = basicSetOwner(newOwner, msgs);
         if (msgs != null) msgs.dispatch();
      }
      else if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.OPERATION__OWNER, newOwner, newOwner));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.OPERATION__OWNER:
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
         case CromPackage.OPERATION__PARAMS:
            return ((InternalEList<?>)getParams()).basicRemove(otherEnd, msgs);
         case CromPackage.OPERATION__OWNER:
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
         case CromPackage.OPERATION__OWNER:
            return eInternalContainer().eInverseRemove(this, CromPackage.TYPE__OPERATIONS, Type.class, msgs);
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
         case CromPackage.OPERATION__ID:
            return getId();
         case CromPackage.OPERATION__NAME:
            return getName();
         case CromPackage.OPERATION__TYPE:
            if (resolve) return getType();
            return basicGetType();
         case CromPackage.OPERATION__PARAMS:
            return getParams();
         case CromPackage.OPERATION__OPERATION:
            return getOperation();
         case CromPackage.OPERATION__OWNER:
            return getOwner();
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
         case CromPackage.OPERATION__ID:
            setId((String)newValue);
            return;
         case CromPackage.OPERATION__NAME:
            setName((String)newValue);
            return;
         case CromPackage.OPERATION__TYPE:
            setType((RigidType)newValue);
            return;
         case CromPackage.OPERATION__PARAMS:
            getParams().clear();
            getParams().addAll((Collection<? extends Parameter>)newValue);
            return;
         case CromPackage.OPERATION__OPERATION:
            setOperation((String)newValue);
            return;
         case CromPackage.OPERATION__OWNER:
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
         case CromPackage.OPERATION__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.OPERATION__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.OPERATION__TYPE:
            setType((RigidType)null);
            return;
         case CromPackage.OPERATION__PARAMS:
            getParams().clear();
            return;
         case CromPackage.OPERATION__OPERATION:
            setOperation(OPERATION_EDEFAULT);
            return;
         case CromPackage.OPERATION__OWNER:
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
         case CromPackage.OPERATION__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.OPERATION__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.OPERATION__TYPE:
            return type != null;
         case CromPackage.OPERATION__PARAMS:
            return params != null && !params.isEmpty();
         case CromPackage.OPERATION__OPERATION:
            return OPERATION_EDEFAULT == null ? operation != null : !OPERATION_EDEFAULT.equals(operation);
         case CromPackage.OPERATION__OWNER:
            return getOwner() != null;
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
      result.append(" (operation: ");
      result.append(operation);
      result.append(')');
      return result.toString();
   }

} //OperationImpl
