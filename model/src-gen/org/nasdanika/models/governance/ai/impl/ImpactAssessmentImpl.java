/**
 */
package org.nasdanika.models.governance.ai.impl;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.ImpactAssessment;
import org.nasdanika.models.governance.ai.ImpactAssessmentKind;

import org.nasdanika.models.governance.impl.AssessmentImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Impact Assessment</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ImpactAssessmentImpl#getStakeholders <em>Stakeholders</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ImpactAssessmentImpl extends AssessmentImpl implements ImpactAssessment {
	/**
	 * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected static final ImpactAssessmentKind KIND_EDEFAULT = ImpactAssessmentKind.AI_IMPACT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ImpactAssessmentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.IMPACT_ASSESSMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImpactAssessmentKind getKind() {
		return (ImpactAssessmentKind)eDynamicGet(AiPackage.IMPACT_ASSESSMENT__KIND, AiPackage.Literals.IMPACT_ASSESSMENT__KIND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setKind(ImpactAssessmentKind newKind) {
		eDynamicSet(AiPackage.IMPACT_ASSESSMENT__KIND, AiPackage.Literals.IMPACT_ASSESSMENT__KIND, newKind);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<String> getStakeholders() {
		return (EList<String>)eDynamicGet(AiPackage.IMPACT_ASSESSMENT__STAKEHOLDERS, AiPackage.Literals.IMPACT_ASSESSMENT__STAKEHOLDERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.IMPACT_ASSESSMENT__KIND:
				return getKind();
			case AiPackage.IMPACT_ASSESSMENT__STAKEHOLDERS:
				return getStakeholders();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AiPackage.IMPACT_ASSESSMENT__KIND:
				setKind((ImpactAssessmentKind)newValue);
				return;
			case AiPackage.IMPACT_ASSESSMENT__STAKEHOLDERS:
				getStakeholders().clear();
				getStakeholders().addAll((Collection<? extends String>)newValue);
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
			case AiPackage.IMPACT_ASSESSMENT__KIND:
				setKind(KIND_EDEFAULT);
				return;
			case AiPackage.IMPACT_ASSESSMENT__STAKEHOLDERS:
				getStakeholders().clear();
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
			case AiPackage.IMPACT_ASSESSMENT__KIND:
				return getKind() != KIND_EDEFAULT;
			case AiPackage.IMPACT_ASSESSMENT__STAKEHOLDERS:
				return !getStakeholders().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ImpactAssessmentImpl
