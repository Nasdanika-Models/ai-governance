/**
 */
package org.nasdanika.models.governance.ai.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.models.governance.ai.AISystem;
import org.nasdanika.models.governance.ai.AiActActorRole;
import org.nasdanika.models.governance.ai.AiActRiskTier;
import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.DatasetAsset;
import org.nasdanika.models.governance.ai.ModelAsset;

import org.nasdanika.models.governance.impl.GovernedImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AI System</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getIntendedUse <em>Intended Use</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getProhibitedUses <em>Prohibited Uses</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getRiskTier <em>Risk Tier</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getActorRole <em>Actor Role</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#isGeneralPurpose <em>General Purpose</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getModels <em>Models</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.AISystemImpl#getDatasets <em>Datasets</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AISystemImpl extends GovernedImpl implements AISystem {
	/**
	 * The default value of the '{@link #getIntendedUse() <em>Intended Use</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntendedUse()
	 * @generated
	 * @ordered
	 */
	protected static final String INTENDED_USE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getRiskTier() <em>Risk Tier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRiskTier()
	 * @generated
	 * @ordered
	 */
	protected static final AiActRiskTier RISK_TIER_EDEFAULT = AiActRiskTier.NOT_ASSESSED;

	/**
	 * The default value of the '{@link #getActorRole() <em>Actor Role</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActorRole()
	 * @generated
	 * @ordered
	 */
	protected static final AiActActorRole ACTOR_ROLE_EDEFAULT = AiActActorRole.PROVIDER;

	/**
	 * The default value of the '{@link #isGeneralPurpose() <em>General Purpose</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isGeneralPurpose()
	 * @generated
	 * @ordered
	 */
	protected static final boolean GENERAL_PURPOSE_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AISystemImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.AI_SYSTEM;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getIntendedUse() {
		return (String)eDynamicGet(AiPackage.AI_SYSTEM__INTENDED_USE, AiPackage.Literals.AI_SYSTEM__INTENDED_USE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIntendedUse(String newIntendedUse) {
		eDynamicSet(AiPackage.AI_SYSTEM__INTENDED_USE, AiPackage.Literals.AI_SYSTEM__INTENDED_USE, newIntendedUse);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<String> getProhibitedUses() {
		return (EList<String>)eDynamicGet(AiPackage.AI_SYSTEM__PROHIBITED_USES, AiPackage.Literals.AI_SYSTEM__PROHIBITED_USES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AiActRiskTier getRiskTier() {
		return (AiActRiskTier)eDynamicGet(AiPackage.AI_SYSTEM__RISK_TIER, AiPackage.Literals.AI_SYSTEM__RISK_TIER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRiskTier(AiActRiskTier newRiskTier) {
		eDynamicSet(AiPackage.AI_SYSTEM__RISK_TIER, AiPackage.Literals.AI_SYSTEM__RISK_TIER, newRiskTier);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AiActActorRole getActorRole() {
		return (AiActActorRole)eDynamicGet(AiPackage.AI_SYSTEM__ACTOR_ROLE, AiPackage.Literals.AI_SYSTEM__ACTOR_ROLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setActorRole(AiActActorRole newActorRole) {
		eDynamicSet(AiPackage.AI_SYSTEM__ACTOR_ROLE, AiPackage.Literals.AI_SYSTEM__ACTOR_ROLE, newActorRole);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isGeneralPurpose() {
		return (Boolean)eDynamicGet(AiPackage.AI_SYSTEM__GENERAL_PURPOSE, AiPackage.Literals.AI_SYSTEM__GENERAL_PURPOSE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGeneralPurpose(boolean newGeneralPurpose) {
		eDynamicSet(AiPackage.AI_SYSTEM__GENERAL_PURPOSE, AiPackage.Literals.AI_SYSTEM__GENERAL_PURPOSE, newGeneralPurpose);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<ModelAsset> getModels() {
		return (EList<ModelAsset>)eDynamicGet(AiPackage.AI_SYSTEM__MODELS, AiPackage.Literals.AI_SYSTEM__MODELS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<DatasetAsset> getDatasets() {
		return (EList<DatasetAsset>)eDynamicGet(AiPackage.AI_SYSTEM__DATASETS, AiPackage.Literals.AI_SYSTEM__DATASETS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AiPackage.AI_SYSTEM__MODELS:
				return ((InternalEList<?>)getModels()).basicRemove(otherEnd, msgs);
			case AiPackage.AI_SYSTEM__DATASETS:
				return ((InternalEList<?>)getDatasets()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.AI_SYSTEM__INTENDED_USE:
				return getIntendedUse();
			case AiPackage.AI_SYSTEM__PROHIBITED_USES:
				return getProhibitedUses();
			case AiPackage.AI_SYSTEM__RISK_TIER:
				return getRiskTier();
			case AiPackage.AI_SYSTEM__ACTOR_ROLE:
				return getActorRole();
			case AiPackage.AI_SYSTEM__GENERAL_PURPOSE:
				return isGeneralPurpose();
			case AiPackage.AI_SYSTEM__MODELS:
				return getModels();
			case AiPackage.AI_SYSTEM__DATASETS:
				return getDatasets();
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
			case AiPackage.AI_SYSTEM__INTENDED_USE:
				setIntendedUse((String)newValue);
				return;
			case AiPackage.AI_SYSTEM__PROHIBITED_USES:
				getProhibitedUses().clear();
				getProhibitedUses().addAll((Collection<? extends String>)newValue);
				return;
			case AiPackage.AI_SYSTEM__RISK_TIER:
				setRiskTier((AiActRiskTier)newValue);
				return;
			case AiPackage.AI_SYSTEM__ACTOR_ROLE:
				setActorRole((AiActActorRole)newValue);
				return;
			case AiPackage.AI_SYSTEM__GENERAL_PURPOSE:
				setGeneralPurpose((Boolean)newValue);
				return;
			case AiPackage.AI_SYSTEM__MODELS:
				getModels().clear();
				getModels().addAll((Collection<? extends ModelAsset>)newValue);
				return;
			case AiPackage.AI_SYSTEM__DATASETS:
				getDatasets().clear();
				getDatasets().addAll((Collection<? extends DatasetAsset>)newValue);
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
			case AiPackage.AI_SYSTEM__INTENDED_USE:
				setIntendedUse(INTENDED_USE_EDEFAULT);
				return;
			case AiPackage.AI_SYSTEM__PROHIBITED_USES:
				getProhibitedUses().clear();
				return;
			case AiPackage.AI_SYSTEM__RISK_TIER:
				setRiskTier(RISK_TIER_EDEFAULT);
				return;
			case AiPackage.AI_SYSTEM__ACTOR_ROLE:
				setActorRole(ACTOR_ROLE_EDEFAULT);
				return;
			case AiPackage.AI_SYSTEM__GENERAL_PURPOSE:
				setGeneralPurpose(GENERAL_PURPOSE_EDEFAULT);
				return;
			case AiPackage.AI_SYSTEM__MODELS:
				getModels().clear();
				return;
			case AiPackage.AI_SYSTEM__DATASETS:
				getDatasets().clear();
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
			case AiPackage.AI_SYSTEM__INTENDED_USE:
				return INTENDED_USE_EDEFAULT == null ? getIntendedUse() != null : !INTENDED_USE_EDEFAULT.equals(getIntendedUse());
			case AiPackage.AI_SYSTEM__PROHIBITED_USES:
				return !getProhibitedUses().isEmpty();
			case AiPackage.AI_SYSTEM__RISK_TIER:
				return getRiskTier() != RISK_TIER_EDEFAULT;
			case AiPackage.AI_SYSTEM__ACTOR_ROLE:
				return getActorRole() != ACTOR_ROLE_EDEFAULT;
			case AiPackage.AI_SYSTEM__GENERAL_PURPOSE:
				return isGeneralPurpose() != GENERAL_PURPOSE_EDEFAULT;
			case AiPackage.AI_SYSTEM__MODELS:
				return !getModels().isEmpty();
			case AiPackage.AI_SYSTEM__DATASETS:
				return !getDatasets().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //AISystemImpl
