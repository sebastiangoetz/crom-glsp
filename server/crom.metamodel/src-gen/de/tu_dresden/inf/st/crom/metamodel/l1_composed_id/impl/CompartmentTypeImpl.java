/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Constraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Compartment Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getParts <em>Parts</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getConstraints <em>Constraints</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getTr_extends <em>Tr extends</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getContains <em>Contains</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl#getFulfillments <em>Fulfillments</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CompartmentTypeImpl extends RigidTypeImpl implements CompartmentType {
   /**
    * The cached value of the '{@link #getParts() <em>Parts</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getParts()
    * @generated
    * @ordered
    */
   protected EList<Part> parts;

   /**
    * The cached value of the '{@link #getRelationships() <em>Relationships</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getRelationships()
    * @generated
    * @ordered
    */
   protected EList<Relationship> relationships;

   /**
    * The cached value of the '{@link #getConstraints() <em>Constraints</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getConstraints()
    * @generated
    * @ordered
    */
   protected EList<Constraint> constraints;

   /**
    * The cached value of the '{@link #getTr_extends() <em>Tr extends</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getTr_extends()
    * @generated
    * @ordered
    */
   protected CompartmentType tr_extends;

   /**
    * The cached value of the '{@link #getContains() <em>Contains</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getContains()
    * @generated
    * @ordered
    */
   protected EList<CompartmentType> contains;

   /**
    * The cached value of the '{@link #getFulfillments() <em>Fulfillments</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getFulfillments()
    * @generated
    * @ordered
    */
   protected EList<Fulfillment> fulfillments;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected CompartmentTypeImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.COMPARTMENT_TYPE;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Part> getParts() {
      if (parts == null) {
         parts = new EObjectContainmentWithInverseEList<Part>(Part.class, this, CromPackage.COMPARTMENT_TYPE__PARTS, CromPackage.PART__WHOLE);
      }
      return parts;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Relationship> getRelationships() {
      if (relationships == null) {
         relationships = new EObjectContainmentEList<Relationship>(Relationship.class, this, CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS);
      }
      return relationships;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Constraint> getConstraints() {
      if (constraints == null) {
         constraints = new EObjectContainmentEList<Constraint>(Constraint.class, this, CromPackage.COMPARTMENT_TYPE__CONSTRAINTS);
      }
      return constraints;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public CompartmentType getTr_extends() {
      if (tr_extends != null && tr_extends.eIsProxy()) {
         InternalEObject oldTr_extends = (InternalEObject)tr_extends;
         tr_extends = (CompartmentType)eResolveProxy(oldTr_extends);
         if (tr_extends != oldTr_extends) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.COMPARTMENT_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
         }
      }
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public CompartmentType basicGetTr_extends() {
      return tr_extends;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setTr_extends(CompartmentType newTr_extends) {
      CompartmentType oldTr_extends = tr_extends;
      tr_extends = newTr_extends;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.COMPARTMENT_TYPE__TR_EXTENDS, oldTr_extends, tr_extends));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<CompartmentType> getContains() {
      if (contains == null) {
         contains = new EObjectContainmentEList<CompartmentType>(CompartmentType.class, this, CromPackage.COMPARTMENT_TYPE__CONTAINS);
      }
      return contains;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Fulfillment> getFulfillments() {
      if (fulfillments == null) {
         fulfillments = new EObjectContainmentEList<Fulfillment>(Fulfillment.class, this, CromPackage.COMPARTMENT_TYPE__FULFILLMENTS);
      }
      return fulfillments;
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
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            return ((InternalEList<InternalEObject>)(InternalEList<?>)getAttributes()).basicAdd(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            return ((InternalEList<InternalEObject>)(InternalEList<?>)getOperations()).basicAdd(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            return ((InternalEList<InternalEObject>)(InternalEList<?>)getParts()).basicAdd(otherEnd, msgs);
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
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            return ((InternalEList<?>)getAttributes()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            return ((InternalEList<?>)getOperations()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            return ((InternalEList<?>)getParts()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS:
            return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__CONSTRAINTS:
            return ((InternalEList<?>)getConstraints()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__CONTAINS:
            return ((InternalEList<?>)getContains()).basicRemove(otherEnd, msgs);
         case CromPackage.COMPARTMENT_TYPE__FULFILLMENTS:
            return ((InternalEList<?>)getFulfillments()).basicRemove(otherEnd, msgs);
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
         case CromPackage.COMPARTMENT_TYPE__ID:
            return getId();
         case CromPackage.COMPARTMENT_TYPE__NAME:
            return getName();
         case CromPackage.COMPARTMENT_TYPE__INCOMING:
            return getIncoming();
         case CromPackage.COMPARTMENT_TYPE__OUTGOING:
            return getOutgoing();
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            return getAttributes();
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            return getOperations();
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            return getParts();
         case CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS:
            return getRelationships();
         case CromPackage.COMPARTMENT_TYPE__CONSTRAINTS:
            return getConstraints();
         case CromPackage.COMPARTMENT_TYPE__TR_EXTENDS:
            if (resolve) return getTr_extends();
            return basicGetTr_extends();
         case CromPackage.COMPARTMENT_TYPE__CONTAINS:
            return getContains();
         case CromPackage.COMPARTMENT_TYPE__FULFILLMENTS:
            return getFulfillments();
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
         case CromPackage.COMPARTMENT_TYPE__ID:
            setId((String)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__NAME:
            setName((String)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__INCOMING:
            getIncoming().clear();
            getIncoming().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__OUTGOING:
            getOutgoing().clear();
            getOutgoing().addAll((Collection<? extends Relation>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            getAttributes().clear();
            getAttributes().addAll((Collection<? extends Attribute>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            getOperations().clear();
            getOperations().addAll((Collection<? extends Operation>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            getParts().clear();
            getParts().addAll((Collection<? extends Part>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS:
            getRelationships().clear();
            getRelationships().addAll((Collection<? extends Relationship>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__CONSTRAINTS:
            getConstraints().clear();
            getConstraints().addAll((Collection<? extends Constraint>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__TR_EXTENDS:
            setTr_extends((CompartmentType)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__CONTAINS:
            getContains().clear();
            getContains().addAll((Collection<? extends CompartmentType>)newValue);
            return;
         case CromPackage.COMPARTMENT_TYPE__FULFILLMENTS:
            getFulfillments().clear();
            getFulfillments().addAll((Collection<? extends Fulfillment>)newValue);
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
         case CromPackage.COMPARTMENT_TYPE__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.COMPARTMENT_TYPE__NAME:
            setName(NAME_EDEFAULT);
            return;
         case CromPackage.COMPARTMENT_TYPE__INCOMING:
            getIncoming().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__OUTGOING:
            getOutgoing().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            getAttributes().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            getOperations().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            getParts().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS:
            getRelationships().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__CONSTRAINTS:
            getConstraints().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__TR_EXTENDS:
            setTr_extends((CompartmentType)null);
            return;
         case CromPackage.COMPARTMENT_TYPE__CONTAINS:
            getContains().clear();
            return;
         case CromPackage.COMPARTMENT_TYPE__FULFILLMENTS:
            getFulfillments().clear();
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
         case CromPackage.COMPARTMENT_TYPE__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.COMPARTMENT_TYPE__NAME:
            return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
         case CromPackage.COMPARTMENT_TYPE__INCOMING:
            return incoming != null && !incoming.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__OUTGOING:
            return outgoing != null && !outgoing.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__ATTRIBUTES:
            return attributes != null && !attributes.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__OPERATIONS:
            return operations != null && !operations.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__PARTS:
            return parts != null && !parts.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__RELATIONSHIPS:
            return relationships != null && !relationships.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__CONSTRAINTS:
            return constraints != null && !constraints.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__TR_EXTENDS:
            return tr_extends != null;
         case CromPackage.COMPARTMENT_TYPE__CONTAINS:
            return contains != null && !contains.isEmpty();
         case CromPackage.COMPARTMENT_TYPE__FULFILLMENTS:
            return fulfillments != null && !fulfillments.isEmpty();
      }
      return eDynamicIsSet(featureID);
   }

} //CompartmentTypeImpl
