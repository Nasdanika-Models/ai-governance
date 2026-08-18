/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.HumanOversightControl;
import org.nasdanika.models.governance.ai.OversightMode;

import org.nasdanika.models.governance.impl.ControlImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Human Oversight Control</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.HumanOversightControlImpl#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @generated
 */
public class HumanOversightControlImpl extends ControlImpl implements HumanOversightControl {
	/**
	 * The default value of the '{@link #getMode() <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMode()
	 * @generated
	 * @ordered
	 */
	protected static final OversightMode MODE_EDEFAULT = OversightMode.HUMAN_IN_THE_LOOP;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected HumanOversightControlImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.HUMAN_OVERSIGHT_CONTROL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public OversightMode getMode() {
		return (OversightMode)eDynamicGet(AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE, AiPackage.Literals.HUMAN_OVERSIGHT_CONTROL__MODE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMode(OversightMode newMode) {
		eDynamicSet(AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE, AiPackage.Literals.HUMAN_OVERSIGHT_CONTROL__MODE, newMode);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE:
				return getMode();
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
			case AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE:
				setMode((OversightMode)newValue);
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
			case AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE:
				setMode(MODE_EDEFAULT);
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
			case AiPackage.HUMAN_OVERSIGHT_CONTROL__MODE:
				return getMode() != MODE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //HumanOversightControlImpl
