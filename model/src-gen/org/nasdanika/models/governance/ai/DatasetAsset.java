/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Governed;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dataset Asset</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  A dataset used for training, tuning, evaluation, or retrieval.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.DatasetAsset#getProvenance <em>Provenance</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.DatasetAsset#isPersonalData <em>Personal Data</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.DatasetAsset#getLicense <em>License</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getDatasetAsset()
 * @model
 * @generated
 */
public interface DatasetAsset extends Governed {
	/**
	 * Returns the value of the '<em><b>Provenance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Markdown provenance: origin, collection method, transformations.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Provenance</em>' attribute.
	 * @see #setProvenance(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getDatasetAsset_Provenance()
	 * @model unique="false"
	 * @generated
	 */
	String getProvenance();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.DatasetAsset#getProvenance <em>Provenance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Provenance</em>' attribute.
	 * @see #getProvenance()
	 * @generated
	 */
	void setProvenance(String value);

	/**
	 * Returns the value of the '<em><b>Personal Data</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Personal Data</em>' attribute.
	 * @see #setPersonalData(boolean)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getDatasetAsset_PersonalData()
	 * @model unique="false"
	 * @generated
	 */
	boolean isPersonalData();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.DatasetAsset#isPersonalData <em>Personal Data</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Personal Data</em>' attribute.
	 * @see #isPersonalData()
	 * @generated
	 */
	void setPersonalData(boolean value);

	/**
	 * Returns the value of the '<em><b>License</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>License</em>' attribute.
	 * @see #setLicense(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getDatasetAsset_License()
	 * @model unique="false"
	 * @generated
	 */
	String getLicense();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.DatasetAsset#getLicense <em>License</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>License</em>' attribute.
	 * @see #getLicense()
	 * @generated
	 */
	void setLicense(String value);

} // DatasetAsset
