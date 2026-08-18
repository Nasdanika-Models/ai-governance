/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Evidence;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Evaluation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  An evaluation run as evidence: what was measured and what it scored.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.Evaluation#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Evaluation#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Evaluation#getScore <em>Score</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Evaluation#getThreshold <em>Threshold</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Evaluation#isPassed <em>Passed</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation()
 * @model
 * @generated
 */
public interface Evaluation extends Evidence {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.EvaluationKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.EvaluationKind
	 * @see #setKind(EvaluationKind)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation_Kind()
	 * @model unique="false"
	 * @generated
	 */
	EvaluationKind getKind();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Evaluation#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.EvaluationKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(EvaluationKind value);

	/**
	 * Returns the value of the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Metric name, e.g. accuracy, refusal rate, demographic parity.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Metric</em>' attribute.
	 * @see #setMetric(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation_Metric()
	 * @model unique="false"
	 * @generated
	 */
	String getMetric();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Evaluation#getMetric <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric</em>' attribute.
	 * @see #getMetric()
	 * @generated
	 */
	void setMetric(String value);

	/**
	 * Returns the value of the '<em><b>Score</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Score</em>' attribute.
	 * @see #setScore(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation_Score()
	 * @model unique="false"
	 * @generated
	 */
	String getScore();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Evaluation#getScore <em>Score</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Score</em>' attribute.
	 * @see #getScore()
	 * @generated
	 */
	void setScore(String value);

	/**
	 * Returns the value of the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Threshold</em>' attribute.
	 * @see #setThreshold(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation_Threshold()
	 * @model unique="false"
	 * @generated
	 */
	String getThreshold();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Evaluation#getThreshold <em>Threshold</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Threshold</em>' attribute.
	 * @see #getThreshold()
	 * @generated
	 */
	void setThreshold(String value);

	/**
	 * Returns the value of the '<em><b>Passed</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Passed</em>' attribute.
	 * @see #setPassed(boolean)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getEvaluation_Passed()
	 * @model unique="false"
	 * @generated
	 */
	boolean isPassed();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Evaluation#isPassed <em>Passed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Passed</em>' attribute.
	 * @see #isPassed()
	 * @generated
	 */
	void setPassed(boolean value);

} // Evaluation
