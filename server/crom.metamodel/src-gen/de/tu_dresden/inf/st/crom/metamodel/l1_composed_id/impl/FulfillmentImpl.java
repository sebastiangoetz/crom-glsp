/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fulfillment</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl#getFilled <em>Filled</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl#getFiller <em>Filler</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FulfillmentImpl extends RelationImpl implements Fulfillment {
   /**
    * The cached value of the '{@link #getFilled() <em>Filled</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getFilled()
    * @generated
    * @ordered
    */
   protected AbstractRole filled;

   /**
    * The cached value of the '{@link #getFiller() <em>Filler</em>}' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getFiller()
    * @generated
    * @ordered
    */
   protected Type filler;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected FulfillmentImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.FULFILLMENT;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * Here, it returns the filler of the fulfillment.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      return getFiller();
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * Here, it returns the filled role of the fulfillment, which is expected to be a RelationTarget.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      AbstractRole filledRole = getFilled();
        if (filledRole instanceof RelationTarget) {
             return (RelationTarget) filledRole;
        } else {
           throw new IllegalStateException("Filled role is not a RelationTarget: " + filledRole.getClass().getSimpleName());
        }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AbstractRole getFilled() {
      if (filled != null && filled.eIsProxy()) {
         InternalEObject oldFilled = (InternalEObject)filled;
         filled = (AbstractRole)eResolveProxy(oldFilled);
         if (filled != oldFilled) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.FULFILLMENT__FILLED, oldFilled, filled));
         }
      }
      return filled;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public AbstractRole basicGetFilled() {
      return filled;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setFilled(AbstractRole newFilled) {
      AbstractRole oldFilled = filled;
      filled = newFilled;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.FULFILLMENT__FILLED, oldFilled, filled));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Type getFiller() {
      if (filler != null && filler.eIsProxy()) {
         InternalEObject oldFiller = (InternalEObject)filler;
         filler = (Type)eResolveProxy(oldFiller);
         if (filler != oldFiller) {
            if (eNotificationRequired())
               eNotify(new ENotificationImpl(this, Notification.RESOLVE, CromPackage.FULFILLMENT__FILLER, oldFiller, filler));
         }
      }
      return filler;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Type basicGetFiller() {
      return filler;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setFiller(Type newFiller) {
      Type oldFiller = filler;
      filler = newFiller;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.FULFILLMENT__FILLER, oldFiller, filler));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.FULFILLMENT__ID:
            return getId();
         case CromPackage.FULFILLMENT__FILLED:
            if (resolve) return getFilled();
            return basicGetFilled();
         case CromPackage.FULFILLMENT__FILLER:
            if (resolve) return getFiller();
            return basicGetFiller();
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
         case CromPackage.FULFILLMENT__ID:
            setId((String)newValue);
            return;
         case CromPackage.FULFILLMENT__FILLED:
            setFilled((AbstractRole)newValue);
            return;
         case CromPackage.FULFILLMENT__FILLER:
            setFiller((Type)newValue);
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
         case CromPackage.FULFILLMENT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.FULFILLMENT__FILLED:
            setFilled((AbstractRole)null);
            return;
         case CromPackage.FULFILLMENT__FILLER:
            setFiller((Type)null);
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
         case CromPackage.FULFILLMENT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.FULFILLMENT__FILLED:
            return filled != null;
         case CromPackage.FULFILLMENT__FILLER:
            return filler != null;
      }
      return eDynamicIsSet(featureID);
   }

} //FulfillmentImpl
