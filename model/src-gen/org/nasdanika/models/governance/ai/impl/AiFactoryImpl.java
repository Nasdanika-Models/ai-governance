/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.nasdanika.models.governance.ai.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class AiFactoryImpl extends EFactoryImpl implements AiFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static AiFactory init() {
		try {
			AiFactory theAiFactory = (AiFactory)EPackage.Registry.INSTANCE.getEFactory(AiPackage.eNS_URI);
			if (theAiFactory != null) {
				return theAiFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new AiFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AiFactoryImpl() {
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
			case AiPackage.AI_SYSTEM: return createAISystem();
			case AiPackage.MODEL_ASSET: return createModelAsset();
			case AiPackage.DATASET_ASSET: return createDatasetAsset();
			case AiPackage.AI_RISK: return createAIRisk();
			case AiPackage.IMPACT_ASSESSMENT: return createImpactAssessment();
			case AiPackage.HUMAN_OVERSIGHT_CONTROL: return createHumanOversightControl();
			case AiPackage.MODEL_CARD: return createModelCard();
			case AiPackage.EVALUATION: return createEvaluation();
			case AiPackage.TELEMETRY_EVIDENCE: return createTelemetryEvidence();
			case AiPackage.INCIDENT: return createIncident();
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
			case AiPackage.AI_ACT_RISK_TIER:
				return createAiActRiskTierFromString(eDataType, initialValue);
			case AiPackage.AI_ACT_ACTOR_ROLE:
				return createAiActActorRoleFromString(eDataType, initialValue);
			case AiPackage.AI_RISK_CATEGORY:
				return createAiRiskCategoryFromString(eDataType, initialValue);
			case AiPackage.IMPACT_ASSESSMENT_KIND:
				return createImpactAssessmentKindFromString(eDataType, initialValue);
			case AiPackage.OVERSIGHT_MODE:
				return createOversightModeFromString(eDataType, initialValue);
			case AiPackage.EVALUATION_KIND:
				return createEvaluationKindFromString(eDataType, initialValue);
			case AiPackage.INCIDENT_STATUS:
				return createIncidentStatusFromString(eDataType, initialValue);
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
			case AiPackage.AI_ACT_RISK_TIER:
				return convertAiActRiskTierToString(eDataType, instanceValue);
			case AiPackage.AI_ACT_ACTOR_ROLE:
				return convertAiActActorRoleToString(eDataType, instanceValue);
			case AiPackage.AI_RISK_CATEGORY:
				return convertAiRiskCategoryToString(eDataType, instanceValue);
			case AiPackage.IMPACT_ASSESSMENT_KIND:
				return convertImpactAssessmentKindToString(eDataType, instanceValue);
			case AiPackage.OVERSIGHT_MODE:
				return convertOversightModeToString(eDataType, instanceValue);
			case AiPackage.EVALUATION_KIND:
				return convertEvaluationKindToString(eDataType, instanceValue);
			case AiPackage.INCIDENT_STATUS:
				return convertIncidentStatusToString(eDataType, instanceValue);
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
	public AISystem createAISystem() {
		AISystemImpl aiSystem = new AISystemImpl();
		return aiSystem;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ModelAsset createModelAsset() {
		ModelAssetImpl modelAsset = new ModelAssetImpl();
		return modelAsset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DatasetAsset createDatasetAsset() {
		DatasetAssetImpl datasetAsset = new DatasetAssetImpl();
		return datasetAsset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AIRisk createAIRisk() {
		AIRiskImpl aiRisk = new AIRiskImpl();
		return aiRisk;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactAssessment createImpactAssessment() {
		ImpactAssessmentImpl impactAssessment = new ImpactAssessmentImpl();
		return impactAssessment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HumanOversightControl createHumanOversightControl() {
		HumanOversightControlImpl humanOversightControl = new HumanOversightControlImpl();
		return humanOversightControl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ModelCard createModelCard() {
		ModelCardImpl modelCard = new ModelCardImpl();
		return modelCard;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Evaluation createEvaluation() {
		EvaluationImpl evaluation = new EvaluationImpl();
		return evaluation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TelemetryEvidence createTelemetryEvidence() {
		TelemetryEvidenceImpl telemetryEvidence = new TelemetryEvidenceImpl();
		return telemetryEvidence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Incident createIncident() {
		IncidentImpl incident = new IncidentImpl();
		return incident;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AiActRiskTier createAiActRiskTierFromString(EDataType eDataType, String initialValue) {
		AiActRiskTier result = AiActRiskTier.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertAiActRiskTierToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AiActActorRole createAiActActorRoleFromString(EDataType eDataType, String initialValue) {
		AiActActorRole result = AiActActorRole.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertAiActActorRoleToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AiRiskCategory createAiRiskCategoryFromString(EDataType eDataType, String initialValue) {
		AiRiskCategory result = AiRiskCategory.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertAiRiskCategoryToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ImpactAssessmentKind createImpactAssessmentKindFromString(EDataType eDataType, String initialValue) {
		ImpactAssessmentKind result = ImpactAssessmentKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertImpactAssessmentKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OversightMode createOversightModeFromString(EDataType eDataType, String initialValue) {
		OversightMode result = OversightMode.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertOversightModeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EvaluationKind createEvaluationKindFromString(EDataType eDataType, String initialValue) {
		EvaluationKind result = EvaluationKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEvaluationKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public IncidentStatus createIncidentStatusFromString(EDataType eDataType, String initialValue) {
		IncidentStatus result = IncidentStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertIncidentStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AiPackage getAiPackage() {
		return (AiPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static AiPackage getPackage() {
		return AiPackage.eINSTANCE;
	}

} //AiFactoryImpl
