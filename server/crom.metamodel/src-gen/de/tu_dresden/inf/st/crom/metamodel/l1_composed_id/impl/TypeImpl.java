/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl#getAttributes <em>Attributes</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl#getOperations <em>Operations</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TypeImpl extends RelationTargetImpl implements Type {
   /**
    * The cached value of the '{@link #getAttributes() <em>Attributes</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getAttributes()
    * @generated
    * @ordered
    */
   protected EList<Attribute> attributes;

   /**
    * The cached value of the '{@link #getOperations() <em>Operations</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getOperations()
    * @generated
    * @ordered
    */
   protected EList<Operation> operations;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected TypeImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.TYPE;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Attribute> getAttributes() {
      if (attributes == null) {
         attributes = new EObjectContainmentWithInverseEList<Attribute>(Attribute.class, this, CromPackage.TYPE__ATTRIBUTES, CromPackage.ATTRIBUTE__OWNER);
      }
      return attributes;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Operation> getOperations() {
      if (operations == null) {
         operations = new EObjectContainmentWithInverseEList<Operation>(Operation.class, this, CromPackage.TYPE__OPERATIONS, CromPackage.OPERATION__OWNER);
      }
      return operations;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @SuppressWarnings("unchecked")
   @Override
   public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.TYPE__ATTRIBUTES:
            return ((InternalEList<InternalEObject>)(InternalEList<?>)getAttributes()).basicAdd(otherEnd, msgs);
         case CromPackage.TYPE__OPERATIONS:
            return ((InternalEList<InternalEObject>)(InternalEList<?>)getOperations()).basicAdd(otherEnd, msgs);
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
         case CromPackage.TYPE__ATTRIBUTES:
            return ((InternalEList<?>)getAttributes()).basicRemove(otherEnd, msgs);
         case CromPackage.TYPE__OPERATIONS:
            return ((InternalEList<?>)getOperations()).basicRemove(otherEnd, msgs);
      }
      return eDynamicInverseRemove(otherEnd, featureID, msgs);
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.TYPE__ID:
            return getId();
         case CromPackage.TYPE__NAME:
            return getName();
         case CromPackage.TYPE__INCOMING:
            return getIncoming();
         case CromPackage.TYPE__OUTGOING:
            return getOutgoing();
         case CromPackage.TYPE__ATTRIBUTES:
            return getAttributes();
         case CromPackage.TYPE__OPERATIONS:
            return getOperations();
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
         case CromPackage.TYPE__ID:
            setId((String)newValue);
            return;
         case CromPackage.TYPE__NAME:
            setName((String)newValue);
            return;
         case CromPackage.TYPE__INCOMING:
            getIncoming().clear();
            getIncoming().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.TYPE__OUTGOING:
            getOutgoing().clear();
            getOutgoing().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.TYPE__ATTRIBUTES:
            getAttributes().clear();
            getAttributes().addAll((Collection<? extends Attribute>)newValue);
            return;
         case CromPackage.TYPE__OPERATIONS:
            getOperations().clear();
            getOperations().addAll((Collection<? extends Operation>)newValue);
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
         case CromPackage.TYPE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.TYPE__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.TYPE__INCOMING:
            getIncoming().clear();
            return;
         case CromPackage.TYPE__OUTGOING:
            getOutgoing().clear();
            return;
         case CromPackage.TYPE__ATTRIBUTES:
            getAttributes().clear();
            return;
         case CromPackage.TYPE__OPERATIONS:
            getOperations().clear();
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
         case CromPackage.TYPE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.TYPE__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.TYPE__INCOMING:
            return incoming != null && !incoming.isEmpty();
         case CromPackage.TYPE__OUTGOING:
            return outgoing != null && !outgoing.isEmpty();
         case CromPackage.TYPE__ATTRIBUTES:
            return attributes != null && !attributes.isEmpty();
         case CromPackage.TYPE__OPERATIONS:
            return operations != null && !operations.isEmpty();
      }
      return eDynamicIsSet(featureID);
   }

} //TypeImpl
