/**
 */
package org.nasdanika.models.governance.ai.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.DatasetAsset;

import org.nasdanika.models.governance.impl.GovernedImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Dataset Asset</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.DatasetAssetImpl#getProvenance <em>Provenance</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.DatasetAssetImpl#isPersonalData <em>Personal Data</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.DatasetAssetImpl#getLicense <em>License</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DatasetAssetImpl extends GovernedImpl implements DatasetAsset {
	/**
	 * The default value of the '{@link #getProvenance() <em>Provenance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProvenance()
	 * @generated
	 * @ordered
	 */
	protected static final String PROVENANCE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isPersonalData() <em>Personal Data</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isPersonalData()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PERSONAL_DATA_EDEFAULT = false;

	/**
	 * The default value of the '{@link #getLicense() <em>License</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLicense()
	 * @generated
	 * @ordered
	 */
	protected static final String LICENSE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DatasetAssetImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.DATASET_ASSET;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getProvenance() {
		return (String)eDynamicGet(AiPackage.DATASET_ASSET__PROVENANCE, AiPackage.Literals.DATASET_ASSET__PROVENANCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProvenance(String newProvenance) {
		eDynamicSet(AiPackage.DATASET_ASSET__PROVENANCE, AiPackage.Literals.DATASET_ASSET__PROVENANCE, newProvenance);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isPersonalData() {
		return (Boolean)eDynamicGet(AiPackage.DATASET_ASSET__PERSONAL_DATA, AiPackage.Literals.DATASET_ASSET__PERSONAL_DATA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPersonalData(boolean newPersonalData) {
		eDynamicSet(AiPackage.DATASET_ASSET__PERSONAL_DATA, AiPackage.Literals.DATASET_ASSET__PERSONAL_DATA, newPersonalData);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLicense() {
		return (String)eDynamicGet(AiPackage.DATASET_ASSET__LICENSE, AiPackage.Literals.DATASET_ASSET__LICENSE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLicense(String newLicense) {
		eDynamicSet(AiPackage.DATASET_ASSET__LICENSE, AiPackage.Literals.DATASET_ASSET__LICENSE, newLicense);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.DATASET_ASSET__PROVENANCE:
				return getProvenance();
			case AiPackage.DATASET_ASSET__PERSONAL_DATA:
				return isPersonalData();
			case AiPackage.DATASET_ASSET__LICENSE:
				return getLicense();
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
			case AiPackage.DATASET_ASSET__PROVENANCE:
				setProvenance((String)newValue);
				return;
			case AiPackage.DATASET_ASSET__PERSONAL_DATA:
				setPersonalData((Boolean)newValue);
				return;
			case AiPackage.DATASET_ASSET__LICENSE:
				setLicense((String)newValue);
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
			case AiPackage.DATASET_ASSET__PROVENANCE:
				setProvenance(PROVENANCE_EDEFAULT);
				return;
			case AiPackage.DATASET_ASSET__PERSONAL_DATA:
				setPersonalData(PERSONAL_DATA_EDEFAULT);
				return;
			case AiPackage.DATASET_ASSET__LICENSE:
				setLicense(LICENSE_EDEFAULT);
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
			case AiPackage.DATASET_ASSET__PROVENANCE:
				return PROVENANCE_EDEFAULT == null ? getProvenance() != null : !PROVENANCE_EDEFAULT.equals(getProvenance());
			case AiPackage.DATASET_ASSET__PERSONAL_DATA:
				return isPersonalData() != PERSONAL_DATA_EDEFAULT;
			case AiPackage.DATASET_ASSET__LICENSE:
				return LICENSE_EDEFAULT == null ? getLicense() != null : !LICENSE_EDEFAULT.equals(getLicense());
		}
		return super.eIsSet(featureID);
	}

} //DatasetAssetImpl
