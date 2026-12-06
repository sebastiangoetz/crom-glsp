/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromPackage;
import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import java.util.Collection;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Complex Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl#getTargets <em>Targets</em>}</li>
 *   <li>{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl#getExpression <em>Expression</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComplexConstraintImpl extends ConstraintImpl implements ComplexConstraint {
   /**
    * The cached value of the '{@link #getTargets() <em>Targets</em>}' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getTargets()
    * @generated
    * @ordered
    */
   protected EList<AbstractRole> targets;

   /**
    * The default value of the '{@link #getExpression() <em>Expression</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getExpression()
    * @generated
    * @ordered
    */
   protected static final String EXPRESSION_EDEFAULT = null;

   /**
    * The cached value of the '{@link #getExpression() <em>Expression</em>}' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see #getExpression()
    * @generated
    * @ordered
    */
   protected String expression = EXPRESSION_EDEFAULT;

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   protected ComplexConstraintImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   protected EClass eStaticClass() {
      return CromPackage.Literals.COMPLEX_CONSTRAINT;
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the source of the relation.
    * This method must be implemented by subclasses to return the appropriate source type.
    * Here, it returns the first role of the list of targets.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getSource() {
      if (getTargets().isEmpty()) {
         return null;
      }
      AbstractRole source = getTargets().get(0);
      if (source instanceof RelationTarget) {
         return (RelationTarget) source;
      } else {
         throw new IllegalStateException("Source is not a RelationTarget: " + source.getClass().getSimpleName());
      }
   }

   /**
    * <!-- begin-user-doc -->
    * Returns the target of the relation.
    * This method must be implemented by subclasses to return the appropriate target type.
    * Here, it returns the last role of the list of targets.
    * <!-- end-user-doc -->
    *
    * @generated NOT
    */
   @Override
   public RelationTarget getTarget() {
      if (getTargets().isEmpty()) {
         return null;
      }
      AbstractRole target = getTargets().get(getTargets().size() - 1);
      if (target instanceof RelationTarget) {
         return (RelationTarget) target;
      } else {
         throw new IllegalStateException("Target is not a RelationTarget: " + target.getClass().getSimpleName());
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EList<AbstractRole> getTargets() {
      if (targets == null) {
         targets = new EObjectResolvingEList<AbstractRole>(AbstractRole.class, this, CromPackage.COMPLEX_CONSTRAINT__TARGETS);
      }
      return targets;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public String getExpression() {
      return expression;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public void setExpression(String newExpression) {
      String oldExpression = expression;
      expression = newExpression;
      if (eNotificationRequired())
         eNotify(new ENotificationImpl(this, Notification.SET, CromPackage.COMPLEX_CONSTRAINT__EXPRESSION, oldExpression, expression));
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object eGet(int featureID, boolean resolve, boolean coreType) {
      switch (featureID) {
         case CromPackage.COMPLEX_CONSTRAINT__ID:
            return getId();
         case CromPackage.COMPLEX_CONSTRAINT__TARGETS:
            return getTargets();
         case CromPackage.COMPLEX_CONSTRAINT__EXPRESSION:
            return getExpression();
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
         case CromPackage.COMPLEX_CONSTRAINT__ID:
            setId((String)newValue);
            return;
         case CromPackage.COMPLEX_CONSTRAINT__TARGETS:
            getTargets().clear();
            getTargets().addAll((Collection<? extends AbstractRole>)newValue);
            return;
         case CromPackage.COMPLEX_CONSTRAINT__EXPRESSION:
            setExpression((String)newValue);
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
         case CromPackage.COMPLEX_CONSTRAINT__ID:
            setId(ID_EDEFAULT);
            return;
         case CromPackage.COMPLEX_CONSTRAINT__TARGETS:
            getTargets().clear();
            return;
         case CromPackage.COMPLEX_CONSTRAINT__EXPRESSION:
            setExpression(EXPRESSION_EDEFAULT);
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
         case CromPackage.COMPLEX_CONSTRAINT__ID:
            return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
         case CromPackage.COMPLEX_CONSTRAINT__TARGETS:
            return targets != null && !targets.isEmpty();
         case CromPackage.COMPLEX_CONSTRAINT__EXPRESSION:
            return EXPRESSION_EDEFAULT == null ? expression != null : !EXPRESSION_EDEFAULT.equals(expression);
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
      result.append(" (expression: ");
      result.append(expression);
      result.append(')');
      return result.toString();
   }

} //ComplexConstraintImpl
