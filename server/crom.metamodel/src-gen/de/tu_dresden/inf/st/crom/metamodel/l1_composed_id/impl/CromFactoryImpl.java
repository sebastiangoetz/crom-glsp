/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl;

import de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CromFactoryImpl extends EFactoryImpl implements CromFactory {
   /**
    * Creates the default factory implementation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public static CromFactory init() {
      try {
         CromFactory theCromFactory = (CromFactory)EPackage.Registry.INSTANCE.getEFactory(CromPackage.eNS_URI);
         if (theCromFactory != null) {
            return theCromFactory;
         }
      }
      catch (Exception exception) {
         EcorePlugin.INSTANCE.log(exception);
      }
      return new CromFactoryImpl();
   }

   /**
    * Creates an instance of the factory.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public CromFactoryImpl() {
      super();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public EObject create(EClass eClass) {
      switch (eClass.getClassifierID()) {
         case CromPackage.MODEL: return createModel();
         case CromPackage.RIGID_TYPE: return createRigidType();
         case CromPackage.GROUP: return createGroup();
         case CromPackage.PARAMETER: return createParameter();
         case CromPackage.OPERATION: return createOperation();
         case CromPackage.ATTRIBUTE: return createAttribute();
         case CromPackage.TYPE: return createType();
         case CromPackage.DATA_TYPE: return createDataType();
         case CromPackage.NATURAL_TYPE: return createNaturalType();
         case CromPackage.COMPARTMENT_TYPE: return createCompartmentType();
         case CromPackage.ANTI_RIGID_TYPE: return createAntiRigidType();
         case CromPackage.ROLE_TYPE: return createRoleType();
         case CromPackage.RELATIONSHIP: return createRelationship();
         case CromPackage.FULFILLMENT: return createFulfillment();
         case CromPackage.INHERITANCE: return createInheritance();
         case CromPackage.CONSTRAINT: return createConstraint();
         case CromPackage.ROLE_CONSTRAINT: return createRoleConstraint();
         case CromPackage.RELATIONSHIP_CONSTRAINT: return createRelationshipConstraint();
         case CromPackage.INTRA_RELATIONSHIP_CONSTRAINT: return createIntraRelationshipConstraint();
         case CromPackage.INTER_RELATIONSHIP_CONSTRAINT: return createInterRelationshipConstraint();
         case CromPackage.COMPLEX_CONSTRAINT: return createComplexConstraint();
         case CromPackage.DATA_INHERITANCE: return createDataInheritance();
         case CromPackage.NATURAL_INHERITANCE: return createNaturalInheritance();
         case CromPackage.COMPARTMENT_INHERITANCE: return createCompartmentInheritance();
         case CromPackage.ROLE_INHERITANCE: return createRoleInheritance();
         case CromPackage.PLACE: return createPlace();
         case CromPackage.RELATIONSHIP_IMPLICATION: return createRelationshipImplication();
         case CromPackage.RELATIONSHIP_EXCLUSION: return createRelationshipExclusion();
         case CromPackage.IRREFLEXIVE: return createIrreflexive();
         case CromPackage.CYCLIC: return createCyclic();
         case CromPackage.TOTAL: return createTotal();
         case CromPackage.ACYCLIC: return createAcyclic();
         case CromPackage.REFLEXIVE: return createReflexive();
         case CromPackage.ROLE_GROUP: return createRoleGroup();
         case CromPackage.ROLE_IMPLICATION: return createRoleImplication();
         case CromPackage.ROLE_EQUIVALENCE: return createRoleEquivalence();
         case CromPackage.ROLE_PROHIBITION: return createRoleProhibition();
         case CromPackage.PART: return createPart();
         case CromPackage.PARTHOOD_CONSTRAINT: return createParthoodConstraint();
         case CromPackage.ABSTRACT_ROLE_REF: return createAbstractRoleRef();
         default:
            throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Object createFromString(EDataType eDataType, String initialValue) {
      switch (eDataType.getClassifierID()) {
         case CromPackage.DIRECTION:
            return createDirectionFromString(eDataType, initialValue);
         case CromPackage.PARTHOOD:
            return createParthoodFromString(eDataType, initialValue);
         default:
            throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public String convertToString(EDataType eDataType, Object instanceValue) {
      switch (eDataType.getClassifierID()) {
         case CromPackage.DIRECTION:
            return convertDirectionToString(eDataType, instanceValue);
         case CromPackage.PARTHOOD:
            return convertParthoodToString(eDataType, instanceValue);
         default:
            throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
      }
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Model createModel() {
      ModelImpl model = new ModelImpl();
      return model;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RigidType createRigidType() {
      RigidTypeImpl rigidType = new RigidTypeImpl();
      return rigidType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Group createGroup() {
      GroupImpl group = new GroupImpl();
      return group;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Parameter createParameter() {
      ParameterImpl parameter = new ParameterImpl();
      return parameter;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Operation createOperation() {
      OperationImpl operation = new OperationImpl();
      return operation;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Attribute createAttribute() {
      AttributeImpl attribute = new AttributeImpl();
      return attribute;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Type createType() {
      TypeImpl type = new TypeImpl();
      return type;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public DataType createDataType() {
      DataTypeImpl dataType = new DataTypeImpl();
      return dataType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NaturalType createNaturalType() {
      NaturalTypeImpl naturalType = new NaturalTypeImpl();
      return naturalType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public CompartmentType createCompartmentType() {
      CompartmentTypeImpl compartmentType = new CompartmentTypeImpl();
      return compartmentType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AntiRigidType createAntiRigidType() {
      AntiRigidTypeImpl antiRigidType = new AntiRigidTypeImpl();
      return antiRigidType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleType createRoleType() {
      RoleTypeImpl roleType = new RoleTypeImpl();
      return roleType;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Relationship createRelationship() {
      RelationshipImpl relationship = new RelationshipImpl();
      return relationship;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Fulfillment createFulfillment() {
      FulfillmentImpl fulfillment = new FulfillmentImpl();
      return fulfillment;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Inheritance createInheritance() {
      InheritanceImpl inheritance = new InheritanceImpl();
      return inheritance;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Constraint createConstraint() {
      ConstraintImpl constraint = new ConstraintImpl();
      return constraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleConstraint createRoleConstraint() {
      RoleConstraintImpl roleConstraint = new RoleConstraintImpl();
      return roleConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RelationshipConstraint createRelationshipConstraint() {
      RelationshipConstraintImpl relationshipConstraint = new RelationshipConstraintImpl();
      return relationshipConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public IntraRelationshipConstraint createIntraRelationshipConstraint() {
      IntraRelationshipConstraintImpl intraRelationshipConstraint = new IntraRelationshipConstraintImpl();
      return intraRelationshipConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public InterRelationshipConstraint createInterRelationshipConstraint() {
      InterRelationshipConstraintImpl interRelationshipConstraint = new InterRelationshipConstraintImpl();
      return interRelationshipConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public ComplexConstraint createComplexConstraint() {
      ComplexConstraintImpl complexConstraint = new ComplexConstraintImpl();
      return complexConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public DataInheritance createDataInheritance() {
      DataInheritanceImpl dataInheritance = new DataInheritanceImpl();
      return dataInheritance;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public NaturalInheritance createNaturalInheritance() {
      NaturalInheritanceImpl naturalInheritance = new NaturalInheritanceImpl();
      return naturalInheritance;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public CompartmentInheritance createCompartmentInheritance() {
      CompartmentInheritanceImpl compartmentInheritance = new CompartmentInheritanceImpl();
      return compartmentInheritance;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleInheritance createRoleInheritance() {
      RoleInheritanceImpl roleInheritance = new RoleInheritanceImpl();
      return roleInheritance;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Place createPlace() {
      PlaceImpl place = new PlaceImpl();
      return place;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RelationshipImplication createRelationshipImplication() {
      RelationshipImplicationImpl relationshipImplication = new RelationshipImplicationImpl();
      return relationshipImplication;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RelationshipExclusion createRelationshipExclusion() {
      RelationshipExclusionImpl relationshipExclusion = new RelationshipExclusionImpl();
      return relationshipExclusion;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Irreflexive createIrreflexive() {
      IrreflexiveImpl irreflexive = new IrreflexiveImpl();
      return irreflexive;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Cyclic createCyclic() {
      CyclicImpl cyclic = new CyclicImpl();
      return cyclic;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Total createTotal() {
      TotalImpl total = new TotalImpl();
      return total;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Acyclic createAcyclic() {
      AcyclicImpl acyclic = new AcyclicImpl();
      return acyclic;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Reflexive createReflexive() {
      ReflexiveImpl reflexive = new ReflexiveImpl();
      return reflexive;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleGroup createRoleGroup() {
      RoleGroupImpl roleGroup = new RoleGroupImpl();
      return roleGroup;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleImplication createRoleImplication() {
      RoleImplicationImpl roleImplication = new RoleImplicationImpl();
      return roleImplication;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleEquivalence createRoleEquivalence() {
      RoleEquivalenceImpl roleEquivalence = new RoleEquivalenceImpl();
      return roleEquivalence;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public RoleProhibition createRoleProhibition() {
      RoleProhibitionImpl roleProhibition = new RoleProhibitionImpl();
      return roleProhibition;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public Part createPart() {
      PartImpl part = new PartImpl();
      return part;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public ParthoodConstraint createParthoodConstraint() {
      ParthoodConstraintImpl parthoodConstraint = new ParthoodConstraintImpl();
      return parthoodConstraint;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public AbstractRoleRef createAbstractRoleRef() {
      AbstractRoleRefImpl abstractRoleRef = new AbstractRoleRefImpl();
      return abstractRoleRef;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Direction createDirectionFromString(EDataType eDataType, String initialValue) {
      Direction result = Direction.get(initialValue);
      if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
      return result;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public String convertDirectionToString(EDataType eDataType, Object instanceValue) {
      return instanceValue == null ? null : instanceValue.toString();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public Parthood createParthoodFromString(EDataType eDataType, String initialValue) {
      Parthood result = Parthood.get(initialValue);
      if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
      return result;
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   public String convertParthoodToString(EDataType eDataType, Object instanceValue) {
      return instanceValue == null ? null : instanceValue.toString();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   @Override
   public CromPackage getCromPackage() {
      return (CromPackage)getEPackage();
   }

   /**
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @deprecated
    * @generated
    */
   @Deprecated
   public static CromPackage getPackage() {
      return CromPackage.eINSTANCE;
   }

} //CromFactoryImpl
