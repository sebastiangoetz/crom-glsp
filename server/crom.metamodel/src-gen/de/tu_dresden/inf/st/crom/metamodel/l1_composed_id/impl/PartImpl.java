/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Part</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl#getId <em>Id</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl#getWhole <em>Whole</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl#getLower <em>Lower</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl#getUpper <em>Upper</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl#getRole <em>Role</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PartImpl extends MinimalEObjectImpl.Container implements Part {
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
    * The default value of the '{@link #getLower() <em>Lower</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getLower()
    * @generated
    * @ordered
    */
   protected static final int LOWER_EDEFAULT = 0;

   /**
    * The cached value of the '{@link #getLower() <em>Lower</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getLower()
    * @generated
    * @ordered
    */
   protected int lower = LOWER_EDEFAULT;

   /**
    * The default value of the '{@link #getUpper() <em>Upper</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getUpper()
    * @generated
    * @ordered
    */
   protected static final int UPPER_EDEFAULT = -1;

   /**
    * The cached value of the '{@link #getUpper() <em>Upper</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getUpper()
    * @generated
    * @ordered
    */
   protected int upper = UPPER_EDEFAULT;

   /**
    * The cached value of the '{@link #getRole() <em>Role</em>}' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getRole()
    * @generated
    * @ordered
    */
   protected AbstractRole role;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected PartImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.PART;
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
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PART__ID, oldId, id));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public CompartmentType getWhole() {
      if (eContainerFeatureID() != CromPackage.PART__WHOLE) return null;
      return (CompartmentType)eInternalContainer();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public NotificationChain basicSetWhole(CompartmentType newWhole, NotificationChain msgs) {
      msgs = eBasicSetContainer((InternalEObject)newWhole, CromPackage.PART__WHOLE, msgs);
      return msgs;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setWhole(CompartmentType newWhole) {
      if (newWhole != eInternalContainer() || (eContainerFeatureID() != CromPackage.PART__WHOLE && newWhole != null)) {
         if (EcoreUtil.isAncestor(this, newWhole))
            throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
         NotificationChain msgs = null;
         if (eInternalContainer() != null)
            msgs = eBasicRemoveFromContainer(msgs);
         if (newWhole != null)
            msgs = ((InternalEObject)newWhole).eInverseAdd(this, CromPackage.COMPARTMENT_TYPE__PARTS, CompartmentType.class, msgs);
         msgs = basicSetWhole(newWhole, msgs);
         if (msgs != null) msgs.dispatch();
      }
      else if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PART__WHOLE, newWhole, newWhole));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public int getLower() {
      return lower;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setLower(int newLower) {
      int oldLower = lower;
      lower = newLower;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PART__LOWER, oldLower, lower));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public int getUpper() {
      return upper;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setUpper(int newUpper) {
      int oldUpper = upper;
      upper = newUpper;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PART__UPPER, oldUpper, upper));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AbstractRole getRole() {
      return role;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public NotificationChain basicSetRole(AbstractRole newRole, NotificationChain msgs) {
      AbstractRole oldRole = role;
      role = newRole;
      if (eNotificationRequired()) {
         ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, CromPackage.PART__ROLE, oldRole, newRole);
         if (msgs == null) msgs = notification; else msgs.add(notification);
      }
      return msgs;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setRole(AbstractRole newRole) {
      if (newRole != role) {
         NotificationChain msgs = null;
         if (role != null)
            msgs = ((InternalEObject)role).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - CromPackage.PART__ROLE, null, msgs);
         if (newRole != null)
            msgs = ((InternalEObject)newRole).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - CromPackage.PART__ROLE, null, msgs);
         msgs = basicSetRole(newRole, msgs);
         if (msgs != null) msgs.dispatch();
      }
      else if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PART__ROLE, newRole, newRole));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
      switch (featureID) {
         case CromPackage.PART__WHOLE:
            if (eInternalContainer() != null)
               msgs = eBasicRemoveFromContainer(msgs);
            return basicSetWhole((CompartmentType)otherEnd, msgs);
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
         case CromPackage.PART__WHOLE:
            return basicSetWhole(null, msgs);
         case CromPackage.PART__ROLE:
            return basicSetRole(null, msgs);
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
         case CromPackage.PART__WHOLE:
            return eInternalContainer().eInverseRemove(this, CromPackage.COMPARTMENT_TYPE__PARTS, CompartmentType.class, msgs);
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
         case CromPackage.PART__ID:
            return getId();
         case CromPackage.PART__WHOLE:
            return getWhole();
         case CromPackage.PART__LOWER:
            return getLower();
         case CromPackage.PART__UPPER:
            return getUpper();
         case CromPackage.PART__ROLE:
            return getRole();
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
         case CromPackage.PART__ID:
            setId((String)newValue);
            return;
         case CromPackage.PART__WHOLE:
            setWhole((CompartmentType)newValue);
            return;
         case CromPackage.PART__LOWER:
            setLower((Integer)newValue);
            return;
         case CromPackage.PART__UPPER:
            setUpper((Integer)newValue);
            return;
         case CromPackage.PART__ROLE:
            setRole((AbstractRole)newValue);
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
         case CromPackage.PART__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.PART__WHOLE:
            setWhole((CompartmentType)null);
            return;
         case CromPackage.PART__LOWER:
            setLower(LOWER_EDEFAULT);
            return;
         case CromPackage.PART__UPPER:
            setUpper(UPPER_EDEFAULT);
            return;
         case CromPackage.PART__ROLE:
            setRole((AbstractRole)null);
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
         case CromPackage.PART__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.PART__WHOLE:
            return getWhole() != null;
         case CromPackage.PART__LOWER:
            return lower != LOWER_EDEFAULT;
         case CromPackage.PART__UPPER:
            return upper != UPPER_EDEFAULT;
         case CromPackage.PART__ROLE:
            return role != null;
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
      result.append(", lower: ");
      result.append(lower);
      result.append(", upper: ");
      result.append(upper);
      result.append(')');
      return result.toString();
   }

} //PartImpl
