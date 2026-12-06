/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl#getId <em>Id</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl#getElements <em>Elements</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl#getRelations <em>Relations</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelImpl extends MinimalEObjectImpl.Container implements Model {
   /**
    * The default value of the '{@link #getId() <em>Id</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getId()
    * @generated
    * @ordered
    */
   protected static final String ID_EDEFAULT = null;

   /**
    * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getId()
    * @generated
    * @ordered
    */
   protected String id = ID_EDEFAULT;

   /**
    * The cached value of the '{@link #getElements() <em>Elements</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getElements()
    * @generated
    * @ordered
    */
   protected EList<ModelElement> elements;

   /**
    * The cached value of the '{@link #getRelations() <em>Relations</em>}' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getRelations()
    * @generated
    * @ordered
    */
   protected EList<Relation> relations;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected ModelImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.MODEL;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public String getId() {
      return id;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setId(String newId) {
      String oldId = id;
      id = newId;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.MODEL__ID, oldId, id));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<ModelElement> getElements() {
      if (elements == null) {
         elements = new EObjectContainmentEList<ModelElement>(ModelElement.class, this, CromPackage.MODEL__ELEMENTS);
      }
      return elements;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<Relation> getRelations() {
      if (relations == null) {
         relations = new EObjectContainmentEList<Relation>(Relation.class, this, CromPackage.MODEL__RELATIONS);
      }
      return relations;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.MODEL__ELEMENTS:
            return ((InternalEList<?>)getElements()).basicRemove(otherEnd, msgs);
         case CromPackage.MODEL__RELATIONS:
            return ((InternalEList<?>)getRelations()).basicRemove(otherEnd, msgs);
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
         case CromPackage.MODEL__ID:
            return getId();
         case CromPackage.MODEL__ELEMENTS:
            return getElements();
         case CromPackage.MODEL__RELATIONS:
            return getRelations();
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
         case CromPackage.MODEL__ID:
            setId((String)newValue);
            return;
         case CromPackage.MODEL__ELEMENTS:
            getElements().clear();
            getElements().addAll((Collection<? extends ModelElement>)newValue);
            return;
         case CromPackage.MODEL__RELATIONS:
            getRelations().clear();
            getRelations().addAll((Collection<? extends Relation>)newValue);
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
         case CromPackage.MODEL__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.MODEL__ELEMENTS:
            getElements().clear();
            return;
         case CromPackage.MODEL__RELATIONS:
            getRelations().clear();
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
         case CromPackage.MODEL__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.MODEL__ELEMENTS:
            return elements != null && !elements.isEmpty();
         case CromPackage.MODEL__RELATIONS:
            return relations != null && !relations.isEmpty();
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
      result.append(" (id: ");
      result.append(id);
      result.append(')');
      return result.toString();
   }

} //ModelImpl
