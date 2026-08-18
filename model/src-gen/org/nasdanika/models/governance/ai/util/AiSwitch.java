/**
 */
package org.nasdanika.models.governance.ai.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.models.governance.Assessment;
import org.nasdanika.models.governance.Control;
import org.nasdanika.models.governance.Evidence;
import org.nasdanika.models.governance.Governed;
import org.nasdanika.models.governance.Risk;

import org.nasdanika.models.governance.ai.*;

import org.nasdanika.models.nxcore.Documented;
import org.nasdanika.models.nxcore.Marked;
import org.nasdanika.models.nxcore.ModelElement;
import org.nasdanika.models.nxcore.Period;
import org.nasdanika.models.nxcore.Referrable;
import org.nasdanika.models.nxcore.StringIdentity;
import org.nasdanika.models.nxcore.Temporal;

import org.nasdanika.models.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.models.governance.ai.AiPackage
 * @generated
 */
public class AiSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static AiPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AiSwitch() {
		if (modelPackage == null) {
			modelPackage = AiPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case AiPackage.AI_SYSTEM: {
				AISystem aiSystem = (AISystem)theEObject;
				T result = caseAISystem(aiSystem);
				if (result == null) result = caseGoverned(aiSystem);
				if (result == null) result = caseModelElement(aiSystem);
				if (result == null) result = caseStringIdentity(aiSystem);
				if (result == null) result = caseDocumented(aiSystem);
				if (result == null) result = caseMarked(aiSystem);
				if (result == null) result = caseReferrable(aiSystem);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.MODEL_ASSET: {
				ModelAsset modelAsset = (ModelAsset)theEObject;
				T result = caseModelAsset(modelAsset);
				if (result == null) result = caseGoverned(modelAsset);
				if (result == null) result = caseModelElement(modelAsset);
				if (result == null) result = caseStringIdentity(modelAsset);
				if (result == null) result = caseDocumented(modelAsset);
				if (result == null) result = caseMarked(modelAsset);
				if (result == null) result = caseReferrable(modelAsset);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.DATASET_ASSET: {
				DatasetAsset datasetAsset = (DatasetAsset)theEObject;
				T result = caseDatasetAsset(datasetAsset);
				if (result == null) result = caseGoverned(datasetAsset);
				if (result == null) result = caseModelElement(datasetAsset);
				if (result == null) result = caseStringIdentity(datasetAsset);
				if (result == null) result = caseDocumented(datasetAsset);
				if (result == null) result = caseMarked(datasetAsset);
				if (result == null) result = caseReferrable(datasetAsset);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.AI_RISK: {
				AIRisk aiRisk = (AIRisk)theEObject;
				T result = caseAIRisk(aiRisk);
				if (result == null) result = caseRisk(aiRisk);
				if (result == null) result = caseModelElement(aiRisk);
				if (result == null) result = caseStringIdentity(aiRisk);
				if (result == null) result = caseDocumented(aiRisk);
				if (result == null) result = caseMarked(aiRisk);
				if (result == null) result = caseReferrable(aiRisk);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.IMPACT_ASSESSMENT: {
				ImpactAssessment impactAssessment = (ImpactAssessment)theEObject;
				T result = caseImpactAssessment(impactAssessment);
				if (result == null) result = caseAssessment(impactAssessment);
				if (result == null) result = caseModelElement(impactAssessment);
				if (result == null) result = casePeriod(impactAssessment);
				if (result == null) result = caseUndergoer(impactAssessment);
				if (result == null) result = caseStringIdentity(impactAssessment);
				if (result == null) result = caseDocumented(impactAssessment);
				if (result == null) result = caseMarked(impactAssessment);
				if (result == null) result = caseReferrable(impactAssessment);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.HUMAN_OVERSIGHT_CONTROL: {
				HumanOversightControl humanOversightControl = (HumanOversightControl)theEObject;
				T result = caseHumanOversightControl(humanOversightControl);
				if (result == null) result = caseControl(humanOversightControl);
				if (result == null) result = caseModelElement(humanOversightControl);
				if (result == null) result = caseStringIdentity(humanOversightControl);
				if (result == null) result = caseDocumented(humanOversightControl);
				if (result == null) result = caseMarked(humanOversightControl);
				if (result == null) result = caseReferrable(humanOversightControl);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.MODEL_CARD: {
				ModelCard modelCard = (ModelCard)theEObject;
				T result = caseModelCard(modelCard);
				if (result == null) result = caseEvidence(modelCard);
				if (result == null) result = caseModelElement(modelCard);
				if (result == null) result = caseTemporal(modelCard);
				if (result == null) result = caseStringIdentity(modelCard);
				if (result == null) result = caseDocumented(modelCard);
				if (result == null) result = caseMarked(modelCard);
				if (result == null) result = caseReferrable(modelCard);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.EVALUATION: {
				Evaluation evaluation = (Evaluation)theEObject;
				T result = caseEvaluation(evaluation);
				if (result == null) result = caseEvidence(evaluation);
				if (result == null) result = caseModelElement(evaluation);
				if (result == null) result = caseTemporal(evaluation);
				if (result == null) result = caseStringIdentity(evaluation);
				if (result == null) result = caseDocumented(evaluation);
				if (result == null) result = caseMarked(evaluation);
				if (result == null) result = caseReferrable(evaluation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.TELEMETRY_EVIDENCE: {
				TelemetryEvidence telemetryEvidence = (TelemetryEvidence)theEObject;
				T result = caseTelemetryEvidence(telemetryEvidence);
				if (result == null) result = caseEvidence(telemetryEvidence);
				if (result == null) result = caseModelElement(telemetryEvidence);
				if (result == null) result = caseTemporal(telemetryEvidence);
				if (result == null) result = caseStringIdentity(telemetryEvidence);
				if (result == null) result = caseDocumented(telemetryEvidence);
				if (result == null) result = caseMarked(telemetryEvidence);
				if (result == null) result = caseReferrable(telemetryEvidence);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AiPackage.INCIDENT: {
				Incident incident = (Incident)theEObject;
				T result = caseIncident(incident);
				if (result == null) result = caseModelElement(incident);
				if (result == null) result = caseStringIdentity(incident);
				if (result == null) result = caseDocumented(incident);
				if (result == null) result = caseMarked(incident);
				if (result == null) result = caseReferrable(incident);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AI System</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AI System</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAISystem(AISystem object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Asset</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Asset</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelAsset(ModelAsset object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dataset Asset</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dataset Asset</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDatasetAsset(DatasetAsset object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AI Risk</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AI Risk</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAIRisk(AIRisk object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Impact Assessment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Impact Assessment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseImpactAssessment(ImpactAssessment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Human Oversight Control</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Human Oversight Control</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHumanOversightControl(HumanOversightControl object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Card</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Card</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelCard(ModelCard object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Evaluation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Evaluation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEvaluation(Evaluation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Telemetry Evidence</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Telemetry Evidence</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTelemetryEvidence(TelemetryEvidence object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Incident</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Incident</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIncident(Incident object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Governed</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Governed</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGoverned(Governed object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Risk</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Risk</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRisk(Risk object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Period</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Period</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePeriod(Period object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Assessment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Assessment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAssessment(Assessment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Control</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Control</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseControl(Control object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Temporal</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Temporal</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTemporal(Temporal object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Evidence</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Evidence</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEvidence(Evidence object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //AiSwitch
