/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.Evaluation;
import org.nasdanika.models.governance.ai.EvaluationKind;

import org.nasdanika.models.governance.impl.EvidenceImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Evaluation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl#getScore <em>Score</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl#getThreshold <em>Threshold</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.EvaluationImpl#isPassed <em>Passed</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EvaluationImpl extends EvidenceImpl implements Evaluation {
	/**
	 * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected static final EvaluationKind KIND_EDEFAULT = EvaluationKind.BENCHMARK;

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
	 * The default value of the '{@link #getScore() <em>Score</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScore()
	 * @generated
	 * @ordered
	 */
	protected static final String SCORE_EDEFAULT = null;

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
	 * The default value of the '{@link #isPassed() <em>Passed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isPassed()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PASSED_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.EVALUATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EvaluationKind getKind() {
		return (EvaluationKind)eDynamicGet(AiPackage.EVALUATION__KIND, AiPackage.Literals.EVALUATION__KIND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setKind(EvaluationKind newKind) {
		eDynamicSet(AiPackage.EVALUATION__KIND, AiPackage.Literals.EVALUATION__KIND, newKind);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMetric() {
		return (String)eDynamicGet(AiPackage.EVALUATION__METRIC, AiPackage.Literals.EVALUATION__METRIC, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMetric(String newMetric) {
		eDynamicSet(AiPackage.EVALUATION__METRIC, AiPackage.Literals.EVALUATION__METRIC, newMetric);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getScore() {
		return (String)eDynamicGet(AiPackage.EVALUATION__SCORE, AiPackage.Literals.EVALUATION__SCORE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScore(String newScore) {
		eDynamicSet(AiPackage.EVALUATION__SCORE, AiPackage.Literals.EVALUATION__SCORE, newScore);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getThreshold() {
		return (String)eDynamicGet(AiPackage.EVALUATION__THRESHOLD, AiPackage.Literals.EVALUATION__THRESHOLD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setThreshold(String newThreshold) {
		eDynamicSet(AiPackage.EVALUATION__THRESHOLD, AiPackage.Literals.EVALUATION__THRESHOLD, newThreshold);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isPassed() {
		return (Boolean)eDynamicGet(AiPackage.EVALUATION__PASSED, AiPackage.Literals.EVALUATION__PASSED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPassed(boolean newPassed) {
		eDynamicSet(AiPackage.EVALUATION__PASSED, AiPackage.Literals.EVALUATION__PASSED, newPassed);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.EVALUATION__KIND:
				return getKind();
			case AiPackage.EVALUATION__METRIC:
				return getMetric();
			case AiPackage.EVALUATION__SCORE:
				return getScore();
			case AiPackage.EVALUATION__THRESHOLD:
				return getThreshold();
			case AiPackage.EVALUATION__PASSED:
				return isPassed();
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
			case AiPackage.EVALUATION__KIND:
				setKind((EvaluationKind)newValue);
				return;
			case AiPackage.EVALUATION__METRIC:
				setMetric((String)newValue);
				return;
			case AiPackage.EVALUATION__SCORE:
				setScore((String)newValue);
				return;
			case AiPackage.EVALUATION__THRESHOLD:
				setThreshold((String)newValue);
				return;
			case AiPackage.EVALUATION__PASSED:
				setPassed((Boolean)newValue);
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
			case AiPackage.EVALUATION__KIND:
				setKind(KIND_EDEFAULT);
				return;
			case AiPackage.EVALUATION__METRIC:
				setMetric(METRIC_EDEFAULT);
				return;
			case AiPackage.EVALUATION__SCORE:
				setScore(SCORE_EDEFAULT);
				return;
			case AiPackage.EVALUATION__THRESHOLD:
				setThreshold(THRESHOLD_EDEFAULT);
				return;
			case AiPackage.EVALUATION__PASSED:
				setPassed(PASSED_EDEFAULT);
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
			case AiPackage.EVALUATION__KIND:
				return getKind() != KIND_EDEFAULT;
			case AiPackage.EVALUATION__METRIC:
				return METRIC_EDEFAULT == null ? getMetric() != null : !METRIC_EDEFAULT.equals(getMetric());
			case AiPackage.EVALUATION__SCORE:
				return SCORE_EDEFAULT == null ? getScore() != null : !SCORE_EDEFAULT.equals(getScore());
			case AiPackage.EVALUATION__THRESHOLD:
				return THRESHOLD_EDEFAULT == null ? getThreshold() != null : !THRESHOLD_EDEFAULT.equals(getThreshold());
			case AiPackage.EVALUATION__PASSED:
				return isPassed() != PASSED_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //EvaluationImpl
