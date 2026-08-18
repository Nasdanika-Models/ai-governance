/**
 */
package org.nasdanika.models.governance.ai;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.nasdanika.models.governance.ai.AiPackage
 * @generated
 */
public interface AiFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	AiFactory eINSTANCE = org.nasdanika.models.governance.ai.impl.AiFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>AI System</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AI System</em>'.
	 * @generated
	 */
	AISystem createAISystem();

	/**
	 * Returns a new object of class '<em>Model Asset</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Model Asset</em>'.
	 * @generated
	 */
	ModelAsset createModelAsset();

	/**
	 * Returns a new object of class '<em>Dataset Asset</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Dataset Asset</em>'.
	 * @generated
	 */
	DatasetAsset createDatasetAsset();

	/**
	 * Returns a new object of class '<em>AI Risk</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AI Risk</em>'.
	 * @generated
	 */
	AIRisk createAIRisk();

	/**
	 * Returns a new object of class '<em>Impact Assessment</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Impact Assessment</em>'.
	 * @generated
	 */
	ImpactAssessment createImpactAssessment();

	/**
	 * Returns a new object of class '<em>Human Oversight Control</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Human Oversight Control</em>'.
	 * @generated
	 */
	HumanOversightControl createHumanOversightControl();

	/**
	 * Returns a new object of class '<em>Model Card</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Model Card</em>'.
	 * @generated
	 */
	ModelCard createModelCard();

	/**
	 * Returns a new object of class '<em>Evaluation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Evaluation</em>'.
	 * @generated
	 */
	Evaluation createEvaluation();

	/**
	 * Returns a new object of class '<em>Telemetry Evidence</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Telemetry Evidence</em>'.
	 * @generated
	 */
	TelemetryEvidence createTelemetryEvidence();

	/**
	 * Returns a new object of class '<em>Incident</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Incident</em>'.
	 * @generated
	 */
	Incident createIncident();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	AiPackage getAiPackage();

} //AiFactory
