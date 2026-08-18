/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.ModelAsset;

import org.nasdanika.models.governance.impl.GovernedImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model Asset</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl#getProvider <em>Provider</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl#getModality <em>Modality</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.ModelAssetImpl#isOpenWeights <em>Open Weights</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelAssetImpl extends GovernedImpl implements ModelAsset {
	/**
	 * The default value of the '{@link #getProvider() <em>Provider</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProvider()
	 * @generated
	 * @ordered
	 */
	protected static final String PROVIDER_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getVersion() <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersion()
	 * @generated
	 * @ordered
	 */
	protected static final String VERSION_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getModality() <em>Modality</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModality()
	 * @generated
	 * @ordered
	 */
	protected static final String MODALITY_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isOpenWeights() <em>Open Weights</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOpenWeights()
	 * @generated
	 * @ordered
	 */
	protected static final boolean OPEN_WEIGHTS_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelAssetImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.MODEL_ASSET;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getProvider() {
		return (String)eDynamicGet(AiPackage.MODEL_ASSET__PROVIDER, AiPackage.Literals.MODEL_ASSET__PROVIDER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProvider(String newProvider) {
		eDynamicSet(AiPackage.MODEL_ASSET__PROVIDER, AiPackage.Literals.MODEL_ASSET__PROVIDER, newProvider);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getVersion() {
		return (String)eDynamicGet(AiPackage.MODEL_ASSET__VERSION, AiPackage.Literals.MODEL_ASSET__VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVersion(String newVersion) {
		eDynamicSet(AiPackage.MODEL_ASSET__VERSION, AiPackage.Literals.MODEL_ASSET__VERSION, newVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getModality() {
		return (String)eDynamicGet(AiPackage.MODEL_ASSET__MODALITY, AiPackage.Literals.MODEL_ASSET__MODALITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setModality(String newModality) {
		eDynamicSet(AiPackage.MODEL_ASSET__MODALITY, AiPackage.Literals.MODEL_ASSET__MODALITY, newModality);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isOpenWeights() {
		return (Boolean)eDynamicGet(AiPackage.MODEL_ASSET__OPEN_WEIGHTS, AiPackage.Literals.MODEL_ASSET__OPEN_WEIGHTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOpenWeights(boolean newOpenWeights) {
		eDynamicSet(AiPackage.MODEL_ASSET__OPEN_WEIGHTS, AiPackage.Literals.MODEL_ASSET__OPEN_WEIGHTS, newOpenWeights);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.MODEL_ASSET__PROVIDER:
				return getProvider();
			case AiPackage.MODEL_ASSET__VERSION:
				return getVersion();
			case AiPackage.MODEL_ASSET__MODALITY:
				return getModality();
			case AiPackage.MODEL_ASSET__OPEN_WEIGHTS:
				return isOpenWeights();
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
			case AiPackage.MODEL_ASSET__PROVIDER:
				setProvider((String)newValue);
				return;
			case AiPackage.MODEL_ASSET__VERSION:
				setVersion((String)newValue);
				return;
			case AiPackage.MODEL_ASSET__MODALITY:
				setModality((String)newValue);
				return;
			case AiPackage.MODEL_ASSET__OPEN_WEIGHTS:
				setOpenWeights((Boolean)newValue);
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
			case AiPackage.MODEL_ASSET__PROVIDER:
				setProvider(PROVIDER_EDEFAULT);
				return;
			case AiPackage.MODEL_ASSET__VERSION:
				setVersion(VERSION_EDEFAULT);
				return;
			case AiPackage.MODEL_ASSET__MODALITY:
				setModality(MODALITY_EDEFAULT);
				return;
			case AiPackage.MODEL_ASSET__OPEN_WEIGHTS:
				setOpenWeights(OPEN_WEIGHTS_EDEFAULT);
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
			case AiPackage.MODEL_ASSET__PROVIDER:
				return PROVIDER_EDEFAULT == null ? getProvider() != null : !PROVIDER_EDEFAULT.equals(getProvider());
			case AiPackage.MODEL_ASSET__VERSION:
				return VERSION_EDEFAULT == null ? getVersion() != null : !VERSION_EDEFAULT.equals(getVersion());
			case AiPackage.MODEL_ASSET__MODALITY:
				return MODALITY_EDEFAULT == null ? getModality() != null : !MODALITY_EDEFAULT.equals(getModality());
			case AiPackage.MODEL_ASSET__OPEN_WEIGHTS:
				return isOpenWeights() != OPEN_WEIGHTS_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ModelAssetImpl
