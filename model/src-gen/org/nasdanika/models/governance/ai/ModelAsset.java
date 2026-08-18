/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Governed;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Asset</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  A model used by a system: the inventory entry, not the runtime wiring.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.ModelAsset#getProvider <em>Provider</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.ModelAsset#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.ModelAsset#getModality <em>Modality</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.ModelAsset#isOpenWeights <em>Open Weights</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getModelAsset()
 * @model
 * @generated
 */
public interface ModelAsset extends Governed {
	/**
	 * Returns the value of the '<em><b>Provider</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Provider, e.g. anthropic, openai, internal.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Provider</em>' attribute.
	 * @see #setProvider(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getModelAsset_Provider()
	 * @model unique="false"
	 * @generated
	 */
	String getProvider();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ModelAsset#getProvider <em>Provider</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Provider</em>' attribute.
	 * @see #getProvider()
	 * @generated
	 */
	void setProvider(String value);

	/**
	 * Returns the value of the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version</em>' attribute.
	 * @see #setVersion(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getModelAsset_Version()
	 * @model unique="false"
	 * @generated
	 */
	String getVersion();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ModelAsset#getVersion <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version</em>' attribute.
	 * @see #getVersion()
	 * @generated
	 */
	void setVersion(String value);

	/**
	 * Returns the value of the '<em><b>Modality</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Modality or task, e.g. text generation, classification, embedding.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Modality</em>' attribute.
	 * @see #setModality(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getModelAsset_Modality()
	 * @model unique="false"
	 * @generated
	 */
	String getModality();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ModelAsset#getModality <em>Modality</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Modality</em>' attribute.
	 * @see #getModality()
	 * @generated
	 */
	void setModality(String value);

	/**
	 * Returns the value of the '<em><b>Open Weights</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Open Weights</em>' attribute.
	 * @see #setOpenWeights(boolean)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getModelAsset_OpenWeights()
	 * @model unique="false"
	 * @generated
	 */
	boolean isOpenWeights();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ModelAsset#isOpenWeights <em>Open Weights</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Open Weights</em>' attribute.
	 * @see #isOpenWeights()
	 * @generated
	 */
	void setOpenWeights(boolean value);

} // ModelAsset
