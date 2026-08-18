/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AIRisk;
import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.AiRiskCategory;

import org.nasdanika.models.governance.impl.RiskImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AI Risk</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AIRiskImpl#getAiCategory <em>Ai Category</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AIRiskImpl extends RiskImpl implements AIRisk {
	/**
	 * The default value of the '{@link #getAiCategory() <em>Ai Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAiCategory()
	 * @generated
	 * @ordered
	 */
	protected static final AiRiskCategory AI_CATEGORY_EDEFAULT = AiRiskCategory.BIAS_DISCRIMINATION;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AIRiskImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.AI_RISK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AiRiskCategory getAiCategory() {
		return (AiRiskCategory)eDynamicGet(AiPackage.AI_RISK__AI_CATEGORY, AiPackage.Literals.AI_RISK__AI_CATEGORY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAiCategory(AiRiskCategory newAiCategory) {
		eDynamicSet(AiPackage.AI_RISK__AI_CATEGORY, AiPackage.Literals.AI_RISK__AI_CATEGORY, newAiCategory);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.AI_RISK__AI_CATEGORY:
				return getAiCategory();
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
			case AiPackage.AI_RISK__AI_CATEGORY:
				setAiCategory((AiRiskCategory)newValue);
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
			case AiPackage.AI_RISK__AI_CATEGORY:
				setAiCategory(AI_CATEGORY_EDEFAULT);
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
			case AiPackage.AI_RISK__AI_CATEGORY:
				return getAiCategory() != AI_CATEGORY_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //AIRiskImpl
