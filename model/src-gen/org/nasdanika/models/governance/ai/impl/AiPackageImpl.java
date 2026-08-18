/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.models.governance.GovernancePackage;

import org.nasdanika.models.governance.ai.AIRisk;
import org.nasdanika.models.governance.ai.AISystem;
import org.nasdanika.models.governance.ai.AiActActorRole;
import org.nasdanika.models.governance.ai.AiActRiskTier;
import org.nasdanika.models.governance.ai.AiFactory;
import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.AiRiskCategory;
import org.nasdanika.models.governance.ai.DatasetAsset;
import org.nasdanika.models.governance.ai.Evaluation;
import org.nasdanika.models.governance.ai.EvaluationKind;
import org.nasdanika.models.governance.ai.HumanOversightControl;
import org.nasdanika.models.governance.ai.ImpactAssessment;
import org.nasdanika.models.governance.ai.ImpactAssessmentKind;
import org.nasdanika.models.governance.ai.Incident;
import org.nasdanika.models.governance.ai.IncidentStatus;
import org.nasdanika.models.governance.ai.ModelAsset;
import org.nasdanika.models.governance.ai.ModelCard;
import org.nasdanika.models.governance.ai.OversightMode;
import org.nasdanika.models.governance.ai.TelemetryEvidence;

import org.nasdanika.models.nxcore.NxcorePackage;

import org.nasdanika.models.role.RolePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class AiPackageImpl extends EPackageImpl implements AiPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass aiSystemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass modelAssetEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass datasetAssetEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass aiRiskEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass impactAssessmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass humanOversightControlEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass modelCardEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass evaluationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass telemetryEvidenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass incidentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum aiActRiskTierEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum aiActActorRoleEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum aiRiskCategoryEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum impactAssessmentKindEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum oversightModeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum evaluationKindEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum incidentStatusEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.nasdanika.models.governance.ai.AiPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private AiPackageImpl() {
		super(eNS_URI, AiFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link AiPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static AiPackage init() {
		if (isInited) return (AiPackage)EPackage.Registry.INSTANCE.getEPackage(AiPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredAiPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		AiPackageImpl theAiPackage = registeredAiPackage instanceof AiPackageImpl ? (AiPackageImpl)registeredAiPackage : new AiPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		GovernancePackage.eINSTANCE.eClass();
		NxcorePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theAiPackage.createPackageContents();

		// Initialize created meta-data
		theAiPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theAiPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(AiPackage.eNS_URI, theAiPackage);
		return theAiPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAISystem() {
		return aiSystemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAISystem_IntendedUse() {
		return (EAttribute)aiSystemEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAISystem_ProhibitedUses() {
		return (EAttribute)aiSystemEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAISystem_RiskTier() {
		return (EAttribute)aiSystemEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAISystem_ActorRole() {
		return (EAttribute)aiSystemEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAISystem_GeneralPurpose() {
		return (EAttribute)aiSystemEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAISystem_Models() {
		return (EReference)aiSystemEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAISystem_Datasets() {
		return (EReference)aiSystemEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getModelAsset() {
		return modelAssetEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getModelAsset_Provider() {
		return (EAttribute)modelAssetEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getModelAsset_Version() {
		return (EAttribute)modelAssetEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getModelAsset_Modality() {
		return (EAttribute)modelAssetEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getModelAsset_OpenWeights() {
		return (EAttribute)modelAssetEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDatasetAsset() {
		return datasetAssetEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatasetAsset_Provenance() {
		return (EAttribute)datasetAssetEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatasetAsset_PersonalData() {
		return (EAttribute)datasetAssetEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatasetAsset_License() {
		return (EAttribute)datasetAssetEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAIRisk() {
		return aiRiskEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAIRisk_AiCategory() {
		return (EAttribute)aiRiskEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getImpactAssessment() {
		return impactAssessmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getImpactAssessment_Kind() {
		return (EAttribute)impactAssessmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getImpactAssessment_Stakeholders() {
		return (EAttribute)impactAssessmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHumanOversightControl() {
		return humanOversightControlEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHumanOversightControl_Mode() {
		return (EAttribute)humanOversightControlEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getModelCard() {
		return modelCardEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getModelCard_Format() {
		return (EAttribute)modelCardEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEvaluation() {
		return evaluationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluation_Kind() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluation_Metric() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluation_Score() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluation_Threshold() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluation_Passed() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTelemetryEvidence() {
		return telemetryEvidenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTelemetryEvidence_Metric() {
		return (EAttribute)telemetryEvidenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTelemetryEvidence_Query() {
		return (EAttribute)telemetryEvidenceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTelemetryEvidence_Threshold() {
		return (EAttribute)telemetryEvidenceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getIncident() {
		return incidentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIncident_Occurred() {
		return (EAttribute)incidentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIncident_Severity() {
		return (EAttribute)incidentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIncident_Status() {
		return (EAttribute)incidentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getIncident_System() {
		return (EReference)incidentEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIncident_Reportable() {
		return (EAttribute)incidentEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getIncident_CorrectiveActions() {
		return (EReference)incidentEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAiActRiskTier() {
		return aiActRiskTierEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAiActActorRole() {
		return aiActActorRoleEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAiRiskCategory() {
		return aiRiskCategoryEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getImpactAssessmentKind() {
		return impactAssessmentKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOversightMode() {
		return oversightModeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEvaluationKind() {
		return evaluationKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getIncidentStatus() {
		return incidentStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AiFactory getAiFactory() {
		return (AiFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		aiSystemEClass = createEClass(AI_SYSTEM);
		createEAttribute(aiSystemEClass, AI_SYSTEM__INTENDED_USE);
		createEAttribute(aiSystemEClass, AI_SYSTEM__PROHIBITED_USES);
		createEAttribute(aiSystemEClass, AI_SYSTEM__RISK_TIER);
		createEAttribute(aiSystemEClass, AI_SYSTEM__ACTOR_ROLE);
		createEAttribute(aiSystemEClass, AI_SYSTEM__GENERAL_PURPOSE);
		createEReference(aiSystemEClass, AI_SYSTEM__MODELS);
		createEReference(aiSystemEClass, AI_SYSTEM__DATASETS);

		modelAssetEClass = createEClass(MODEL_ASSET);
		createEAttribute(modelAssetEClass, MODEL_ASSET__PROVIDER);
		createEAttribute(modelAssetEClass, MODEL_ASSET__VERSION);
		createEAttribute(modelAssetEClass, MODEL_ASSET__MODALITY);
		createEAttribute(modelAssetEClass, MODEL_ASSET__OPEN_WEIGHTS);

		datasetAssetEClass = createEClass(DATASET_ASSET);
		createEAttribute(datasetAssetEClass, DATASET_ASSET__PROVENANCE);
		createEAttribute(datasetAssetEClass, DATASET_ASSET__PERSONAL_DATA);
		createEAttribute(datasetAssetEClass, DATASET_ASSET__LICENSE);

		aiRiskEClass = createEClass(AI_RISK);
		createEAttribute(aiRiskEClass, AI_RISK__AI_CATEGORY);

		impactAssessmentEClass = createEClass(IMPACT_ASSESSMENT);
		createEAttribute(impactAssessmentEClass, IMPACT_ASSESSMENT__KIND);
		createEAttribute(impactAssessmentEClass, IMPACT_ASSESSMENT__STAKEHOLDERS);

		humanOversightControlEClass = createEClass(HUMAN_OVERSIGHT_CONTROL);
		createEAttribute(humanOversightControlEClass, HUMAN_OVERSIGHT_CONTROL__MODE);

		modelCardEClass = createEClass(MODEL_CARD);
		createEAttribute(modelCardEClass, MODEL_CARD__FORMAT);

		evaluationEClass = createEClass(EVALUATION);
		createEAttribute(evaluationEClass, EVALUATION__KIND);
		createEAttribute(evaluationEClass, EVALUATION__METRIC);
		createEAttribute(evaluationEClass, EVALUATION__SCORE);
		createEAttribute(evaluationEClass, EVALUATION__THRESHOLD);
		createEAttribute(evaluationEClass, EVALUATION__PASSED);

		telemetryEvidenceEClass = createEClass(TELEMETRY_EVIDENCE);
		createEAttribute(telemetryEvidenceEClass, TELEMETRY_EVIDENCE__METRIC);
		createEAttribute(telemetryEvidenceEClass, TELEMETRY_EVIDENCE__QUERY);
		createEAttribute(telemetryEvidenceEClass, TELEMETRY_EVIDENCE__THRESHOLD);

		incidentEClass = createEClass(INCIDENT);
		createEAttribute(incidentEClass, INCIDENT__OCCURRED);
		createEAttribute(incidentEClass, INCIDENT__SEVERITY);
		createEAttribute(incidentEClass, INCIDENT__STATUS);
		createEReference(incidentEClass, INCIDENT__SYSTEM);
		createEAttribute(incidentEClass, INCIDENT__REPORTABLE);
		createEReference(incidentEClass, INCIDENT__CORRECTIVE_ACTIONS);

		// Create enums
		aiActRiskTierEEnum = createEEnum(AI_ACT_RISK_TIER);
		aiActActorRoleEEnum = createEEnum(AI_ACT_ACTOR_ROLE);
		aiRiskCategoryEEnum = createEEnum(AI_RISK_CATEGORY);
		impactAssessmentKindEEnum = createEEnum(IMPACT_ASSESSMENT_KIND);
		oversightModeEEnum = createEEnum(OVERSIGHT_MODE);
		evaluationKindEEnum = createEEnum(EVALUATION_KIND);
		incidentStatusEEnum = createEEnum(INCIDENT_STATUS);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		GovernancePackage theGovernancePackage = (GovernancePackage)EPackage.Registry.INSTANCE.getEPackage(GovernancePackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		NxcorePackage theNxcorePackage = (NxcorePackage)EPackage.Registry.INSTANCE.getEPackage(NxcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		aiSystemEClass.getESuperTypes().add(theGovernancePackage.getGoverned());
		modelAssetEClass.getESuperTypes().add(theGovernancePackage.getGoverned());
		datasetAssetEClass.getESuperTypes().add(theGovernancePackage.getGoverned());
		aiRiskEClass.getESuperTypes().add(theGovernancePackage.getRisk());
		impactAssessmentEClass.getESuperTypes().add(theGovernancePackage.getAssessment());
		humanOversightControlEClass.getESuperTypes().add(theGovernancePackage.getControl());
		modelCardEClass.getESuperTypes().add(theGovernancePackage.getEvidence());
		evaluationEClass.getESuperTypes().add(theGovernancePackage.getEvidence());
		telemetryEvidenceEClass.getESuperTypes().add(theGovernancePackage.getEvidence());
		incidentEClass.getESuperTypes().add(theNxcorePackage.getModelElement());

		// Initialize classes, features, and operations; add parameters
		initEClass(aiSystemEClass, AISystem.class, "AISystem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAISystem_IntendedUse(), theEcorePackage.getEString(), "intendedUse", null, 0, 1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAISystem_ProhibitedUses(), theEcorePackage.getEString(), "prohibitedUses", null, 0, -1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAISystem_RiskTier(), this.getAiActRiskTier(), "riskTier", null, 0, 1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAISystem_ActorRole(), this.getAiActActorRole(), "actorRole", null, 0, 1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAISystem_GeneralPurpose(), theEcorePackage.getEBoolean(), "generalPurpose", null, 0, 1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAISystem_Models(), this.getModelAsset(), null, "models", null, 0, -1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAISystem_Datasets(), this.getDatasetAsset(), null, "datasets", null, 0, -1, AISystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(modelAssetEClass, ModelAsset.class, "ModelAsset", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getModelAsset_Provider(), theEcorePackage.getEString(), "provider", null, 0, 1, ModelAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getModelAsset_Version(), theEcorePackage.getEString(), "version", null, 0, 1, ModelAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getModelAsset_Modality(), theEcorePackage.getEString(), "modality", null, 0, 1, ModelAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getModelAsset_OpenWeights(), theEcorePackage.getEBoolean(), "openWeights", null, 0, 1, ModelAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(datasetAssetEClass, DatasetAsset.class, "DatasetAsset", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDatasetAsset_Provenance(), theEcorePackage.getEString(), "provenance", null, 0, 1, DatasetAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDatasetAsset_PersonalData(), theEcorePackage.getEBoolean(), "personalData", null, 0, 1, DatasetAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDatasetAsset_License(), theEcorePackage.getEString(), "license", null, 0, 1, DatasetAsset.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(aiRiskEClass, AIRisk.class, "AIRisk", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAIRisk_AiCategory(), this.getAiRiskCategory(), "aiCategory", null, 0, 1, AIRisk.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(impactAssessmentEClass, ImpactAssessment.class, "ImpactAssessment", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getImpactAssessment_Kind(), this.getImpactAssessmentKind(), "kind", null, 0, 1, ImpactAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getImpactAssessment_Stakeholders(), theEcorePackage.getEString(), "stakeholders", null, 0, -1, ImpactAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(humanOversightControlEClass, HumanOversightControl.class, "HumanOversightControl", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHumanOversightControl_Mode(), this.getOversightMode(), "mode", null, 0, 1, HumanOversightControl.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(modelCardEClass, ModelCard.class, "ModelCard", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getModelCard_Format(), theEcorePackage.getEString(), "format", null, 0, 1, ModelCard.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(evaluationEClass, Evaluation.class, "Evaluation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEvaluation_Kind(), this.getEvaluationKind(), "kind", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Metric(), theEcorePackage.getEString(), "metric", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Score(), theEcorePackage.getEString(), "score", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Threshold(), theEcorePackage.getEString(), "threshold", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Passed(), theEcorePackage.getEBoolean(), "passed", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(telemetryEvidenceEClass, TelemetryEvidence.class, "TelemetryEvidence", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTelemetryEvidence_Metric(), theEcorePackage.getEString(), "metric", null, 0, 1, TelemetryEvidence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTelemetryEvidence_Query(), theEcorePackage.getEString(), "query", null, 0, 1, TelemetryEvidence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTelemetryEvidence_Threshold(), theEcorePackage.getEString(), "threshold", null, 0, 1, TelemetryEvidence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(incidentEClass, Incident.class, "Incident", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getIncident_Occurred(), theEcorePackage.getEDate(), "occurred", null, 0, 1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getIncident_Severity(), theGovernancePackage.getLevel(), "severity", null, 0, 1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getIncident_Status(), this.getIncidentStatus(), "status", null, 0, 1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getIncident_System(), this.getAISystem(), null, "system", null, 0, 1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getIncident_Reportable(), theEcorePackage.getEBoolean(), "reportable", null, 0, 1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getIncident_CorrectiveActions(), theGovernancePackage.getControl(), null, "correctiveActions", null, 0, -1, Incident.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(aiActRiskTierEEnum, AiActRiskTier.class, "AiActRiskTier");
		addEEnumLiteral(aiActRiskTierEEnum, AiActRiskTier.NOT_ASSESSED);
		addEEnumLiteral(aiActRiskTierEEnum, AiActRiskTier.UNACCEPTABLE);
		addEEnumLiteral(aiActRiskTierEEnum, AiActRiskTier.HIGH);
		addEEnumLiteral(aiActRiskTierEEnum, AiActRiskTier.LIMITED);
		addEEnumLiteral(aiActRiskTierEEnum, AiActRiskTier.MINIMAL);

		initEEnum(aiActActorRoleEEnum, AiActActorRole.class, "AiActActorRole");
		addEEnumLiteral(aiActActorRoleEEnum, AiActActorRole.PROVIDER);
		addEEnumLiteral(aiActActorRoleEEnum, AiActActorRole.DEPLOYER);
		addEEnumLiteral(aiActActorRoleEEnum, AiActActorRole.IMPORTER);
		addEEnumLiteral(aiActActorRoleEEnum, AiActActorRole.DISTRIBUTOR);

		initEEnum(aiRiskCategoryEEnum, AiRiskCategory.class, "AiRiskCategory");
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.BIAS_DISCRIMINATION);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.PRIVACY);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.SECURITY);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.HALLUCINATION);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.TOXICITY);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.IP_COPYRIGHT);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.TRANSPARENCY);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.SAFETY);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.DRIFT);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.MISUSE);
		addEEnumLiteral(aiRiskCategoryEEnum, AiRiskCategory.OVERRELIANCE);

		initEEnum(impactAssessmentKindEEnum, ImpactAssessmentKind.class, "ImpactAssessmentKind");
		addEEnumLiteral(impactAssessmentKindEEnum, ImpactAssessmentKind.AI_IMPACT);
		addEEnumLiteral(impactAssessmentKindEEnum, ImpactAssessmentKind.DATA_PROTECTION);
		addEEnumLiteral(impactAssessmentKindEEnum, ImpactAssessmentKind.FUNDAMENTAL_RIGHTS);

		initEEnum(oversightModeEEnum, OversightMode.class, "OversightMode");
		addEEnumLiteral(oversightModeEEnum, OversightMode.HUMAN_IN_THE_LOOP);
		addEEnumLiteral(oversightModeEEnum, OversightMode.HUMAN_ON_THE_LOOP);
		addEEnumLiteral(oversightModeEEnum, OversightMode.HUMAN_IN_COMMAND);

		initEEnum(evaluationKindEEnum, EvaluationKind.class, "EvaluationKind");
		addEEnumLiteral(evaluationKindEEnum, EvaluationKind.BENCHMARK);
		addEEnumLiteral(evaluationKindEEnum, EvaluationKind.CAPABILITY);
		addEEnumLiteral(evaluationKindEEnum, EvaluationKind.RED_TEAM);
		addEEnumLiteral(evaluationKindEEnum, EvaluationKind.BIAS);
		addEEnumLiteral(evaluationKindEEnum, EvaluationKind.SAFETY);

		initEEnum(incidentStatusEEnum, IncidentStatus.class, "IncidentStatus");
		addEEnumLiteral(incidentStatusEEnum, IncidentStatus.REPORTED);
		addEEnumLiteral(incidentStatusEEnum, IncidentStatus.INVESTIGATING);
		addEEnumLiteral(incidentStatusEEnum, IncidentStatus.MITIGATED);
		addEEnumLiteral(incidentStatusEEnum, IncidentStatus.RESOLVED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
		// http://www.eclipse.org/emf/2011/Xcore
		createXcoreAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/GenModel</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createGenModelAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/GenModel";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "featureDelegation", "Dynamic",
			   "complianceLevel", "21.0",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.models.governance"
		   });
		addAnnotation
		  (aiActRiskTierEEnum,
		   source,
		   new String[] {
			   "documentation", " ---- AI systems ----"
		   });
		addAnnotation
		  (aiActRiskTierEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", " Art. 5 prohibited practices."
		   });
		addAnnotation
		  (aiActRiskTierEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", " Annex III and product-safety high-risk systems."
		   });
		addAnnotation
		  (aiActRiskTierEEnum.getELiterals().get(3),
		   source,
		   new String[] {
			   "documentation", " Transparency obligations, e.g. chatbots, deepfakes."
		   });
		addAnnotation
		  (aiActActorRoleEEnum,
		   source,
		   new String[] {
			   "documentation", " The organization\'s role with respect to a system under the EU AI Act."
		   });
		addAnnotation
		  (aiSystemEClass,
		   source,
		   new String[] {
			   "documentation", "An AI system as a governed element: the unit that regulators, risk\nregisters, and inventories talk about. Composition of the system\n(agents, models, tools, MCP servers) belongs to the agent and MCP\nmodels; those elements are themselves governable."
		   });
		addAnnotation
		  (getAISystem_IntendedUse(),
		   source,
		   new String[] {
			   "documentation", " Markdown statement of purpose and intended use."
		   });
		addAnnotation
		  (getAISystem_ProhibitedUses(),
		   source,
		   new String[] {
			   "documentation", " Uses explicitly out of scope; misuse boundary."
		   });
		addAnnotation
		  (getAISystem_GeneralPurpose(),
		   source,
		   new String[] {
			   "documentation", " General-purpose AI model obligations may apply."
		   });
		addAnnotation
		  (modelAssetEClass,
		   source,
		   new String[] {
			   "documentation", " A model used by a system: the inventory entry, not the runtime wiring."
		   });
		addAnnotation
		  (getModelAsset_Provider(),
		   source,
		   new String[] {
			   "documentation", " Provider, e.g. anthropic, openai, internal."
		   });
		addAnnotation
		  (getModelAsset_Modality(),
		   source,
		   new String[] {
			   "documentation", " Modality or task, e.g. text generation, classification, embedding."
		   });
		addAnnotation
		  (datasetAssetEClass,
		   source,
		   new String[] {
			   "documentation", " A dataset used for training, tuning, evaluation, or retrieval."
		   });
		addAnnotation
		  (getDatasetAsset_Provenance(),
		   source,
		   new String[] {
			   "documentation", " Markdown provenance: origin, collection method, transformations."
		   });
		addAnnotation
		  (aiRiskCategoryEEnum,
		   source,
		   new String[] {
			   "documentation", " ---- AI risk taxonomy ----"
		   });
		addAnnotation
		  (aiRiskCategoryEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", " Prompt injection, data exfiltration, model theft, supply chain."
		   });
		addAnnotation
		  (aiRiskCategoryEEnum.getELiterals().get(6),
		   source,
		   new String[] {
			   "documentation", " Users unaware they interact with or are affected by AI."
		   });
		addAnnotation
		  (aiRiskCategoryEEnum.getELiterals().get(8),
		   source,
		   new String[] {
			   "documentation", " Silent degradation of model or data over time."
		   });
		addAnnotation
		  (aiRiskCategoryEEnum.getELiterals().get(9),
		   source,
		   new String[] {
			   "documentation", " Deliberate use outside the intended purpose."
		   });
		addAnnotation
		  (aiRiskCategoryEEnum.getELiterals().get(10),
		   source,
		   new String[] {
			   "documentation", " Excessive delegation to agents; rubber-stamped oversight."
		   });
		addAnnotation
		  (impactAssessmentKindEEnum,
		   source,
		   new String[] {
			   "documentation", " ---- Impact assessments ----"
		   });
		addAnnotation
		  (impactAssessmentKindEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", " Algorithmic / AI impact assessment."
		   });
		addAnnotation
		  (impactAssessmentKindEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", " Data protection impact assessment (GDPR Art. 35)."
		   });
		addAnnotation
		  (impactAssessmentKindEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", " Fundamental rights impact assessment (EU AI Act Art. 27)."
		   });
		addAnnotation
		  (impactAssessmentEClass,
		   source,
		   new String[] {
			   "documentation", "An impact assessment as a specialized assessment: same findings and\nevidence mechanics, plus the affected-stakeholder view that\ndistinguishes impact assessments from audits."
		   });
		addAnnotation
		  (getImpactAssessment_Stakeholders(),
		   source,
		   new String[] {
			   "documentation", " Affected stakeholder groups: applicants, employees, minors, the public."
		   });
		addAnnotation
		  (oversightModeEEnum,
		   source,
		   new String[] {
			   "documentation", " ---- Human oversight ----"
		   });
		addAnnotation
		  (oversightModeEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", " A human approves each consequential action before it takes effect."
		   });
		addAnnotation
		  (oversightModeEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", " A human monitors and can intervene; actions proceed by default."
		   });
		addAnnotation
		  (oversightModeEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", " A human retains overall authority: kill switch, scope changes."
		   });
		addAnnotation
		  (humanOversightControlEClass,
		   source,
		   new String[] {
			   "documentation", " Human oversight as a typed control (EU AI Act Art. 14, AI RMF MANAGE)."
		   });
		addAnnotation
		  (modelCardEClass,
		   source,
		   new String[] {
			   "documentation", " ---- AI-typed evidence ----"
		   });
		addAnnotation
		  (evaluationKindEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", " Task-specific evals, golden sets."
		   });
		addAnnotation
		  (evaluationKindEEnum.getELiterals().get(3),
		   source,
		   new String[] {
			   "documentation", " Fairness / bias measurement."
		   });
		addAnnotation
		  (evaluationEClass,
		   source,
		   new String[] {
			   "documentation", " An evaluation run as evidence: what was measured and what it scored."
		   });
		addAnnotation
		  (getEvaluation_Metric(),
		   source,
		   new String[] {
			   "documentation", " Metric name, e.g. accuracy, refusal rate, demographic parity."
		   });
		addAnnotation
		  (telemetryEvidenceEClass,
		   source,
		   new String[] {
			   "documentation", "Telemetry-backed evidence: a query over modeled telemetry with a threshold.\nThis is continuous control monitoring via telemetry as code; collection is\nautomated by construction."
		   });
		addAnnotation
		  (getTelemetryEvidence_Metric(),
		   source,
		   new String[] {
			   "documentation", " Metric or signal name."
		   });
		addAnnotation
		  (getTelemetryEvidence_Query(),
		   source,
		   new String[] {
			   "documentation", " Query expression against the telemetry backend."
		   });
		addAnnotation
		  (incidentStatusEEnum,
		   source,
		   new String[] {
			   "documentation", " ---- Incidents ----"
		   });
		addAnnotation
		  (incidentEClass,
		   source,
		   new String[] {
			   "documentation", "An AI incident or serious malfunction: the record behind EU AI Act\nserious-incident reporting and internal post-mortems."
		   });
		addAnnotation
		  (getIncident_Reportable(),
		   source,
		   new String[] {
			   "documentation", " Reportable to a regulator, e.g. EU AI Act Art. 73."
		   });
		addAnnotation
		  (getIncident_CorrectiveActions(),
		   source,
		   new String[] {
			   "documentation", " Corrective controls introduced or strengthened in response."
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2011/Xcore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createXcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2011/Xcore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "Ecore", "http://www.eclipse.org/emf/2002/Ecore",
			   "GenModel", "http://www.eclipse.org/emf/2002/GenModel",
			   "Nasdanika", "urn:org.nasdanika"
		   });
	}

} //AiPackageImpl
