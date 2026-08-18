/**
 */
package org.nasdanika.models.governance.ai;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.nasdanika.models.governance.GovernancePackage;

import org.nasdanika.models.nxcore.NxcorePackage;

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
 * @see org.nasdanika.models.governance.ai.AiFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel featureDelegation='Dynamic' complianceLevel='21.0' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.models.governance'"
 *        annotation="http://www.eclipse.org/emf/2011/Xcore Ecore='http://www.eclipse.org/emf/2002/Ecore' GenModel='http://www.eclipse.org/emf/2002/GenModel' Nasdanika='urn:org.nasdanika'"
 * @generated
 */
public interface AiPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "ai";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://ai.models.nasdanika.org";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.models.governance.ai";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	AiPackage eINSTANCE = org.nasdanika.models.governance.ai.impl.AiPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.AISystemImpl <em>AI System</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.AISystemImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAISystem()
	 * @generated
	 */
	int AI_SYSTEM = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__ID = GovernancePackage.GOVERNED__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DOCUMENTATION = GovernancePackage.GOVERNED__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DOC_REF = GovernancePackage.GOVERNED__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DOC_FORMAT = GovernancePackage.GOVERNED__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DOC_CONTENTS = GovernancePackage.GOVERNED__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DOC_SECTIONS = GovernancePackage.GOVERNED__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__MARKERS = GovernancePackage.GOVERNED__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__ICON = GovernancePackage.GOVERNED__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__URIS = GovernancePackage.GOVERNED__URIS;

	/**
	 * The feature id for the '<em><b>Control Applications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__CONTROL_APPLICATIONS = GovernancePackage.GOVERNED__CONTROL_APPLICATIONS;

	/**
	 * The feature id for the '<em><b>Risks</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__RISKS = GovernancePackage.GOVERNED__RISKS;

	/**
	 * The feature id for the '<em><b>Waivers</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__WAIVERS = GovernancePackage.GOVERNED__WAIVERS;

	/**
	 * The feature id for the '<em><b>Intended Use</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__INTENDED_USE = GovernancePackage.GOVERNED_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Prohibited Uses</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__PROHIBITED_USES = GovernancePackage.GOVERNED_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Risk Tier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__RISK_TIER = GovernancePackage.GOVERNED_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Actor Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__ACTOR_ROLE = GovernancePackage.GOVERNED_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>General Purpose</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__GENERAL_PURPOSE = GovernancePackage.GOVERNED_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Models</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__MODELS = GovernancePackage.GOVERNED_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Datasets</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM__DATASETS = GovernancePackage.GOVERNED_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>AI System</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM_FEATURE_COUNT = GovernancePackage.GOVERNED_FEATURE_COUNT + 7;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.GOVERNED___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM___GET_REFERRERS__EREFERENCE = GovernancePackage.GOVERNED___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>AI System</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_SYSTEM_OPERATION_COUNT = GovernancePackage.GOVERNED_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl <em>Model Asset</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.ModelAssetImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getModelAsset()
	 * @generated
	 */
	int MODEL_ASSET = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__ID = GovernancePackage.GOVERNED__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__DOCUMENTATION = GovernancePackage.GOVERNED__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__DOC_REF = GovernancePackage.GOVERNED__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__DOC_FORMAT = GovernancePackage.GOVERNED__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__DOC_CONTENTS = GovernancePackage.GOVERNED__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__DOC_SECTIONS = GovernancePackage.GOVERNED__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__MARKERS = GovernancePackage.GOVERNED__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__ICON = GovernancePackage.GOVERNED__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__URIS = GovernancePackage.GOVERNED__URIS;

	/**
	 * The feature id for the '<em><b>Control Applications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__CONTROL_APPLICATIONS = GovernancePackage.GOVERNED__CONTROL_APPLICATIONS;

	/**
	 * The feature id for the '<em><b>Risks</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__RISKS = GovernancePackage.GOVERNED__RISKS;

	/**
	 * The feature id for the '<em><b>Waivers</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__WAIVERS = GovernancePackage.GOVERNED__WAIVERS;

	/**
	 * The feature id for the '<em><b>Provider</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__PROVIDER = GovernancePackage.GOVERNED_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__VERSION = GovernancePackage.GOVERNED_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Modality</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__MODALITY = GovernancePackage.GOVERNED_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Open Weights</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET__OPEN_WEIGHTS = GovernancePackage.GOVERNED_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Model Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET_FEATURE_COUNT = GovernancePackage.GOVERNED_FEATURE_COUNT + 4;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.GOVERNED___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET___GET_REFERRERS__EREFERENCE = GovernancePackage.GOVERNED___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Model Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ASSET_OPERATION_COUNT = GovernancePackage.GOVERNED_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.DatasetAssetImpl <em>Dataset Asset</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.DatasetAssetImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getDatasetAsset()
	 * @generated
	 */
	int DATASET_ASSET = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__ID = GovernancePackage.GOVERNED__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__DOCUMENTATION = GovernancePackage.GOVERNED__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__DOC_REF = GovernancePackage.GOVERNED__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__DOC_FORMAT = GovernancePackage.GOVERNED__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__DOC_CONTENTS = GovernancePackage.GOVERNED__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__DOC_SECTIONS = GovernancePackage.GOVERNED__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__MARKERS = GovernancePackage.GOVERNED__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__ICON = GovernancePackage.GOVERNED__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__URIS = GovernancePackage.GOVERNED__URIS;

	/**
	 * The feature id for the '<em><b>Control Applications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__CONTROL_APPLICATIONS = GovernancePackage.GOVERNED__CONTROL_APPLICATIONS;

	/**
	 * The feature id for the '<em><b>Risks</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__RISKS = GovernancePackage.GOVERNED__RISKS;

	/**
	 * The feature id for the '<em><b>Waivers</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__WAIVERS = GovernancePackage.GOVERNED__WAIVERS;

	/**
	 * The feature id for the '<em><b>Provenance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__PROVENANCE = GovernancePackage.GOVERNED_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Personal Data</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__PERSONAL_DATA = GovernancePackage.GOVERNED_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>License</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET__LICENSE = GovernancePackage.GOVERNED_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Dataset Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET_FEATURE_COUNT = GovernancePackage.GOVERNED_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.GOVERNED___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET___GET_REFERRERS__EREFERENCE = GovernancePackage.GOVERNED___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Dataset Asset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATASET_ASSET_OPERATION_COUNT = GovernancePackage.GOVERNED_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.AIRiskImpl <em>AI Risk</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.AIRiskImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAIRisk()
	 * @generated
	 */
	int AI_RISK = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__ID = GovernancePackage.RISK__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__DOCUMENTATION = GovernancePackage.RISK__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__DOC_REF = GovernancePackage.RISK__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__DOC_FORMAT = GovernancePackage.RISK__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__DOC_CONTENTS = GovernancePackage.RISK__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__DOC_SECTIONS = GovernancePackage.RISK__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__MARKERS = GovernancePackage.RISK__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__ICON = GovernancePackage.RISK__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__URIS = GovernancePackage.RISK__URIS;

	/**
	 * The feature id for the '<em><b>Category</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__CATEGORY = GovernancePackage.RISK__CATEGORY;

	/**
	 * The feature id for the '<em><b>Inherent Likelihood</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__INHERENT_LIKELIHOOD = GovernancePackage.RISK__INHERENT_LIKELIHOOD;

	/**
	 * The feature id for the '<em><b>Inherent Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__INHERENT_IMPACT = GovernancePackage.RISK__INHERENT_IMPACT;

	/**
	 * The feature id for the '<em><b>Residual Likelihood</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__RESIDUAL_LIKELIHOOD = GovernancePackage.RISK__RESIDUAL_LIKELIHOOD;

	/**
	 * The feature id for the '<em><b>Residual Impact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__RESIDUAL_IMPACT = GovernancePackage.RISK__RESIDUAL_IMPACT;

	/**
	 * The feature id for the '<em><b>Treatment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__TREATMENT = GovernancePackage.RISK__TREATMENT;

	/**
	 * The feature id for the '<em><b>Mitigations</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__MITIGATIONS = GovernancePackage.RISK__MITIGATIONS;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__SUBJECT = GovernancePackage.RISK__SUBJECT;

	/**
	 * The feature id for the '<em><b>Ai Category</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK__AI_CATEGORY = GovernancePackage.RISK_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>AI Risk</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK_FEATURE_COUNT = GovernancePackage.RISK_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.RISK___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK___GET_REFERRERS__EREFERENCE = GovernancePackage.RISK___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>AI Risk</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AI_RISK_OPERATION_COUNT = GovernancePackage.RISK_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl <em>Impact Assessment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getImpactAssessment()
	 * @generated
	 */
	int IMPACT_ASSESSMENT = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__ID = GovernancePackage.ASSESSMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DOCUMENTATION = GovernancePackage.ASSESSMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DOC_REF = GovernancePackage.ASSESSMENT__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DOC_FORMAT = GovernancePackage.ASSESSMENT__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DOC_CONTENTS = GovernancePackage.ASSESSMENT__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DOC_SECTIONS = GovernancePackage.ASSESSMENT__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__MARKERS = GovernancePackage.ASSESSMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__ICON = GovernancePackage.ASSESSMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__URIS = GovernancePackage.ASSESSMENT__URIS;

	/**
	 * The feature id for the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__DURATION = GovernancePackage.ASSESSMENT__DURATION;

	/**
	 * The feature id for the '<em><b>Start</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__START = GovernancePackage.ASSESSMENT__START;

	/**
	 * The feature id for the '<em><b>End</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__END = GovernancePackage.ASSESSMENT__END;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__ROLES = GovernancePackage.ASSESSMENT__ROLES;

	/**
	 * The feature id for the '<em><b>Scope</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__SCOPE = GovernancePackage.ASSESSMENT__SCOPE;

	/**
	 * The feature id for the '<em><b>Findings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__FINDINGS = GovernancePackage.ASSESSMENT__FINDINGS;

	/**
	 * The feature id for the '<em><b>Evidence</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__EVIDENCE = GovernancePackage.ASSESSMENT__EVIDENCE;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__KIND = GovernancePackage.ASSESSMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Stakeholders</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT__STAKEHOLDERS = GovernancePackage.ASSESSMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Impact Assessment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT_FEATURE_COUNT = GovernancePackage.ASSESSMENT_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.ASSESSMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT___GET_REFERRERS__EREFERENCE = GovernancePackage.ASSESSMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Impact Assessment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPACT_ASSESSMENT_OPERATION_COUNT = GovernancePackage.ASSESSMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.HumanOversightControlImpl <em>Human Oversight Control</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.HumanOversightControlImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getHumanOversightControl()
	 * @generated
	 */
	int HUMAN_OVERSIGHT_CONTROL = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__ID = GovernancePackage.CONTROL__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__DOCUMENTATION = GovernancePackage.CONTROL__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__DOC_REF = GovernancePackage.CONTROL__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__DOC_FORMAT = GovernancePackage.CONTROL__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__DOC_CONTENTS = GovernancePackage.CONTROL__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__DOC_SECTIONS = GovernancePackage.CONTROL__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__MARKERS = GovernancePackage.CONTROL__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__ICON = GovernancePackage.CONTROL__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__URIS = GovernancePackage.CONTROL__URIS;

	/**
	 * The feature id for the '<em><b>Nature</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__NATURE = GovernancePackage.CONTROL__NATURE;

	/**
	 * The feature id for the '<em><b>Automation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__AUTOMATION = GovernancePackage.CONTROL__AUTOMATION;

	/**
	 * The feature id for the '<em><b>Satisfies</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__SATISFIES = GovernancePackage.CONTROL__SATISFIES;

	/**
	 * The feature id for the '<em><b>Mitigates</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__MITIGATES = GovernancePackage.CONTROL__MITIGATES;

	/**
	 * The feature id for the '<em><b>Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL__MODE = GovernancePackage.CONTROL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Human Oversight Control</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL_FEATURE_COUNT = GovernancePackage.CONTROL_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.CONTROL___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL___GET_REFERRERS__EREFERENCE = GovernancePackage.CONTROL___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Human Oversight Control</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HUMAN_OVERSIGHT_CONTROL_OPERATION_COUNT = GovernancePackage.CONTROL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.ModelCardImpl <em>Model Card</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.ModelCardImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getModelCard()
	 * @generated
	 */
	int MODEL_CARD = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__ID = GovernancePackage.EVIDENCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DOCUMENTATION = GovernancePackage.EVIDENCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DOC_REF = GovernancePackage.EVIDENCE__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DOC_FORMAT = GovernancePackage.EVIDENCE__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DOC_CONTENTS = GovernancePackage.EVIDENCE__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DOC_SECTIONS = GovernancePackage.EVIDENCE__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__MARKERS = GovernancePackage.EVIDENCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__ICON = GovernancePackage.EVIDENCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__URIS = GovernancePackage.EVIDENCE__URIS;

	/**
	 * The feature id for the '<em><b>Base</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__BASE = GovernancePackage.EVIDENCE__BASE;

	/**
	 * The feature id for the '<em><b>Instant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__INSTANT = GovernancePackage.EVIDENCE__INSTANT;

	/**
	 * The feature id for the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__DURATION = GovernancePackage.EVIDENCE__DURATION;

	/**
	 * The feature id for the '<em><b>Lower Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__LOWER_BOUNDS = GovernancePackage.EVIDENCE__LOWER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Upper Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__UPPER_BOUNDS = GovernancePackage.EVIDENCE__UPPER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__LOCATION = GovernancePackage.EVIDENCE__LOCATION;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__SOURCE = GovernancePackage.EVIDENCE__SOURCE;

	/**
	 * The feature id for the '<em><b>Automated</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__AUTOMATED = GovernancePackage.EVIDENCE__AUTOMATED;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD__FORMAT = GovernancePackage.EVIDENCE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Model Card</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD_FEATURE_COUNT = GovernancePackage.EVIDENCE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.EVIDENCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD___GET_REFERRERS__EREFERENCE = GovernancePackage.EVIDENCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Model Card</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_CARD_OPERATION_COUNT = GovernancePackage.EVIDENCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl <em>Evaluation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.EvaluationImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getEvaluation()
	 * @generated
	 */
	int EVALUATION = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__ID = GovernancePackage.EVIDENCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DOCUMENTATION = GovernancePackage.EVIDENCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DOC_REF = GovernancePackage.EVIDENCE__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DOC_FORMAT = GovernancePackage.EVIDENCE__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DOC_CONTENTS = GovernancePackage.EVIDENCE__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DOC_SECTIONS = GovernancePackage.EVIDENCE__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__MARKERS = GovernancePackage.EVIDENCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__ICON = GovernancePackage.EVIDENCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__URIS = GovernancePackage.EVIDENCE__URIS;

	/**
	 * The feature id for the '<em><b>Base</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__BASE = GovernancePackage.EVIDENCE__BASE;

	/**
	 * The feature id for the '<em><b>Instant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__INSTANT = GovernancePackage.EVIDENCE__INSTANT;

	/**
	 * The feature id for the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__DURATION = GovernancePackage.EVIDENCE__DURATION;

	/**
	 * The feature id for the '<em><b>Lower Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__LOWER_BOUNDS = GovernancePackage.EVIDENCE__LOWER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Upper Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__UPPER_BOUNDS = GovernancePackage.EVIDENCE__UPPER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__LOCATION = GovernancePackage.EVIDENCE__LOCATION;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__SOURCE = GovernancePackage.EVIDENCE__SOURCE;

	/**
	 * The feature id for the '<em><b>Automated</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__AUTOMATED = GovernancePackage.EVIDENCE__AUTOMATED;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__KIND = GovernancePackage.EVIDENCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__METRIC = GovernancePackage.EVIDENCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Score</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__SCORE = GovernancePackage.EVIDENCE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__THRESHOLD = GovernancePackage.EVIDENCE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Passed</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION__PASSED = GovernancePackage.EVIDENCE_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Evaluation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_FEATURE_COUNT = GovernancePackage.EVIDENCE_FEATURE_COUNT + 5;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.EVIDENCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION___GET_REFERRERS__EREFERENCE = GovernancePackage.EVIDENCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Evaluation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_OPERATION_COUNT = GovernancePackage.EVIDENCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl <em>Telemetry Evidence</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getTelemetryEvidence()
	 * @generated
	 */
	int TELEMETRY_EVIDENCE = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__ID = GovernancePackage.EVIDENCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DOCUMENTATION = GovernancePackage.EVIDENCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DOC_REF = GovernancePackage.EVIDENCE__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DOC_FORMAT = GovernancePackage.EVIDENCE__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DOC_CONTENTS = GovernancePackage.EVIDENCE__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DOC_SECTIONS = GovernancePackage.EVIDENCE__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__MARKERS = GovernancePackage.EVIDENCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__ICON = GovernancePackage.EVIDENCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__URIS = GovernancePackage.EVIDENCE__URIS;

	/**
	 * The feature id for the '<em><b>Base</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__BASE = GovernancePackage.EVIDENCE__BASE;

	/**
	 * The feature id for the '<em><b>Instant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__INSTANT = GovernancePackage.EVIDENCE__INSTANT;

	/**
	 * The feature id for the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__DURATION = GovernancePackage.EVIDENCE__DURATION;

	/**
	 * The feature id for the '<em><b>Lower Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__LOWER_BOUNDS = GovernancePackage.EVIDENCE__LOWER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Upper Bounds</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__UPPER_BOUNDS = GovernancePackage.EVIDENCE__UPPER_BOUNDS;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__LOCATION = GovernancePackage.EVIDENCE__LOCATION;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__SOURCE = GovernancePackage.EVIDENCE__SOURCE;

	/**
	 * The feature id for the '<em><b>Automated</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__AUTOMATED = GovernancePackage.EVIDENCE__AUTOMATED;

	/**
	 * The feature id for the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__METRIC = GovernancePackage.EVIDENCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Query</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__QUERY = GovernancePackage.EVIDENCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE__THRESHOLD = GovernancePackage.EVIDENCE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Telemetry Evidence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE_FEATURE_COUNT = GovernancePackage.EVIDENCE_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE___COLLECT__OBJECT_EREFERENCE_ELIST = GovernancePackage.EVIDENCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE___GET_REFERRERS__EREFERENCE = GovernancePackage.EVIDENCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Telemetry Evidence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TELEMETRY_EVIDENCE_OPERATION_COUNT = GovernancePackage.EVIDENCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.impl.IncidentImpl <em>Incident</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.impl.IncidentImpl
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getIncident()
	 * @generated
	 */
	int INCIDENT = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__ID = NxcorePackage.MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__DOCUMENTATION = NxcorePackage.MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__DOC_REF = NxcorePackage.MODEL_ELEMENT__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__DOC_FORMAT = NxcorePackage.MODEL_ELEMENT__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__DOC_CONTENTS = NxcorePackage.MODEL_ELEMENT__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__DOC_SECTIONS = NxcorePackage.MODEL_ELEMENT__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__MARKERS = NxcorePackage.MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__ICON = NxcorePackage.MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__URIS = NxcorePackage.MODEL_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Occurred</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__OCCURRED = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Severity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__SEVERITY = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__STATUS = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>System</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__SYSTEM = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Reportable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__REPORTABLE = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Corrective Actions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT__CORRECTIVE_ACTIONS = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Incident</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT_FEATURE_COUNT = NxcorePackage.MODEL_ELEMENT_FEATURE_COUNT + 6;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT___COLLECT__OBJECT_EREFERENCE_ELIST = NxcorePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT___GET_REFERRERS__EREFERENCE = NxcorePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Incident</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INCIDENT_OPERATION_COUNT = NxcorePackage.MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.AiActRiskTier <em>Act Risk Tier</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.AiActRiskTier
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiActRiskTier()
	 * @generated
	 */
	int AI_ACT_RISK_TIER = 10;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.AiActActorRole <em>Act Actor Role</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.AiActActorRole
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiActActorRole()
	 * @generated
	 */
	int AI_ACT_ACTOR_ROLE = 11;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.AiRiskCategory <em>Risk Category</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.AiRiskCategory
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiRiskCategory()
	 * @generated
	 */
	int AI_RISK_CATEGORY = 12;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.ImpactAssessmentKind <em>Impact Assessment Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.ImpactAssessmentKind
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getImpactAssessmentKind()
	 * @generated
	 */
	int IMPACT_ASSESSMENT_KIND = 13;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.OversightMode <em>Oversight Mode</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.OversightMode
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getOversightMode()
	 * @generated
	 */
	int OVERSIGHT_MODE = 14;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.EvaluationKind <em>Evaluation Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.EvaluationKind
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getEvaluationKind()
	 * @generated
	 */
	int EVALUATION_KIND = 15;

	/**
	 * The meta object id for the '{@link org.nasdanika.models.governance.ai.IncidentStatus <em>Incident Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.models.governance.ai.IncidentStatus
	 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getIncidentStatus()
	 * @generated
	 */
	int INCIDENT_STATUS = 16;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.AISystem <em>AI System</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AI System</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem
	 * @generated
	 */
	EClass getAISystem();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.AISystem#getIntendedUse <em>Intended Use</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Intended Use</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getIntendedUse()
	 * @see #getAISystem()
	 * @generated
	 */
	EAttribute getAISystem_IntendedUse();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.models.governance.ai.AISystem#getProhibitedUses <em>Prohibited Uses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Prohibited Uses</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getProhibitedUses()
	 * @see #getAISystem()
	 * @generated
	 */
	EAttribute getAISystem_ProhibitedUses();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.AISystem#getRiskTier <em>Risk Tier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Risk Tier</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getRiskTier()
	 * @see #getAISystem()
	 * @generated
	 */
	EAttribute getAISystem_RiskTier();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.AISystem#getActorRole <em>Actor Role</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Actor Role</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getActorRole()
	 * @see #getAISystem()
	 * @generated
	 */
	EAttribute getAISystem_ActorRole();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.AISystem#isGeneralPurpose <em>General Purpose</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>General Purpose</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#isGeneralPurpose()
	 * @see #getAISystem()
	 * @generated
	 */
	EAttribute getAISystem_GeneralPurpose();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.models.governance.ai.AISystem#getModels <em>Models</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Models</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getModels()
	 * @see #getAISystem()
	 * @generated
	 */
	EReference getAISystem_Models();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.models.governance.ai.AISystem#getDatasets <em>Datasets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Datasets</em>'.
	 * @see org.nasdanika.models.governance.ai.AISystem#getDatasets()
	 * @see #getAISystem()
	 * @generated
	 */
	EReference getAISystem_Datasets();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.ModelAsset <em>Model Asset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Model Asset</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelAsset
	 * @generated
	 */
	EClass getModelAsset();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ModelAsset#getProvider <em>Provider</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Provider</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelAsset#getProvider()
	 * @see #getModelAsset()
	 * @generated
	 */
	EAttribute getModelAsset_Provider();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ModelAsset#getVersion <em>Version</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Version</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelAsset#getVersion()
	 * @see #getModelAsset()
	 * @generated
	 */
	EAttribute getModelAsset_Version();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ModelAsset#getModality <em>Modality</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Modality</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelAsset#getModality()
	 * @see #getModelAsset()
	 * @generated
	 */
	EAttribute getModelAsset_Modality();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ModelAsset#isOpenWeights <em>Open Weights</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Open Weights</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelAsset#isOpenWeights()
	 * @see #getModelAsset()
	 * @generated
	 */
	EAttribute getModelAsset_OpenWeights();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.DatasetAsset <em>Dataset Asset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dataset Asset</em>'.
	 * @see org.nasdanika.models.governance.ai.DatasetAsset
	 * @generated
	 */
	EClass getDatasetAsset();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.DatasetAsset#getProvenance <em>Provenance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Provenance</em>'.
	 * @see org.nasdanika.models.governance.ai.DatasetAsset#getProvenance()
	 * @see #getDatasetAsset()
	 * @generated
	 */
	EAttribute getDatasetAsset_Provenance();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.DatasetAsset#isPersonalData <em>Personal Data</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Personal Data</em>'.
	 * @see org.nasdanika.models.governance.ai.DatasetAsset#isPersonalData()
	 * @see #getDatasetAsset()
	 * @generated
	 */
	EAttribute getDatasetAsset_PersonalData();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.DatasetAsset#getLicense <em>License</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>License</em>'.
	 * @see org.nasdanika.models.governance.ai.DatasetAsset#getLicense()
	 * @see #getDatasetAsset()
	 * @generated
	 */
	EAttribute getDatasetAsset_License();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.AIRisk <em>AI Risk</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AI Risk</em>'.
	 * @see org.nasdanika.models.governance.ai.AIRisk
	 * @generated
	 */
	EClass getAIRisk();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.AIRisk#getAiCategory <em>Ai Category</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Ai Category</em>'.
	 * @see org.nasdanika.models.governance.ai.AIRisk#getAiCategory()
	 * @see #getAIRisk()
	 * @generated
	 */
	EAttribute getAIRisk_AiCategory();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.ImpactAssessment <em>Impact Assessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Impact Assessment</em>'.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessment
	 * @generated
	 */
	EClass getImpactAssessment();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ImpactAssessment#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessment#getKind()
	 * @see #getImpactAssessment()
	 * @generated
	 */
	EAttribute getImpactAssessment_Kind();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.models.governance.ai.ImpactAssessment#getStakeholders <em>Stakeholders</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Stakeholders</em>'.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessment#getStakeholders()
	 * @see #getImpactAssessment()
	 * @generated
	 */
	EAttribute getImpactAssessment_Stakeholders();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.HumanOversightControl <em>Human Oversight Control</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Human Oversight Control</em>'.
	 * @see org.nasdanika.models.governance.ai.HumanOversightControl
	 * @generated
	 */
	EClass getHumanOversightControl();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.HumanOversightControl#getMode <em>Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Mode</em>'.
	 * @see org.nasdanika.models.governance.ai.HumanOversightControl#getMode()
	 * @see #getHumanOversightControl()
	 * @generated
	 */
	EAttribute getHumanOversightControl_Mode();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.ModelCard <em>Model Card</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Model Card</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelCard
	 * @generated
	 */
	EClass getModelCard();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.ModelCard#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see org.nasdanika.models.governance.ai.ModelCard#getFormat()
	 * @see #getModelCard()
	 * @generated
	 */
	EAttribute getModelCard_Format();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.Evaluation <em>Evaluation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evaluation</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation
	 * @generated
	 */
	EClass getEvaluation();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Evaluation#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation#getKind()
	 * @see #getEvaluation()
	 * @generated
	 */
	EAttribute getEvaluation_Kind();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Evaluation#getMetric <em>Metric</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation#getMetric()
	 * @see #getEvaluation()
	 * @generated
	 */
	EAttribute getEvaluation_Metric();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Evaluation#getScore <em>Score</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Score</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation#getScore()
	 * @see #getEvaluation()
	 * @generated
	 */
	EAttribute getEvaluation_Score();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Evaluation#getThreshold <em>Threshold</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Threshold</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation#getThreshold()
	 * @see #getEvaluation()
	 * @generated
	 */
	EAttribute getEvaluation_Threshold();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Evaluation#isPassed <em>Passed</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Passed</em>'.
	 * @see org.nasdanika.models.governance.ai.Evaluation#isPassed()
	 * @see #getEvaluation()
	 * @generated
	 */
	EAttribute getEvaluation_Passed();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.TelemetryEvidence <em>Telemetry Evidence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Telemetry Evidence</em>'.
	 * @see org.nasdanika.models.governance.ai.TelemetryEvidence
	 * @generated
	 */
	EClass getTelemetryEvidence();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getMetric <em>Metric</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric</em>'.
	 * @see org.nasdanika.models.governance.ai.TelemetryEvidence#getMetric()
	 * @see #getTelemetryEvidence()
	 * @generated
	 */
	EAttribute getTelemetryEvidence_Metric();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getQuery <em>Query</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Query</em>'.
	 * @see org.nasdanika.models.governance.ai.TelemetryEvidence#getQuery()
	 * @see #getTelemetryEvidence()
	 * @generated
	 */
	EAttribute getTelemetryEvidence_Query();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getThreshold <em>Threshold</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Threshold</em>'.
	 * @see org.nasdanika.models.governance.ai.TelemetryEvidence#getThreshold()
	 * @see #getTelemetryEvidence()
	 * @generated
	 */
	EAttribute getTelemetryEvidence_Threshold();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.models.governance.ai.Incident <em>Incident</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Incident</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident
	 * @generated
	 */
	EClass getIncident();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Incident#getOccurred <em>Occurred</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Occurred</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#getOccurred()
	 * @see #getIncident()
	 * @generated
	 */
	EAttribute getIncident_Occurred();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Incident#getSeverity <em>Severity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Severity</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#getSeverity()
	 * @see #getIncident()
	 * @generated
	 */
	EAttribute getIncident_Severity();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Incident#getStatus <em>Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Status</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#getStatus()
	 * @see #getIncident()
	 * @generated
	 */
	EAttribute getIncident_Status();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.models.governance.ai.Incident#getSystem <em>System</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>System</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#getSystem()
	 * @see #getIncident()
	 * @generated
	 */
	EReference getIncident_System();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.models.governance.ai.Incident#isReportable <em>Reportable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Reportable</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#isReportable()
	 * @see #getIncident()
	 * @generated
	 */
	EAttribute getIncident_Reportable();

	/**
	 * Returns the meta object for the reference list '{@link org.nasdanika.models.governance.ai.Incident#getCorrectiveActions <em>Corrective Actions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Corrective Actions</em>'.
	 * @see org.nasdanika.models.governance.ai.Incident#getCorrectiveActions()
	 * @see #getIncident()
	 * @generated
	 */
	EReference getIncident_CorrectiveActions();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.AiActRiskTier <em>Act Risk Tier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Act Risk Tier</em>'.
	 * @see org.nasdanika.models.governance.ai.AiActRiskTier
	 * @generated
	 */
	EEnum getAiActRiskTier();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.AiActActorRole <em>Act Actor Role</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Act Actor Role</em>'.
	 * @see org.nasdanika.models.governance.ai.AiActActorRole
	 * @generated
	 */
	EEnum getAiActActorRole();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.AiRiskCategory <em>Risk Category</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Risk Category</em>'.
	 * @see org.nasdanika.models.governance.ai.AiRiskCategory
	 * @generated
	 */
	EEnum getAiRiskCategory();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.ImpactAssessmentKind <em>Impact Assessment Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Impact Assessment Kind</em>'.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessmentKind
	 * @generated
	 */
	EEnum getImpactAssessmentKind();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.OversightMode <em>Oversight Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Oversight Mode</em>'.
	 * @see org.nasdanika.models.governance.ai.OversightMode
	 * @generated
	 */
	EEnum getOversightMode();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.EvaluationKind <em>Evaluation Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Evaluation Kind</em>'.
	 * @see org.nasdanika.models.governance.ai.EvaluationKind
	 * @generated
	 */
	EEnum getEvaluationKind();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.models.governance.ai.IncidentStatus <em>Incident Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Incident Status</em>'.
	 * @see org.nasdanika.models.governance.ai.IncidentStatus
	 * @generated
	 */
	EEnum getIncidentStatus();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	AiFactory getAiFactory();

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
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.AISystemImpl <em>AI System</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.AISystemImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAISystem()
		 * @generated
		 */
		EClass AI_SYSTEM = eINSTANCE.getAISystem();

		/**
		 * The meta object literal for the '<em><b>Intended Use</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_SYSTEM__INTENDED_USE = eINSTANCE.getAISystem_IntendedUse();

		/**
		 * The meta object literal for the '<em><b>Prohibited Uses</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_SYSTEM__PROHIBITED_USES = eINSTANCE.getAISystem_ProhibitedUses();

		/**
		 * The meta object literal for the '<em><b>Risk Tier</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_SYSTEM__RISK_TIER = eINSTANCE.getAISystem_RiskTier();

		/**
		 * The meta object literal for the '<em><b>Actor Role</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_SYSTEM__ACTOR_ROLE = eINSTANCE.getAISystem_ActorRole();

		/**
		 * The meta object literal for the '<em><b>General Purpose</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_SYSTEM__GENERAL_PURPOSE = eINSTANCE.getAISystem_GeneralPurpose();

		/**
		 * The meta object literal for the '<em><b>Models</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AI_SYSTEM__MODELS = eINSTANCE.getAISystem_Models();

		/**
		 * The meta object literal for the '<em><b>Datasets</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AI_SYSTEM__DATASETS = eINSTANCE.getAISystem_Datasets();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl <em>Model Asset</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.ModelAssetImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getModelAsset()
		 * @generated
		 */
		EClass MODEL_ASSET = eINSTANCE.getModelAsset();

		/**
		 * The meta object literal for the '<em><b>Provider</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ASSET__PROVIDER = eINSTANCE.getModelAsset_Provider();

		/**
		 * The meta object literal for the '<em><b>Version</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ASSET__VERSION = eINSTANCE.getModelAsset_Version();

		/**
		 * The meta object literal for the '<em><b>Modality</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ASSET__MODALITY = eINSTANCE.getModelAsset_Modality();

		/**
		 * The meta object literal for the '<em><b>Open Weights</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ASSET__OPEN_WEIGHTS = eINSTANCE.getModelAsset_OpenWeights();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.DatasetAssetImpl <em>Dataset Asset</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.DatasetAssetImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getDatasetAsset()
		 * @generated
		 */
		EClass DATASET_ASSET = eINSTANCE.getDatasetAsset();

		/**
		 * The meta object literal for the '<em><b>Provenance</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATASET_ASSET__PROVENANCE = eINSTANCE.getDatasetAsset_Provenance();

		/**
		 * The meta object literal for the '<em><b>Personal Data</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATASET_ASSET__PERSONAL_DATA = eINSTANCE.getDatasetAsset_PersonalData();

		/**
		 * The meta object literal for the '<em><b>License</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATASET_ASSET__LICENSE = eINSTANCE.getDatasetAsset_License();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.AIRiskImpl <em>AI Risk</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.AIRiskImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAIRisk()
		 * @generated
		 */
		EClass AI_RISK = eINSTANCE.getAIRisk();

		/**
		 * The meta object literal for the '<em><b>Ai Category</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AI_RISK__AI_CATEGORY = eINSTANCE.getAIRisk_AiCategory();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl <em>Impact Assessment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getImpactAssessment()
		 * @generated
		 */
		EClass IMPACT_ASSESSMENT = eINSTANCE.getImpactAssessment();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute IMPACT_ASSESSMENT__KIND = eINSTANCE.getImpactAssessment_Kind();

		/**
		 * The meta object literal for the '<em><b>Stakeholders</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute IMPACT_ASSESSMENT__STAKEHOLDERS = eINSTANCE.getImpactAssessment_Stakeholders();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.HumanOversightControlImpl <em>Human Oversight Control</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.HumanOversightControlImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getHumanOversightControl()
		 * @generated
		 */
		EClass HUMAN_OVERSIGHT_CONTROL = eINSTANCE.getHumanOversightControl();

		/**
		 * The meta object literal for the '<em><b>Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HUMAN_OVERSIGHT_CONTROL__MODE = eINSTANCE.getHumanOversightControl_Mode();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.ModelCardImpl <em>Model Card</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.ModelCardImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getModelCard()
		 * @generated
		 */
		EClass MODEL_CARD = eINSTANCE.getModelCard();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_CARD__FORMAT = eINSTANCE.getModelCard_Format();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl <em>Evaluation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.EvaluationImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getEvaluation()
		 * @generated
		 */
		EClass EVALUATION = eINSTANCE.getEvaluation();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION__KIND = eINSTANCE.getEvaluation_Kind();

		/**
		 * The meta object literal for the '<em><b>Metric</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION__METRIC = eINSTANCE.getEvaluation_Metric();

		/**
		 * The meta object literal for the '<em><b>Score</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION__SCORE = eINSTANCE.getEvaluation_Score();

		/**
		 * The meta object literal for the '<em><b>Threshold</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION__THRESHOLD = eINSTANCE.getEvaluation_Threshold();

		/**
		 * The meta object literal for the '<em><b>Passed</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION__PASSED = eINSTANCE.getEvaluation_Passed();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl <em>Telemetry Evidence</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getTelemetryEvidence()
		 * @generated
		 */
		EClass TELEMETRY_EVIDENCE = eINSTANCE.getTelemetryEvidence();

		/**
		 * The meta object literal for the '<em><b>Metric</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TELEMETRY_EVIDENCE__METRIC = eINSTANCE.getTelemetryEvidence_Metric();

		/**
		 * The meta object literal for the '<em><b>Query</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TELEMETRY_EVIDENCE__QUERY = eINSTANCE.getTelemetryEvidence_Query();

		/**
		 * The meta object literal for the '<em><b>Threshold</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TELEMETRY_EVIDENCE__THRESHOLD = eINSTANCE.getTelemetryEvidence_Threshold();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.impl.IncidentImpl <em>Incident</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.impl.IncidentImpl
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getIncident()
		 * @generated
		 */
		EClass INCIDENT = eINSTANCE.getIncident();

		/**
		 * The meta object literal for the '<em><b>Occurred</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INCIDENT__OCCURRED = eINSTANCE.getIncident_Occurred();

		/**
		 * The meta object literal for the '<em><b>Severity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INCIDENT__SEVERITY = eINSTANCE.getIncident_Severity();

		/**
		 * The meta object literal for the '<em><b>Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INCIDENT__STATUS = eINSTANCE.getIncident_Status();

		/**
		 * The meta object literal for the '<em><b>System</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INCIDENT__SYSTEM = eINSTANCE.getIncident_System();

		/**
		 * The meta object literal for the '<em><b>Reportable</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INCIDENT__REPORTABLE = eINSTANCE.getIncident_Reportable();

		/**
		 * The meta object literal for the '<em><b>Corrective Actions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INCIDENT__CORRECTIVE_ACTIONS = eINSTANCE.getIncident_CorrectiveActions();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.AiActRiskTier <em>Act Risk Tier</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.AiActRiskTier
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiActRiskTier()
		 * @generated
		 */
		EEnum AI_ACT_RISK_TIER = eINSTANCE.getAiActRiskTier();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.AiActActorRole <em>Act Actor Role</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.AiActActorRole
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiActActorRole()
		 * @generated
		 */
		EEnum AI_ACT_ACTOR_ROLE = eINSTANCE.getAiActActorRole();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.AiRiskCategory <em>Risk Category</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.AiRiskCategory
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getAiRiskCategory()
		 * @generated
		 */
		EEnum AI_RISK_CATEGORY = eINSTANCE.getAiRiskCategory();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.ImpactAssessmentKind <em>Impact Assessment Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.ImpactAssessmentKind
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getImpactAssessmentKind()
		 * @generated
		 */
		EEnum IMPACT_ASSESSMENT_KIND = eINSTANCE.getImpactAssessmentKind();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.OversightMode <em>Oversight Mode</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.OversightMode
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getOversightMode()
		 * @generated
		 */
		EEnum OVERSIGHT_MODE = eINSTANCE.getOversightMode();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.EvaluationKind <em>Evaluation Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.EvaluationKind
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getEvaluationKind()
		 * @generated
		 */
		EEnum EVALUATION_KIND = eINSTANCE.getEvaluationKind();

		/**
		 * The meta object literal for the '{@link org.nasdanika.models.governance.ai.IncidentStatus <em>Incident Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.models.governance.ai.IncidentStatus
		 * @see org.nasdanika.models.governance.ai.impl.AiPackageImpl#getIncidentStatus()
		 * @generated
		 */
		EEnum INCIDENT_STATUS = eINSTANCE.getIncidentStatus();

	}

} //AiPackage
