/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Parthood Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParthoodConstraintImpl#getKind <em>Kind</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ParthoodConstraintImpl extends IntraRelationshipConstraintImpl implements ParthoodConstraint {
   /**
    * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getKind()
    * @generated
    * @ordered
    */
   protected static final Parthood KIND_EDEFAULT = Parthood.UNCONSTRAINED;

   /**
    * The cached value of the '{@link #getKind() <em>Kind</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getKind()
    * @generated
    * @ordered
    */
   protected Parthood kind = KIND_EDEFAULT;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected ParthoodConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.PARTHOOD_CONSTRAINT;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Parthood getKind() {
      return kind;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setKind(Parthood newKind) {
      Parthood oldKind = kind;
      kind = newKind == null ? KIND_EDEFAULT : newKind;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.PARTHOOD_CONSTRAINT__KIND, oldKind, kind));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.PARTHOOD_CONSTRAINT__ID:
            return getId();
         case CromPackage.PARTHOOD_CONSTRAINT__RELATION:
            if (resolve) return getRelation();
            return basicGetRelation();
         case CromPackage.PARTHOOD_CONSTRAINT__KIND:
            return getKind();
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
         case CromPackage.PARTHOOD_CONSTRAINT__ID:
            setId((String)newValue);
            return;
         case CromPackage.PARTHOOD_CONSTRAINT__RELATION:
            setRelation((Relationship)newValue);
            return;
         case CromPackage.PARTHOOD_CONSTRAINT__KIND:
            setKind((Parthood)newValue);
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
         case CromPackage.PARTHOOD_CONSTRAINT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.PARTHOOD_CONSTRAINT__RELATION:
            setRelation((Relationship)null);
            return;
         case CromPackage.PARTHOOD_CONSTRAINT__KIND:
            setKind(KIND_EDEFAULT);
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
         case CromPackage.PARTHOOD_CONSTRAINT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.PARTHOOD_CONSTRAINT__RELATION:
            return relation != null;
         case CromPackage.PARTHOOD_CONSTRAINT__KIND:
            return kind != KIND_EDEFAULT;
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
      result.append(" (kind: ");
      result.append(kind);
      result.append(')');
      return result.toString();
   }

} //ParthoodConstraintImpl
