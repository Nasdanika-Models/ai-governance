/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Evidence;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Telemetry Evidence</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Telemetry-backed evidence: a query over modeled telemetry with a threshold.
 * This is continuous control monitoring via telemetry as code; collection is
 * automated by construction.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getQuery <em>Query</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getThreshold <em>Threshold</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getTelemetryEvidence()
 * @model
 * @generated
 */
public interface TelemetryEvidence extends Evidence {
	/**
	 * Returns the value of the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Metric or signal name.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Metric</em>' attribute.
	 * @see #setMetric(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getTelemetryEvidence_Metric()
	 * @model unique="false"
	 * @generated
	 */
	String getMetric();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getMetric <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric</em>' attribute.
	 * @see #getMetric()
	 * @generated
	 */
	void setMetric(String value);

	/**
	 * Returns the value of the '<em><b>Query</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Query expression against the telemetry backend.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Query</em>' attribute.
	 * @see #setQuery(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getTelemetryEvidence_Query()
	 * @model unique="false"
	 * @generated
	 */
	String getQuery();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getQuery <em>Query</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Query</em>' attribute.
	 * @see #getQuery()
	 * @generated
	 */
	void setQuery(String value);

	/**
	 * Returns the value of the '<em><b>Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Threshold</em>' attribute.
	 * @see #setThreshold(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getTelemetryEvidence_Threshold()
	 * @model unique="false"
	 * @generated
	 */
	String getThreshold();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.TelemetryEvidence#getThreshold <em>Threshold</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Threshold</em>' attribute.
	 * @see #getThreshold()
	 * @generated
	 */
	void setThreshold(String value);

} // TelemetryEvidence
