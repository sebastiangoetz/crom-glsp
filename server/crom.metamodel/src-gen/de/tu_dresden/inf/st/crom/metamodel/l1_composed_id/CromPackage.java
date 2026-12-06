/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.metamodel.l1_composed_id;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CromFactory
 * @model kind="package"
 * @generated
 */
public interface CromPackage extends EPackage {
   /**
    * The package name.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   String eNAME = "l1_composed_id";

   /**
    * The package namespace URI.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   String eNS_URI = "platform:/resource/de.tu_dresden.inf.st.crom.metamodel.crom_l1_composed_id/";

   /**
    * The package namespace name.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   String eNS_PREFIX = "crom_l1_composed_id";

   /**
    * The singleton instance of the package.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    */
   CromPackage eINSTANCE = de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl.init();

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable <em>Identifiable</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIdentifiable()
    * @generated
    */
   int IDENTIFIABLE = 0;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IDENTIFIABLE__ID = 0;

   /**
    * The number of structural features of the '<em>Identifiable</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IDENTIFIABLE_FEATURE_COUNT = 1;

   /**
    * The number of operations of the '<em>Identifiable</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IDENTIFIABLE_OPERATION_COUNT = 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement <em>Named Element</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNamedElement()
    * @generated
    */
   int NAMED_ELEMENT = 1;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NAMED_ELEMENT__ID = IDENTIFIABLE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NAMED_ELEMENT__NAME = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Named Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NAMED_ELEMENT_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Named Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NAMED_ELEMENT_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement <em>Model Element</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getModelElement()
    * @generated
    */
   int MODEL_ELEMENT = 2;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_ELEMENT__ID = NAMED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_ELEMENT__NAME = NAMED_ELEMENT__NAME;

   /**
    * The number of structural features of the '<em>Model Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_ELEMENT_FEATURE_COUNT = NAMED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Model Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_ELEMENT_OPERATION_COUNT = NAMED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl <em>Model</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getModel()
    * @generated
    */
   int MODEL = 3;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL__ID = IDENTIFIABLE__ID;

   /**
    * The feature id for the '<em><b>Elements</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL__ELEMENTS = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Relations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL__RELATIONS = IDENTIFIABLE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Model</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 2;

   /**
    * The number of operations of the '<em>Model</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int MODEL_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationTargetImpl <em>Relation Target</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationTargetImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationTarget()
    * @generated
    */
   int RELATION_TARGET = 32;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET__ID = NAMED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET__NAME = NAMED_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET__INCOMING = NAMED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET__OUTGOING = NAMED_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Relation Target</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET_FEATURE_COUNT = NAMED_ELEMENT_FEATURE_COUNT + 2;

   /**
    * The number of operations of the '<em>Relation Target</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_TARGET_OPERATION_COUNT = NAMED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl <em>Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getType()
    * @generated
    */
   int TYPE = 10;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__ID = RELATION_TARGET__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__NAME = RELATION_TARGET__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__INCOMING = RELATION_TARGET__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__OUTGOING = RELATION_TARGET__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__ATTRIBUTES = RELATION_TARGET_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE__OPERATIONS = RELATION_TARGET_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE_FEATURE_COUNT = RELATION_TARGET_FEATURE_COUNT + 2;

   /**
    * The number of operations of the '<em>Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPE_OPERATION_COUNT = RELATION_TARGET_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RigidTypeImpl <em>Rigid Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RigidTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRigidType()
    * @generated
    */
   int RIGID_TYPE = 4;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__ID = TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__NAME = TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__INCOMING = TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__OUTGOING = TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__ATTRIBUTES = TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE__OPERATIONS = TYPE__OPERATIONS;

   /**
    * The number of structural features of the '<em>Rigid Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE_FEATURE_COUNT = TYPE_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Rigid Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RIGID_TYPE_OPERATION_COUNT = TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.GroupImpl <em>Group</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.GroupImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getGroup()
    * @generated
    */
   int GROUP = 5;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP__ID = MODEL_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP__NAME = MODEL_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Elements</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP__ELEMENTS = MODEL_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Relations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP__RELATIONS = MODEL_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Group</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP_FEATURE_COUNT = MODEL_ELEMENT_FEATURE_COUNT + 2;

   /**
    * The number of operations of the '<em>Group</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int GROUP_OPERATION_COUNT = MODEL_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationImpl <em>Relation</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelation()
    * @generated
    */
   int RELATION = 6;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION__ID = IDENTIFIABLE__ID;

   /**
    * The number of structural features of the '<em>Relation</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION___GET_SOURCE = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION___GET_TARGET = IDENTIFIABLE_OPERATION_COUNT + 1;

   /**
    * The number of operations of the '<em>Relation</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATION_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 2;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypedElementImpl <em>Typed Element</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypedElementImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getTypedElement()
    * @generated
    */
   int TYPED_ELEMENT = 44;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPED_ELEMENT__ID = NAMED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPED_ELEMENT__NAME = NAMED_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Type</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPED_ELEMENT__TYPE = NAMED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Typed Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPED_ELEMENT_FEATURE_COUNT = NAMED_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Typed Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TYPED_ELEMENT_OPERATION_COUNT = NAMED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParameterImpl <em>Parameter</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParameterImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParameter()
    * @generated
    */
   int PARAMETER = 7;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARAMETER__ID = TYPED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARAMETER__NAME = TYPED_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Type</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARAMETER__TYPE = TYPED_ELEMENT__TYPE;

   /**
    * The number of structural features of the '<em>Parameter</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARAMETER_FEATURE_COUNT = TYPED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Parameter</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARAMETER_OPERATION_COUNT = TYPED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl <em>Operation</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getOperation()
    * @generated
    */
   int OPERATION = 8;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__ID = TYPED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__NAME = TYPED_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Type</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__TYPE = TYPED_ELEMENT__TYPE;

   /**
    * The feature id for the '<em><b>Params</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__PARAMS = TYPED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Operation</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__OPERATION = TYPED_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Owner</b></em>' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION__OWNER = TYPED_ELEMENT_FEATURE_COUNT + 2;

   /**
    * The number of structural features of the '<em>Operation</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION_FEATURE_COUNT = TYPED_ELEMENT_FEATURE_COUNT + 3;

   /**
    * The number of operations of the '<em>Operation</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int OPERATION_OPERATION_COUNT = TYPED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AttributeImpl <em>Attribute</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AttributeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAttribute()
    * @generated
    */
   int ATTRIBUTE = 9;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE__ID = TYPED_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE__NAME = TYPED_ELEMENT__NAME;

   /**
    * The feature id for the '<em><b>Type</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE__TYPE = TYPED_ELEMENT__TYPE;

   /**
    * The feature id for the '<em><b>Owner</b></em>' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE__OWNER = TYPED_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Attribute</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE_FEATURE_COUNT = TYPED_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Attribute</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ATTRIBUTE_OPERATION_COUNT = TYPED_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl <em>Data Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDataType()
    * @generated
    */
   int DATA_TYPE = 11;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__ID = RIGID_TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__NAME = RIGID_TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__INCOMING = RIGID_TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__OUTGOING = RIGID_TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__ATTRIBUTES = RIGID_TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__OPERATIONS = RIGID_TYPE__OPERATIONS;

   /**
    * The feature id for the '<em><b>Serializable</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__SERIALIZABLE = RIGID_TYPE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE__TR_EXTENDS = RIGID_TYPE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Data Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE_FEATURE_COUNT = RIGID_TYPE_FEATURE_COUNT + 2;

   /**
    * The number of operations of the '<em>Data Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_TYPE_OPERATION_COUNT = RIGID_TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalTypeImpl <em>Natural Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNaturalType()
    * @generated
    */
   int NATURAL_TYPE = 12;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__ID = RIGID_TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__NAME = RIGID_TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__INCOMING = RIGID_TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__OUTGOING = RIGID_TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__ATTRIBUTES = RIGID_TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__OPERATIONS = RIGID_TYPE__OPERATIONS;

   /**
    * The feature id for the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE__TR_EXTENDS = RIGID_TYPE_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Natural Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE_FEATURE_COUNT = RIGID_TYPE_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Natural Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_TYPE_OPERATION_COUNT = RIGID_TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl <em>Compartment Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCompartmentType()
    * @generated
    */
   int COMPARTMENT_TYPE = 13;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__ID = RIGID_TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__NAME = RIGID_TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__INCOMING = RIGID_TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__OUTGOING = RIGID_TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__ATTRIBUTES = RIGID_TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__OPERATIONS = RIGID_TYPE__OPERATIONS;

   /**
    * The feature id for the '<em><b>Parts</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__PARTS = RIGID_TYPE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Relationships</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__RELATIONSHIPS = RIGID_TYPE_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Constraints</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__CONSTRAINTS = RIGID_TYPE_FEATURE_COUNT + 2;

   /**
    * The feature id for the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__TR_EXTENDS = RIGID_TYPE_FEATURE_COUNT + 3;

   /**
    * The feature id for the '<em><b>Contains</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__CONTAINS = RIGID_TYPE_FEATURE_COUNT + 4;

   /**
    * The feature id for the '<em><b>Fulfillments</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE__FULFILLMENTS = RIGID_TYPE_FEATURE_COUNT + 5;

   /**
    * The number of structural features of the '<em>Compartment Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE_FEATURE_COUNT = RIGID_TYPE_FEATURE_COUNT + 6;

   /**
    * The number of operations of the '<em>Compartment Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_TYPE_OPERATION_COUNT = RIGID_TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AntiRigidTypeImpl <em>Anti Rigid Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AntiRigidTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAntiRigidType()
    * @generated
    */
   int ANTI_RIGID_TYPE = 14;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__ID = TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__NAME = TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__INCOMING = TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__OUTGOING = TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__ATTRIBUTES = TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE__OPERATIONS = TYPE__OPERATIONS;

   /**
    * The number of structural features of the '<em>Anti Rigid Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE_FEATURE_COUNT = TYPE_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Anti Rigid Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ANTI_RIGID_TYPE_OPERATION_COUNT = TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleTypeImpl <em>Role Type</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleTypeImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleType()
    * @generated
    */
   int ROLE_TYPE = 15;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__ID = ANTI_RIGID_TYPE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__NAME = ANTI_RIGID_TYPE__NAME;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__INCOMING = ANTI_RIGID_TYPE__INCOMING;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__OUTGOING = ANTI_RIGID_TYPE__OUTGOING;

   /**
    * The feature id for the '<em><b>Attributes</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__ATTRIBUTES = ANTI_RIGID_TYPE__ATTRIBUTES;

   /**
    * The feature id for the '<em><b>Operations</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__OPERATIONS = ANTI_RIGID_TYPE__OPERATIONS;

   /**
    * The feature id for the '<em><b>Tr extends</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE__TR_EXTENDS = ANTI_RIGID_TYPE_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Role Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE_FEATURE_COUNT = ANTI_RIGID_TYPE_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Role Type</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_TYPE_OPERATION_COUNT = ANTI_RIGID_TYPE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImpl <em>Relationship</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationship()
    * @generated
    */
   int RELATIONSHIP = 16;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__ID = RELATION__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__NAME = RELATION_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>First</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__FIRST = RELATION_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Second</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__SECOND = RELATION_FEATURE_COUNT + 2;

   /**
    * The feature id for the '<em><b>Direction</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__DIRECTION = RELATION_FEATURE_COUNT + 3;

   /**
    * The feature id for the '<em><b>Tr constraints</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP__TR_CONSTRAINTS = RELATION_FEATURE_COUNT + 4;

   /**
    * The number of structural features of the '<em>Relationship</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_FEATURE_COUNT = RELATION_FEATURE_COUNT + 5;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP___GET_SOURCE = RELATION___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP___GET_TARGET = RELATION___GET_TARGET;

   /**
    * The number of operations of the '<em>Relationship</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_OPERATION_COUNT = RELATION_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl <em>Fulfillment</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getFulfillment()
    * @generated
    */
   int FULFILLMENT = 17;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT__ID = RELATION__ID;

   /**
    * The feature id for the '<em><b>Filled</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT__FILLED = RELATION_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Filler</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT__FILLER = RELATION_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Fulfillment</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT_FEATURE_COUNT = RELATION_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT___GET_SOURCE = RELATION___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT___GET_TARGET = RELATION___GET_TARGET;

   /**
    * The number of operations of the '<em>Fulfillment</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int FULFILLMENT_OPERATION_COUNT = RELATION_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InheritanceImpl <em>Inheritance</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InheritanceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getInheritance()
    * @generated
    */
   int INHERITANCE = 18;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INHERITANCE__ID = RELATION__ID;

   /**
    * The number of structural features of the '<em>Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INHERITANCE_FEATURE_COUNT = RELATION_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INHERITANCE___GET_SOURCE = RELATION___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INHERITANCE___GET_TARGET = RELATION___GET_TARGET;

   /**
    * The number of operations of the '<em>Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INHERITANCE_OPERATION_COUNT = RELATION_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ConstraintImpl <em>Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getConstraint()
    * @generated
    */
   int CONSTRAINT = 19;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CONSTRAINT__ID = RELATION__ID;

   /**
    * The number of structural features of the '<em>Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CONSTRAINT_FEATURE_COUNT = RELATION_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CONSTRAINT___GET_SOURCE = RELATION___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CONSTRAINT___GET_TARGET = RELATION___GET_TARGET;

   /**
    * The number of operations of the '<em>Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CONSTRAINT_OPERATION_COUNT = RELATION_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl <em>Role Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleConstraint()
    * @generated
    */
   int ROLE_CONSTRAINT = 20;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT__ID = CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT__FIRST = CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT__SECOND = CONSTRAINT_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Role Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT_FEATURE_COUNT = CONSTRAINT_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT___GET_SOURCE = CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT___GET_TARGET = CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Role Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_CONSTRAINT_OPERATION_COUNT = CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipConstraintImpl <em>Relationship Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipConstraint()
    * @generated
    */
   int RELATIONSHIP_CONSTRAINT = 21;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_CONSTRAINT__ID = CONSTRAINT__ID;

   /**
    * The number of structural features of the '<em>Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_CONSTRAINT_FEATURE_COUNT = CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_CONSTRAINT___GET_SOURCE = CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_CONSTRAINT___GET_TARGET = CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_CONSTRAINT_OPERATION_COUNT = CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IntraRelationshipConstraintImpl <em>Intra Relationship Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IntraRelationshipConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIntraRelationshipConstraint()
    * @generated
    */
   int INTRA_RELATIONSHIP_CONSTRAINT = 22;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT__ID = RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT__RELATION = RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Intra Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT = RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 1;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE = RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET = RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Intra Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT = RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl <em>Inter Relationship Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getInterRelationshipConstraint()
    * @generated
    */
   int INTER_RELATIONSHIP_CONSTRAINT = 23;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT__ID = RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT__FIRST = RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT__SECOND = RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Inter Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT = RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT___GET_SOURCE = RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT___GET_TARGET = RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Inter Relationship Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int INTER_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT = RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl <em>Complex Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getComplexConstraint()
    * @generated
    */
   int COMPLEX_CONSTRAINT = 24;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT__ID = CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Targets</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT__TARGETS = CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Expression</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT__EXPRESSION = CONSTRAINT_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Complex Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT_FEATURE_COUNT = CONSTRAINT_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT___GET_SOURCE = CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT___GET_TARGET = CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Complex Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPLEX_CONSTRAINT_OPERATION_COUNT = CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataInheritanceImpl <em>Data Inheritance</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataInheritanceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDataInheritance()
    * @generated
    */
   int DATA_INHERITANCE = 25;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE__ID = INHERITANCE__ID;

   /**
    * The feature id for the '<em><b>Super</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE__SUPER = INHERITANCE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Sub</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE__SUB = INHERITANCE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Data Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE_FEATURE_COUNT = INHERITANCE_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE___GET_SOURCE = INHERITANCE___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE___GET_TARGET = INHERITANCE___GET_TARGET;

   /**
    * The number of operations of the '<em>Data Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int DATA_INHERITANCE_OPERATION_COUNT = INHERITANCE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalInheritanceImpl <em>Natural Inheritance</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalInheritanceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNaturalInheritance()
    * @generated
    */
   int NATURAL_INHERITANCE = 26;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE__ID = INHERITANCE__ID;

   /**
    * The feature id for the '<em><b>Super</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE__SUPER = INHERITANCE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Sub</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE__SUB = INHERITANCE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Natural Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE_FEATURE_COUNT = INHERITANCE_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE___GET_SOURCE = INHERITANCE___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE___GET_TARGET = INHERITANCE___GET_TARGET;

   /**
    * The number of operations of the '<em>Natural Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int NATURAL_INHERITANCE_OPERATION_COUNT = INHERITANCE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentInheritanceImpl <em>Compartment Inheritance</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentInheritanceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCompartmentInheritance()
    * @generated
    */
   int COMPARTMENT_INHERITANCE = 27;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE__ID = INHERITANCE__ID;

   /**
    * The feature id for the '<em><b>Super</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE__SUPER = INHERITANCE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Sub</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE__SUB = INHERITANCE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Compartment Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE_FEATURE_COUNT = INHERITANCE_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE___GET_SOURCE = INHERITANCE___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE___GET_TARGET = INHERITANCE___GET_TARGET;

   /**
    * The number of operations of the '<em>Compartment Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int COMPARTMENT_INHERITANCE_OPERATION_COUNT = INHERITANCE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl <em>Role Inheritance</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleInheritance()
    * @generated
    */
   int ROLE_INHERITANCE = 28;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE__ID = INHERITANCE__ID;

   /**
    * The feature id for the '<em><b>Super</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE__SUPER = INHERITANCE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Sub</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE__SUB = INHERITANCE_FEATURE_COUNT + 1;

   /**
    * The number of structural features of the '<em>Role Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE_FEATURE_COUNT = INHERITANCE_FEATURE_COUNT + 2;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE___GET_SOURCE = INHERITANCE___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE___GET_TARGET = INHERITANCE___GET_TARGET;

   /**
    * The number of operations of the '<em>Role Inheritance</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_INHERITANCE_OPERATION_COUNT = INHERITANCE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PlaceImpl <em>Place</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PlaceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getPlace()
    * @generated
    */
   int PLACE = 29;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE__ID = IDENTIFIABLE__ID;

   /**
    * The feature id for the '<em><b>Lower</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE__LOWER = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Upper</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE__UPPER = IDENTIFIABLE_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Holder</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE__HOLDER = IDENTIFIABLE_FEATURE_COUNT + 2;

   /**
    * The number of structural features of the '<em>Place</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 3;

   /**
    * The number of operations of the '<em>Place</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PLACE_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImplicationImpl <em>Relationship Implication</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImplicationImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipImplication()
    * @generated
    */
   int RELATIONSHIP_IMPLICATION = 30;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION__ID = INTER_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION__FIRST = INTER_RELATIONSHIP_CONSTRAINT__FIRST;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION__SECOND = INTER_RELATIONSHIP_CONSTRAINT__SECOND;

   /**
    * The number of structural features of the '<em>Relationship Implication</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION_FEATURE_COUNT = INTER_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION___GET_SOURCE = INTER_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION___GET_TARGET = INTER_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Relationship Implication</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_IMPLICATION_OPERATION_COUNT = INTER_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipExclusionImpl <em>Relationship Exclusion</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipExclusionImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipExclusion()
    * @generated
    */
   int RELATIONSHIP_EXCLUSION = 31;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION__ID = INTER_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION__FIRST = INTER_RELATIONSHIP_CONSTRAINT__FIRST;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION__SECOND = INTER_RELATIONSHIP_CONSTRAINT__SECOND;

   /**
    * The number of structural features of the '<em>Relationship Exclusion</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION_FEATURE_COUNT = INTER_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION___GET_SOURCE = INTER_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION___GET_TARGET = INTER_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Relationship Exclusion</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int RELATIONSHIP_EXCLUSION_OPERATION_COUNT = INTER_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IrreflexiveImpl <em>Irreflexive</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IrreflexiveImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIrreflexive()
    * @generated
    */
   int IRREFLEXIVE = 33;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The number of structural features of the '<em>Irreflexive</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Irreflexive</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int IRREFLEXIVE_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CyclicImpl <em>Cyclic</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CyclicImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCyclic()
    * @generated
    */
   int CYCLIC = 34;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The number of structural features of the '<em>Cyclic</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Cyclic</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int CYCLIC_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TotalImpl <em>Total</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TotalImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getTotal()
    * @generated
    */
   int TOTAL = 35;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The number of structural features of the '<em>Total</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Total</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int TOTAL_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AcyclicImpl <em>Acyclic</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AcyclicImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAcyclic()
    * @generated
    */
   int ACYCLIC = 36;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The number of structural features of the '<em>Acyclic</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Acyclic</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ACYCLIC_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ReflexiveImpl <em>Reflexive</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ReflexiveImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getReflexive()
    * @generated
    */
   int REFLEXIVE = 37;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The number of structural features of the '<em>Reflexive</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Reflexive</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int REFLEXIVE_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement <em>Role Group Element</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleGroupElement()
    * @generated
    */
   int ROLE_GROUP_ELEMENT = 46;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP_ELEMENT__ID = IDENTIFIABLE__ID;

   /**
    * The number of structural features of the '<em>Role Group Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP_ELEMENT_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Role Group Element</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP_ELEMENT_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole <em>Abstract Role</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAbstractRole()
    * @generated
    */
   int ABSTRACT_ROLE = 38;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE__ID = ROLE_GROUP_ELEMENT__ID;

   /**
    * The number of structural features of the '<em>Abstract Role</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_FEATURE_COUNT = ROLE_GROUP_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of operations of the '<em>Abstract Role</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_OPERATION_COUNT = ROLE_GROUP_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleGroupImpl <em>Role Group</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleGroupImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleGroup()
    * @generated
    */
   int ROLE_GROUP = 39;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__ID = ABSTRACT_ROLE__ID;

   /**
    * The feature id for the '<em><b>Name</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__NAME = ABSTRACT_ROLE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Incoming</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__INCOMING = ABSTRACT_ROLE_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Outgoing</b></em>' reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__OUTGOING = ABSTRACT_ROLE_FEATURE_COUNT + 2;

   /**
    * The feature id for the '<em><b>Lower</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__LOWER = ABSTRACT_ROLE_FEATURE_COUNT + 3;

   /**
    * The feature id for the '<em><b>Upper</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__UPPER = ABSTRACT_ROLE_FEATURE_COUNT + 4;

   /**
    * The feature id for the '<em><b>Elements</b></em>' containment reference list.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP__ELEMENTS = ABSTRACT_ROLE_FEATURE_COUNT + 5;

   /**
    * The number of structural features of the '<em>Role Group</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP_FEATURE_COUNT = ABSTRACT_ROLE_FEATURE_COUNT + 6;

   /**
    * The number of operations of the '<em>Role Group</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_GROUP_OPERATION_COUNT = ABSTRACT_ROLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleImplicationImpl <em>Role Implication</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleImplicationImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleImplication()
    * @generated
    */
   int ROLE_IMPLICATION = 40;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION__ID = ROLE_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION__FIRST = ROLE_CONSTRAINT__FIRST;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION__SECOND = ROLE_CONSTRAINT__SECOND;

   /**
    * The number of structural features of the '<em>Role Implication</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION_FEATURE_COUNT = ROLE_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION___GET_SOURCE = ROLE_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION___GET_TARGET = ROLE_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Role Implication</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_IMPLICATION_OPERATION_COUNT = ROLE_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleEquivalenceImpl <em>Role Equivalence</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleEquivalenceImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleEquivalence()
    * @generated
    */
   int ROLE_EQUIVALENCE = 41;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE__ID = ROLE_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE__FIRST = ROLE_CONSTRAINT__FIRST;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE__SECOND = ROLE_CONSTRAINT__SECOND;

   /**
    * The number of structural features of the '<em>Role Equivalence</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE_FEATURE_COUNT = ROLE_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE___GET_SOURCE = ROLE_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE___GET_TARGET = ROLE_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Role Equivalence</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_EQUIVALENCE_OPERATION_COUNT = ROLE_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleProhibitionImpl <em>Role Prohibition</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleProhibitionImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleProhibition()
    * @generated
    */
   int ROLE_PROHIBITION = 42;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION__ID = ROLE_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>First</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION__FIRST = ROLE_CONSTRAINT__FIRST;

   /**
    * The feature id for the '<em><b>Second</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION__SECOND = ROLE_CONSTRAINT__SECOND;

   /**
    * The number of structural features of the '<em>Role Prohibition</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION_FEATURE_COUNT = ROLE_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION___GET_SOURCE = ROLE_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION___GET_TARGET = ROLE_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Role Prohibition</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ROLE_PROHIBITION_OPERATION_COUNT = ROLE_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl <em>Part</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getPart()
    * @generated
    */
   int PART = 43;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART__ID = IDENTIFIABLE__ID;

   /**
    * The feature id for the '<em><b>Whole</b></em>' container reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART__WHOLE = IDENTIFIABLE_FEATURE_COUNT + 0;

   /**
    * The feature id for the '<em><b>Lower</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART__LOWER = IDENTIFIABLE_FEATURE_COUNT + 1;

   /**
    * The feature id for the '<em><b>Upper</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART__UPPER = IDENTIFIABLE_FEATURE_COUNT + 2;

   /**
    * The feature id for the '<em><b>Role</b></em>' containment reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART__ROLE = IDENTIFIABLE_FEATURE_COUNT + 3;

   /**
    * The number of structural features of the '<em>Part</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART_FEATURE_COUNT = IDENTIFIABLE_FEATURE_COUNT + 4;

   /**
    * The number of operations of the '<em>Part</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PART_OPERATION_COUNT = IDENTIFIABLE_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParthoodConstraintImpl <em>Parthood Constraint</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParthoodConstraintImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParthoodConstraint()
    * @generated
    */
   int PARTHOOD_CONSTRAINT = 45;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT__ID = INTRA_RELATIONSHIP_CONSTRAINT__ID;

   /**
    * The feature id for the '<em><b>Relation</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT__RELATION = INTRA_RELATIONSHIP_CONSTRAINT__RELATION;

   /**
    * The feature id for the '<em><b>Kind</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT__KIND = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Parthood Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT_FEATURE_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_FEATURE_COUNT + 1;

   /**
    * The operation id for the '<em>Get Source</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT___GET_SOURCE = INTRA_RELATIONSHIP_CONSTRAINT___GET_SOURCE;

   /**
    * The operation id for the '<em>Get Target</em>' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT___GET_TARGET = INTRA_RELATIONSHIP_CONSTRAINT___GET_TARGET;

   /**
    * The number of operations of the '<em>Parthood Constraint</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int PARTHOOD_CONSTRAINT_OPERATION_COUNT = INTRA_RELATIONSHIP_CONSTRAINT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AbstractRoleRefImpl <em>Abstract Role Ref</em>}' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AbstractRoleRefImpl
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAbstractRoleRef()
    * @generated
    */
   int ABSTRACT_ROLE_REF = 47;

   /**
    * The feature id for the '<em><b>Id</b></em>' attribute.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_REF__ID = ROLE_GROUP_ELEMENT__ID;

   /**
    * The feature id for the '<em><b>Ref</b></em>' reference.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_REF__REF = ROLE_GROUP_ELEMENT_FEATURE_COUNT + 0;

   /**
    * The number of structural features of the '<em>Abstract Role Ref</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_REF_FEATURE_COUNT = ROLE_GROUP_ELEMENT_FEATURE_COUNT + 1;

   /**
    * The number of operations of the '<em>Abstract Role Ref</em>' class.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @generated
    * @ordered
    */
   int ABSTRACT_ROLE_REF_OPERATION_COUNT = ROLE_GROUP_ELEMENT_OPERATION_COUNT + 0;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction <em>Direction</em>}' enum.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDirection()
    * @generated
    */
   int DIRECTION = 48;

   /**
    * The meta object id for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood <em>Parthood</em>}' enum.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParthood()
    * @generated
    */
   int PARTHOOD = 49;


   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable <em>Identifiable</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Identifiable</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable
    * @generated
    */
   EClass getIdentifiable();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable#getId <em>Id</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Id</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable#getId()
    * @see #getIdentifiable()
    * @generated
    */
   EAttribute getIdentifiable_Id();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement <em>Named Element</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Named Element</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement
    * @generated
    */
   EClass getNamedElement();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement#getName <em>Name</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Name</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement#getName()
    * @see #getNamedElement()
    * @generated
    */
   EAttribute getNamedElement_Name();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement <em>Model Element</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Model Element</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement
    * @generated
    */
   EClass getModelElement();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model <em>Model</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Model</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model
    * @generated
    */
   EClass getModel();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getElements <em>Elements</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Elements</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getElements()
    * @see #getModel()
    * @generated
    */
   EReference getModel_Elements();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getRelations <em>Relations</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Relations</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Model#getRelations()
    * @see #getModel()
    * @generated
    */
   EReference getModel_Relations();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType <em>Rigid Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Rigid Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RigidType
    * @generated
    */
   EClass getRigidType();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Group <em>Group</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Group</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Group
    * @generated
    */
   EClass getGroup();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation <em>Relation</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relation</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation
    * @generated
    */
   EClass getRelation();

   /**
    * Returns the meta object for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation#getSource() <em>Get Source</em>}' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the '<em>Get Source</em>' operation.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation#getSource()
    * @generated
    */
   EOperation getRelation__GetSource();

   /**
    * Returns the meta object for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation#getTarget() <em>Get Target</em>}' operation.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the '<em>Get Target</em>' operation.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relation#getTarget()
    * @generated
    */
   EOperation getRelation__GetTarget();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter <em>Parameter</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Parameter</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parameter
    * @generated
    */
   EClass getParameter();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation <em>Operation</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Operation</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation
    * @generated
    */
   EClass getOperation();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getParams <em>Params</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Params</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getParams()
    * @see #getOperation()
    * @generated
    */
   EReference getOperation_Params();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOperation <em>Operation</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Operation</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOperation()
    * @see #getOperation()
    * @generated
    */
   EAttribute getOperation_Operation();

   /**
    * Returns the meta object for the container reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner <em>Owner</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the container reference '<em>Owner</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Operation#getOwner()
    * @see #getOperation()
    * @generated
    */
   EReference getOperation_Owner();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute <em>Attribute</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Attribute</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute
    * @generated
    */
   EClass getAttribute();

   /**
    * Returns the meta object for the container reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner <em>Owner</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the container reference '<em>Owner</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Attribute#getOwner()
    * @see #getAttribute()
    * @generated
    */
   EReference getAttribute_Owner();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type <em>Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type
    * @generated
    */
   EClass getType();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getAttributes <em>Attributes</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Attributes</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getAttributes()
    * @see #getType()
    * @generated
    */
   EReference getType_Attributes();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getOperations <em>Operations</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Operations</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Type#getOperations()
    * @see #getType()
    * @generated
    */
   EReference getType_Operations();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType <em>Data Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Data Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType
    * @generated
    */
   EClass getDataType();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#isSerializable <em>Serializable</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Serializable</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#isSerializable()
    * @see #getDataType()
    * @generated
    */
   EAttribute getDataType_Serializable();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#getTr_extends <em>Tr extends</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Tr extends</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataType#getTr_extends()
    * @see #getDataType()
    * @generated
    */
   EReference getDataType_Tr_extends();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType <em>Natural Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Natural Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType
    * @generated
    */
   EClass getNaturalType();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType#getTr_extends <em>Tr extends</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Tr extends</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalType#getTr_extends()
    * @see #getNaturalType()
    * @generated
    */
   EReference getNaturalType_Tr_extends();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType <em>Compartment Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Compartment Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType
    * @generated
    */
   EClass getCompartmentType();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getParts <em>Parts</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Parts</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getParts()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Parts();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getRelationships <em>Relationships</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Relationships</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getRelationships()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Relationships();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getConstraints <em>Constraints</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Constraints</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getConstraints()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Constraints();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getTr_extends <em>Tr extends</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Tr extends</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getTr_extends()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Tr_extends();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getContains <em>Contains</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Contains</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getContains()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Contains();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getFulfillments <em>Fulfillments</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Fulfillments</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentType#getFulfillments()
    * @see #getCompartmentType()
    * @generated
    */
   EReference getCompartmentType_Fulfillments();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AntiRigidType <em>Anti Rigid Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Anti Rigid Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AntiRigidType
    * @generated
    */
   EClass getAntiRigidType();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType <em>Role Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType
    * @generated
    */
   EClass getRoleType();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType#getTr_extends <em>Tr extends</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Tr extends</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleType#getTr_extends()
    * @see #getRoleType()
    * @generated
    */
   EReference getRoleType_Tr_extends();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship <em>Relationship</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relationship</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship
    * @generated
    */
   EClass getRelationship();

   /**
    * Returns the meta object for the containment reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getFirst <em>First</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference '<em>First</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getFirst()
    * @see #getRelationship()
    * @generated
    */
   EReference getRelationship_First();

   /**
    * Returns the meta object for the containment reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getSecond <em>Second</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference '<em>Second</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getSecond()
    * @see #getRelationship()
    * @generated
    */
   EReference getRelationship_Second();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getDirection <em>Direction</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Direction</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getDirection()
    * @see #getRelationship()
    * @generated
    */
   EAttribute getRelationship_Direction();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getTr_constraints <em>Tr constraints</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Tr constraints</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Relationship#getTr_constraints()
    * @see #getRelationship()
    * @generated
    */
   EReference getRelationship_Tr_constraints();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment <em>Fulfillment</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Fulfillment</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment
    * @generated
    */
   EClass getFulfillment();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFilled <em>Filled</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Filled</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFilled()
    * @see #getFulfillment()
    * @generated
    */
   EReference getFulfillment_Filled();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFiller <em>Filler</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Filler</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Fulfillment#getFiller()
    * @see #getFulfillment()
    * @generated
    */
   EReference getFulfillment_Filler();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Inheritance <em>Inheritance</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Inheritance</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Inheritance
    * @generated
    */
   EClass getInheritance();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Constraint <em>Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Constraint
    * @generated
    */
   EClass getConstraint();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint <em>Role Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint
    * @generated
    */
   EClass getRoleConstraint();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint#getFirst <em>First</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>First</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint#getFirst()
    * @see #getRoleConstraint()
    * @generated
    */
   EReference getRoleConstraint_First();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint#getSecond <em>Second</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Second</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleConstraint#getSecond()
    * @see #getRoleConstraint()
    * @generated
    */
   EReference getRoleConstraint_Second();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipConstraint <em>Relationship Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relationship Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipConstraint
    * @generated
    */
   EClass getRelationshipConstraint();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint <em>Intra Relationship Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Intra Relationship Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint
    * @generated
    */
   EClass getIntraRelationshipConstraint();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint#getRelation <em>Relation</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Relation</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.IntraRelationshipConstraint#getRelation()
    * @see #getIntraRelationshipConstraint()
    * @generated
    */
   EReference getIntraRelationshipConstraint_Relation();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint <em>Inter Relationship Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Inter Relationship Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint
    * @generated
    */
   EClass getInterRelationshipConstraint();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getFirst <em>First</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>First</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getFirst()
    * @see #getInterRelationshipConstraint()
    * @generated
    */
   EReference getInterRelationshipConstraint_First();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getSecond <em>Second</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Second</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.InterRelationshipConstraint#getSecond()
    * @see #getInterRelationshipConstraint()
    * @generated
    */
   EReference getInterRelationshipConstraint_Second();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint <em>Complex Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Complex Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint
    * @generated
    */
   EClass getComplexConstraint();

   /**
    * Returns the meta object for the reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint#getTargets <em>Targets</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference list '<em>Targets</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint#getTargets()
    * @see #getComplexConstraint()
    * @generated
    */
   EReference getComplexConstraint_Targets();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint#getExpression <em>Expression</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Expression</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ComplexConstraint#getExpression()
    * @see #getComplexConstraint()
    * @generated
    */
   EAttribute getComplexConstraint_Expression();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance <em>Data Inheritance</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Data Inheritance</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance
    * @generated
    */
   EClass getDataInheritance();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance#getSuper <em>Super</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Super</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance#getSuper()
    * @see #getDataInheritance()
    * @generated
    */
   EReference getDataInheritance_Super();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance#getSub <em>Sub</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Sub</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.DataInheritance#getSub()
    * @see #getDataInheritance()
    * @generated
    */
   EReference getDataInheritance_Sub();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance <em>Natural Inheritance</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Natural Inheritance</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance
    * @generated
    */
   EClass getNaturalInheritance();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance#getSuper <em>Super</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Super</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance#getSuper()
    * @see #getNaturalInheritance()
    * @generated
    */
   EReference getNaturalInheritance_Super();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance#getSub <em>Sub</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Sub</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NaturalInheritance#getSub()
    * @see #getNaturalInheritance()
    * @generated
    */
   EReference getNaturalInheritance_Sub();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance <em>Compartment Inheritance</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Compartment Inheritance</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance
    * @generated
    */
   EClass getCompartmentInheritance();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance#getSuper <em>Super</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Super</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance#getSuper()
    * @see #getCompartmentInheritance()
    * @generated
    */
   EReference getCompartmentInheritance_Super();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance#getSub <em>Sub</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Sub</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.CompartmentInheritance#getSub()
    * @see #getCompartmentInheritance()
    * @generated
    */
   EReference getCompartmentInheritance_Sub();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance <em>Role Inheritance</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Inheritance</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance
    * @generated
    */
   EClass getRoleInheritance();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSuper <em>Super</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Super</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSuper()
    * @see #getRoleInheritance()
    * @generated
    */
   EReference getRoleInheritance_Super();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSub <em>Sub</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Sub</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleInheritance#getSub()
    * @see #getRoleInheritance()
    * @generated
    */
   EReference getRoleInheritance_Sub();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place <em>Place</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Place</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place
    * @generated
    */
   EClass getPlace();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getLower <em>Lower</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Lower</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getLower()
    * @see #getPlace()
    * @generated
    */
   EAttribute getPlace_Lower();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getUpper <em>Upper</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Upper</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getUpper()
    * @see #getPlace()
    * @generated
    */
   EAttribute getPlace_Upper();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getHolder <em>Holder</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Holder</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Place#getHolder()
    * @see #getPlace()
    * @generated
    */
   EReference getPlace_Holder();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipImplication <em>Relationship Implication</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relationship Implication</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipImplication
    * @generated
    */
   EClass getRelationshipImplication();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipExclusion <em>Relationship Exclusion</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relationship Exclusion</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationshipExclusion
    * @generated
    */
   EClass getRelationshipExclusion();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget <em>Relation Target</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Relation Target</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget
    * @generated
    */
   EClass getRelationTarget();

   /**
    * Returns the meta object for the reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getIncoming <em>Incoming</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference list '<em>Incoming</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getIncoming()
    * @see #getRelationTarget()
    * @generated
    */
   EReference getRelationTarget_Incoming();

   /**
    * Returns the meta object for the reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getOutgoing <em>Outgoing</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference list '<em>Outgoing</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RelationTarget#getOutgoing()
    * @see #getRelationTarget()
    * @generated
    */
   EReference getRelationTarget_Outgoing();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Irreflexive <em>Irreflexive</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Irreflexive</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Irreflexive
    * @generated
    */
   EClass getIrreflexive();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Cyclic <em>Cyclic</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Cyclic</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Cyclic
    * @generated
    */
   EClass getCyclic();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Total <em>Total</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Total</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Total
    * @generated
    */
   EClass getTotal();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Acyclic <em>Acyclic</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Acyclic</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Acyclic
    * @generated
    */
   EClass getAcyclic();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Reflexive <em>Reflexive</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Reflexive</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Reflexive
    * @generated
    */
   EClass getReflexive();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole <em>Abstract Role</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Abstract Role</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole
    * @generated
    */
   EClass getAbstractRole();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup <em>Role Group</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Group</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup
    * @generated
    */
   EClass getRoleGroup();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getLower <em>Lower</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Lower</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getLower()
    * @see #getRoleGroup()
    * @generated
    */
   EAttribute getRoleGroup_Lower();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getUpper <em>Upper</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Upper</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getUpper()
    * @see #getRoleGroup()
    * @generated
    */
   EAttribute getRoleGroup_Upper();

   /**
    * Returns the meta object for the containment reference list '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getElements <em>Elements</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference list '<em>Elements</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroup#getElements()
    * @see #getRoleGroup()
    * @generated
    */
   EReference getRoleGroup_Elements();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleImplication <em>Role Implication</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Implication</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleImplication
    * @generated
    */
   EClass getRoleImplication();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleEquivalence <em>Role Equivalence</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Equivalence</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleEquivalence
    * @generated
    */
   EClass getRoleEquivalence();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleProhibition <em>Role Prohibition</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Prohibition</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleProhibition
    * @generated
    */
   EClass getRoleProhibition();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part <em>Part</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Part</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part
    * @generated
    */
   EClass getPart();

   /**
    * Returns the meta object for the container reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole <em>Whole</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the container reference '<em>Whole</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getWhole()
    * @see #getPart()
    * @generated
    */
   EReference getPart_Whole();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getLower <em>Lower</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Lower</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getLower()
    * @see #getPart()
    * @generated
    */
   EAttribute getPart_Lower();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getUpper <em>Upper</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Upper</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getUpper()
    * @see #getPart()
    * @generated
    */
   EAttribute getPart_Upper();

   /**
    * Returns the meta object for the containment reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getRole <em>Role</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the containment reference '<em>Role</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Part#getRole()
    * @see #getPart()
    * @generated
    */
   EReference getPart_Role();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement <em>Typed Element</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Typed Element</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement
    * @generated
    */
   EClass getTypedElement();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement#getType <em>Type</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Type</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.TypedElement#getType()
    * @see #getTypedElement()
    * @generated
    */
   EReference getTypedElement_Type();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint <em>Parthood Constraint</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Parthood Constraint</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint
    * @generated
    */
   EClass getParthoodConstraint();

   /**
    * Returns the meta object for the attribute '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint#getKind <em>Kind</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the attribute '<em>Kind</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ParthoodConstraint#getKind()
    * @see #getParthoodConstraint()
    * @generated
    */
   EAttribute getParthoodConstraint_Kind();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement <em>Role Group Element</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Role Group Element</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement
    * @generated
    */
   EClass getRoleGroupElement();

   /**
    * Returns the meta object for class '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef <em>Abstract Role Ref</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for class '<em>Abstract Role Ref</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef
    * @generated
    */
   EClass getAbstractRoleRef();

   /**
    * Returns the meta object for the reference '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef#getRef <em>Ref</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for the reference '<em>Ref</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRoleRef#getRef()
    * @see #getAbstractRoleRef()
    * @generated
    */
   EReference getAbstractRoleRef_Ref();

   /**
    * Returns the meta object for enum '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction <em>Direction</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for enum '<em>Direction</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction
    * @generated
    */
   EEnum getDirection();

   /**
    * Returns the meta object for enum '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood <em>Parthood</em>}'.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the meta object for enum '<em>Parthood</em>'.
    * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood
    * @generated
    */
   EEnum getParthood();

   /**
    * Returns the factory that creates the instances of the model.
    * <!-- begin-user-doc -->
    * <!-- end-user-doc -->
    * @return the factory that creates the instances of the model.
    * @generated
    */
   CromFactory getCromFactory();

   /**
    * <!-- begin-user-doc -->
    * Defines literals for the meta objects that represent
    * <ul>
    *   <li>each class,</li>
    *   <li>each feature of each class,</li>
    *   <li>each operation of each class,</li>
    *   <li>each enum,</li>
    *   <li>and each data type</li>
    * </ul>
    * <!-- end-user-doc -->
    * @generated
    */
   interface Literals {
      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable <em>Identifiable</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Identifiable
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIdentifiable()
       * @generated
       */
      EClass IDENTIFIABLE = eINSTANCE.getIdentifiable();

      /**
       * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute IDENTIFIABLE__ID = eINSTANCE.getIdentifiable_Id();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement <em>Named Element</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.NamedElement
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNamedElement()
       * @generated
       */
      EClass NAMED_ELEMENT = eINSTANCE.getNamedElement();

      /**
       * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute NAMED_ELEMENT__NAME = eINSTANCE.getNamedElement_Name();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement <em>Model Element</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.ModelElement
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getModelElement()
       * @generated
       */
      EClass MODEL_ELEMENT = eINSTANCE.getModelElement();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl <em>Model</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ModelImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getModel()
       * @generated
       */
      EClass MODEL = eINSTANCE.getModel();

      /**
       * The meta object literal for the '<em><b>Elements</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference MODEL__ELEMENTS = eINSTANCE.getModel_Elements();

      /**
       * The meta object literal for the '<em><b>Relations</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference MODEL__RELATIONS = eINSTANCE.getModel_Relations();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RigidTypeImpl <em>Rigid Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RigidTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRigidType()
       * @generated
       */
      EClass RIGID_TYPE = eINSTANCE.getRigidType();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.GroupImpl <em>Group</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.GroupImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getGroup()
       * @generated
       */
      EClass GROUP = eINSTANCE.getGroup();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationImpl <em>Relation</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelation()
       * @generated
       */
      EClass RELATION = eINSTANCE.getRelation();

      /**
       * The meta object literal for the '<em><b>Get Source</b></em>' operation.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EOperation RELATION___GET_SOURCE = eINSTANCE.getRelation__GetSource();

      /**
       * The meta object literal for the '<em><b>Get Target</b></em>' operation.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EOperation RELATION___GET_TARGET = eINSTANCE.getRelation__GetTarget();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParameterImpl <em>Parameter</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParameterImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParameter()
       * @generated
       */
      EClass PARAMETER = eINSTANCE.getParameter();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl <em>Operation</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.OperationImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getOperation()
       * @generated
       */
      EClass OPERATION = eINSTANCE.getOperation();

      /**
       * The meta object literal for the '<em><b>Params</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference OPERATION__PARAMS = eINSTANCE.getOperation_Params();

      /**
       * The meta object literal for the '<em><b>Operation</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute OPERATION__OPERATION = eINSTANCE.getOperation_Operation();

      /**
       * The meta object literal for the '<em><b>Owner</b></em>' container reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference OPERATION__OWNER = eINSTANCE.getOperation_Owner();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AttributeImpl <em>Attribute</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AttributeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAttribute()
       * @generated
       */
      EClass ATTRIBUTE = eINSTANCE.getAttribute();

      /**
       * The meta object literal for the '<em><b>Owner</b></em>' container reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ATTRIBUTE__OWNER = eINSTANCE.getAttribute_Owner();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl <em>Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getType()
       * @generated
       */
      EClass TYPE = eINSTANCE.getType();

      /**
       * The meta object literal for the '<em><b>Attributes</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference TYPE__ATTRIBUTES = eINSTANCE.getType_Attributes();

      /**
       * The meta object literal for the '<em><b>Operations</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference TYPE__OPERATIONS = eINSTANCE.getType_Operations();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl <em>Data Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDataType()
       * @generated
       */
      EClass DATA_TYPE = eINSTANCE.getDataType();

      /**
       * The meta object literal for the '<em><b>Serializable</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute DATA_TYPE__SERIALIZABLE = eINSTANCE.getDataType_Serializable();

      /**
       * The meta object literal for the '<em><b>Tr extends</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference DATA_TYPE__TR_EXTENDS = eINSTANCE.getDataType_Tr_extends();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalTypeImpl <em>Natural Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNaturalType()
       * @generated
       */
      EClass NATURAL_TYPE = eINSTANCE.getNaturalType();

      /**
       * The meta object literal for the '<em><b>Tr extends</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference NATURAL_TYPE__TR_EXTENDS = eINSTANCE.getNaturalType_Tr_extends();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl <em>Compartment Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCompartmentType()
       * @generated
       */
      EClass COMPARTMENT_TYPE = eINSTANCE.getCompartmentType();

      /**
       * The meta object literal for the '<em><b>Parts</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__PARTS = eINSTANCE.getCompartmentType_Parts();

      /**
       * The meta object literal for the '<em><b>Relationships</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__RELATIONSHIPS = eINSTANCE.getCompartmentType_Relationships();

      /**
       * The meta object literal for the '<em><b>Constraints</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__CONSTRAINTS = eINSTANCE.getCompartmentType_Constraints();

      /**
       * The meta object literal for the '<em><b>Tr extends</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__TR_EXTENDS = eINSTANCE.getCompartmentType_Tr_extends();

      /**
       * The meta object literal for the '<em><b>Contains</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__CONTAINS = eINSTANCE.getCompartmentType_Contains();

      /**
       * The meta object literal for the '<em><b>Fulfillments</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_TYPE__FULFILLMENTS = eINSTANCE.getCompartmentType_Fulfillments();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AntiRigidTypeImpl <em>Anti Rigid Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AntiRigidTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAntiRigidType()
       * @generated
       */
      EClass ANTI_RIGID_TYPE = eINSTANCE.getAntiRigidType();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleTypeImpl <em>Role Type</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleTypeImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleType()
       * @generated
       */
      EClass ROLE_TYPE = eINSTANCE.getRoleType();

      /**
       * The meta object literal for the '<em><b>Tr extends</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_TYPE__TR_EXTENDS = eINSTANCE.getRoleType_Tr_extends();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImpl <em>Relationship</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationship()
       * @generated
       */
      EClass RELATIONSHIP = eINSTANCE.getRelationship();

      /**
       * The meta object literal for the '<em><b>First</b></em>' containment reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference RELATIONSHIP__FIRST = eINSTANCE.getRelationship_First();

      /**
       * The meta object literal for the '<em><b>Second</b></em>' containment reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference RELATIONSHIP__SECOND = eINSTANCE.getRelationship_Second();

      /**
       * The meta object literal for the '<em><b>Direction</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute RELATIONSHIP__DIRECTION = eINSTANCE.getRelationship_Direction();

      /**
       * The meta object literal for the '<em><b>Tr constraints</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference RELATIONSHIP__TR_CONSTRAINTS = eINSTANCE.getRelationship_Tr_constraints();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl <em>Fulfillment</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.FulfillmentImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getFulfillment()
       * @generated
       */
      EClass FULFILLMENT = eINSTANCE.getFulfillment();

      /**
       * The meta object literal for the '<em><b>Filled</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference FULFILLMENT__FILLED = eINSTANCE.getFulfillment_Filled();

      /**
       * The meta object literal for the '<em><b>Filler</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference FULFILLMENT__FILLER = eINSTANCE.getFulfillment_Filler();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InheritanceImpl <em>Inheritance</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InheritanceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getInheritance()
       * @generated
       */
      EClass INHERITANCE = eINSTANCE.getInheritance();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ConstraintImpl <em>Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getConstraint()
       * @generated
       */
      EClass CONSTRAINT = eINSTANCE.getConstraint();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl <em>Role Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleConstraint()
       * @generated
       */
      EClass ROLE_CONSTRAINT = eINSTANCE.getRoleConstraint();

      /**
       * The meta object literal for the '<em><b>First</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_CONSTRAINT__FIRST = eINSTANCE.getRoleConstraint_First();

      /**
       * The meta object literal for the '<em><b>Second</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_CONSTRAINT__SECOND = eINSTANCE.getRoleConstraint_Second();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipConstraintImpl <em>Relationship Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipConstraint()
       * @generated
       */
      EClass RELATIONSHIP_CONSTRAINT = eINSTANCE.getRelationshipConstraint();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IntraRelationshipConstraintImpl <em>Intra Relationship Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IntraRelationshipConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIntraRelationshipConstraint()
       * @generated
       */
      EClass INTRA_RELATIONSHIP_CONSTRAINT = eINSTANCE.getIntraRelationshipConstraint();

      /**
       * The meta object literal for the '<em><b>Relation</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference INTRA_RELATIONSHIP_CONSTRAINT__RELATION = eINSTANCE.getIntraRelationshipConstraint_Relation();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl <em>Inter Relationship Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.InterRelationshipConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getInterRelationshipConstraint()
       * @generated
       */
      EClass INTER_RELATIONSHIP_CONSTRAINT = eINSTANCE.getInterRelationshipConstraint();

      /**
       * The meta object literal for the '<em><b>First</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference INTER_RELATIONSHIP_CONSTRAINT__FIRST = eINSTANCE.getInterRelationshipConstraint_First();

      /**
       * The meta object literal for the '<em><b>Second</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference INTER_RELATIONSHIP_CONSTRAINT__SECOND = eINSTANCE.getInterRelationshipConstraint_Second();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl <em>Complex Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ComplexConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getComplexConstraint()
       * @generated
       */
      EClass COMPLEX_CONSTRAINT = eINSTANCE.getComplexConstraint();

      /**
       * The meta object literal for the '<em><b>Targets</b></em>' reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPLEX_CONSTRAINT__TARGETS = eINSTANCE.getComplexConstraint_Targets();

      /**
       * The meta object literal for the '<em><b>Expression</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute COMPLEX_CONSTRAINT__EXPRESSION = eINSTANCE.getComplexConstraint_Expression();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataInheritanceImpl <em>Data Inheritance</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.DataInheritanceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDataInheritance()
       * @generated
       */
      EClass DATA_INHERITANCE = eINSTANCE.getDataInheritance();

      /**
       * The meta object literal for the '<em><b>Super</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference DATA_INHERITANCE__SUPER = eINSTANCE.getDataInheritance_Super();

      /**
       * The meta object literal for the '<em><b>Sub</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference DATA_INHERITANCE__SUB = eINSTANCE.getDataInheritance_Sub();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalInheritanceImpl <em>Natural Inheritance</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.NaturalInheritanceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getNaturalInheritance()
       * @generated
       */
      EClass NATURAL_INHERITANCE = eINSTANCE.getNaturalInheritance();

      /**
       * The meta object literal for the '<em><b>Super</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference NATURAL_INHERITANCE__SUPER = eINSTANCE.getNaturalInheritance_Super();

      /**
       * The meta object literal for the '<em><b>Sub</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference NATURAL_INHERITANCE__SUB = eINSTANCE.getNaturalInheritance_Sub();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentInheritanceImpl <em>Compartment Inheritance</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CompartmentInheritanceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCompartmentInheritance()
       * @generated
       */
      EClass COMPARTMENT_INHERITANCE = eINSTANCE.getCompartmentInheritance();

      /**
       * The meta object literal for the '<em><b>Super</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_INHERITANCE__SUPER = eINSTANCE.getCompartmentInheritance_Super();

      /**
       * The meta object literal for the '<em><b>Sub</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference COMPARTMENT_INHERITANCE__SUB = eINSTANCE.getCompartmentInheritance_Sub();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl <em>Role Inheritance</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleInheritanceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleInheritance()
       * @generated
       */
      EClass ROLE_INHERITANCE = eINSTANCE.getRoleInheritance();

      /**
       * The meta object literal for the '<em><b>Super</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_INHERITANCE__SUPER = eINSTANCE.getRoleInheritance_Super();

      /**
       * The meta object literal for the '<em><b>Sub</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_INHERITANCE__SUB = eINSTANCE.getRoleInheritance_Sub();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PlaceImpl <em>Place</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PlaceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getPlace()
       * @generated
       */
      EClass PLACE = eINSTANCE.getPlace();

      /**
       * The meta object literal for the '<em><b>Lower</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute PLACE__LOWER = eINSTANCE.getPlace_Lower();

      /**
       * The meta object literal for the '<em><b>Upper</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute PLACE__UPPER = eINSTANCE.getPlace_Upper();

      /**
       * The meta object literal for the '<em><b>Holder</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference PLACE__HOLDER = eINSTANCE.getPlace_Holder();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImplicationImpl <em>Relationship Implication</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipImplicationImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipImplication()
       * @generated
       */
      EClass RELATIONSHIP_IMPLICATION = eINSTANCE.getRelationshipImplication();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipExclusionImpl <em>Relationship Exclusion</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationshipExclusionImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationshipExclusion()
       * @generated
       */
      EClass RELATIONSHIP_EXCLUSION = eINSTANCE.getRelationshipExclusion();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationTargetImpl <em>Relation Target</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RelationTargetImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRelationTarget()
       * @generated
       */
      EClass RELATION_TARGET = eINSTANCE.getRelationTarget();

      /**
       * The meta object literal for the '<em><b>Incoming</b></em>' reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference RELATION_TARGET__INCOMING = eINSTANCE.getRelationTarget_Incoming();

      /**
       * The meta object literal for the '<em><b>Outgoing</b></em>' reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference RELATION_TARGET__OUTGOING = eINSTANCE.getRelationTarget_Outgoing();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IrreflexiveImpl <em>Irreflexive</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.IrreflexiveImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getIrreflexive()
       * @generated
       */
      EClass IRREFLEXIVE = eINSTANCE.getIrreflexive();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CyclicImpl <em>Cyclic</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CyclicImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getCyclic()
       * @generated
       */
      EClass CYCLIC = eINSTANCE.getCyclic();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TotalImpl <em>Total</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TotalImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getTotal()
       * @generated
       */
      EClass TOTAL = eINSTANCE.getTotal();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AcyclicImpl <em>Acyclic</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AcyclicImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAcyclic()
       * @generated
       */
      EClass ACYCLIC = eINSTANCE.getAcyclic();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ReflexiveImpl <em>Reflexive</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ReflexiveImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getReflexive()
       * @generated
       */
      EClass REFLEXIVE = eINSTANCE.getReflexive();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole <em>Abstract Role</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.AbstractRole
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAbstractRole()
       * @generated
       */
      EClass ABSTRACT_ROLE = eINSTANCE.getAbstractRole();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleGroupImpl <em>Role Group</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleGroupImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleGroup()
       * @generated
       */
      EClass ROLE_GROUP = eINSTANCE.getRoleGroup();

      /**
       * The meta object literal for the '<em><b>Lower</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute ROLE_GROUP__LOWER = eINSTANCE.getRoleGroup_Lower();

      /**
       * The meta object literal for the '<em><b>Upper</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute ROLE_GROUP__UPPER = eINSTANCE.getRoleGroup_Upper();

      /**
       * The meta object literal for the '<em><b>Elements</b></em>' containment reference list feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ROLE_GROUP__ELEMENTS = eINSTANCE.getRoleGroup_Elements();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleImplicationImpl <em>Role Implication</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleImplicationImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleImplication()
       * @generated
       */
      EClass ROLE_IMPLICATION = eINSTANCE.getRoleImplication();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleEquivalenceImpl <em>Role Equivalence</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleEquivalenceImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleEquivalence()
       * @generated
       */
      EClass ROLE_EQUIVALENCE = eINSTANCE.getRoleEquivalence();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleProhibitionImpl <em>Role Prohibition</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.RoleProhibitionImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleProhibition()
       * @generated
       */
      EClass ROLE_PROHIBITION = eINSTANCE.getRoleProhibition();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl <em>Part</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.PartImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getPart()
       * @generated
       */
      EClass PART = eINSTANCE.getPart();

      /**
       * The meta object literal for the '<em><b>Whole</b></em>' container reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference PART__WHOLE = eINSTANCE.getPart_Whole();

      /**
       * The meta object literal for the '<em><b>Lower</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute PART__LOWER = eINSTANCE.getPart_Lower();

      /**
       * The meta object literal for the '<em><b>Upper</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute PART__UPPER = eINSTANCE.getPart_Upper();

      /**
       * The meta object literal for the '<em><b>Role</b></em>' containment reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference PART__ROLE = eINSTANCE.getPart_Role();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypedElementImpl <em>Typed Element</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.TypedElementImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getTypedElement()
       * @generated
       */
      EClass TYPED_ELEMENT = eINSTANCE.getTypedElement();

      /**
       * The meta object literal for the '<em><b>Type</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference TYPED_ELEMENT__TYPE = eINSTANCE.getTypedElement_Type();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParthoodConstraintImpl <em>Parthood Constraint</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.ParthoodConstraintImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParthoodConstraint()
       * @generated
       */
      EClass PARTHOOD_CONSTRAINT = eINSTANCE.getParthoodConstraint();

      /**
       * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EAttribute PARTHOOD_CONSTRAINT__KIND = eINSTANCE.getParthoodConstraint_Kind();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement <em>Role Group Element</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.RoleGroupElement
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getRoleGroupElement()
       * @generated
       */
      EClass ROLE_GROUP_ELEMENT = eINSTANCE.getRoleGroupElement();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AbstractRoleRefImpl <em>Abstract Role Ref</em>}' class.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.AbstractRoleRefImpl
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getAbstractRoleRef()
       * @generated
       */
      EClass ABSTRACT_ROLE_REF = eINSTANCE.getAbstractRoleRef();

      /**
       * The meta object literal for the '<em><b>Ref</b></em>' reference feature.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @generated
       */
      EReference ABSTRACT_ROLE_REF__REF = eINSTANCE.getAbstractRoleRef_Ref();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction <em>Direction</em>}' enum.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Direction
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getDirection()
       * @generated
       */
      EEnum DIRECTION = eINSTANCE.getDirection();

      /**
       * The meta object literal for the '{@link de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood <em>Parthood</em>}' enum.
       * <!-- begin-user-doc -->
       * <!-- end-user-doc -->
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.Parthood
       * @see de.tu_dresden.inf.st.crom.metamodel.l1_composed_id.impl.CromPackageImpl#getParthood()
       * @generated
       */
      EEnum PARTHOOD = eINSTANCE.getParthood();

   }

} //CromPackage
