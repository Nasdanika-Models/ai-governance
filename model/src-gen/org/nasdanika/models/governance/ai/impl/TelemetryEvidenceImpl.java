/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.TelemetryEvidence;

import org.nasdanika.models.governance.impl.EvidenceImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Telemetry Evidence</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl#getQuery <em>Query</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.TelemetryEvidenceImpl#getThreshold <em>Threshold</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TelemetryEvidenceImpl extends EvidenceImpl implements TelemetryEvidence {
	/**
	 * The default value of the '{@link #getMetric() <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetric()
	 * @generated
	 * @ordered
	 */
	protected static final String METRIC_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getQuery() <em>Query</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuery()
	 * @generated
	 * @ordered
	 */
	protected static final String QUERY_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getThreshold() <em>Threshold</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThreshold()
	 * @generated
	 * @ordered
	 */
	protected static final String THRESHOLD_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TelemetryEvidenceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.TELEMETRY_EVIDENCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMetric() {
		return (String)eDynamicGet(AiPackage.TELEMETRY_EVIDENCE__METRIC, AiPackage.Literals.TELEMETRY_EVIDENCE__METRIC, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMetric(String newMetric) {
		eDynamicSet(AiPackage.TELEMETRY_EVIDENCE__METRIC, AiPackage.Literals.TELEMETRY_EVIDENCE__METRIC, newMetric);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getQuery() {
		return (String)eDynamicGet(AiPackage.TELEMETRY_EVIDENCE__QUERY, AiPackage.Literals.TELEMETRY_EVIDENCE__QUERY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setQuery(String newQuery) {
		eDynamicSet(AiPackage.TELEMETRY_EVIDENCE__QUERY, AiPackage.Literals.TELEMETRY_EVIDENCE__QUERY, newQuery);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getThreshold() {
		return (String)eDynamicGet(AiPackage.TELEMETRY_EVIDENCE__THRESHOLD, AiPackage.Literals.TELEMETRY_EVIDENCE__THRESHOLD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setThreshold(String newThreshold) {
		eDynamicSet(AiPackage.TELEMETRY_EVIDENCE__THRESHOLD, AiPackage.Literals.TELEMETRY_EVIDENCE__THRESHOLD, newThreshold);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.TELEMETRY_EVIDENCE__METRIC:
				return getMetric();
			case AiPackage.TELEMETRY_EVIDENCE__QUERY:
				return getQuery();
			case AiPackage.TELEMETRY_EVIDENCE__THRESHOLD:
				return getThreshold();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AiPackage.TELEMETRY_EVIDENCE__METRIC:
				setMetric((String)newValue);
				return;
			case AiPackage.TELEMETRY_EVIDENCE__QUERY:
				setQuery((String)newValue);
				return;
			case AiPackage.TELEMETRY_EVIDENCE__THRESHOLD:
				setThreshold((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case AiPackage.TELEMETRY_EVIDENCE__METRIC:
				setMetric(METRIC_EDEFAULT);
				return;
			case AiPackage.TELEMETRY_EVIDENCE__QUERY:
				setQuery(QUERY_EDEFAULT);
				return;
			case AiPackage.TELEMETRY_EVIDENCE__THRESHOLD:
				setThreshold(THRESHOLD_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case AiPackage.TELEMETRY_EVIDENCE__METRIC:
				return METRIC_EDEFAULT == null ? getMetric() != null : !METRIC_EDEFAULT.equals(getMetric());
			case AiPackage.TELEMETRY_EVIDENCE__QUERY:
				return QUERY_EDEFAULT == null ? getQuery() != null : !QUERY_EDEFAULT.equals(getQuery());
			case AiPackage.TELEMETRY_EVIDENCE__THRESHOLD:
				return THRESHOLD_EDEFAULT == null ? getThreshold() != null : !THRESHOLD_EDEFAULT.equals(getThreshold());
		}
		return super.eIsSet(featureID);
	}

} //TelemetryEvidenceImpl
