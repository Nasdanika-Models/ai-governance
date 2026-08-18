/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Evidence;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Card</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  ---- AI-typed evidence ----
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.ModelCard#getFormat <em>Format</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getModelCard()
 * @model
 * @generated
 */
public interface ModelCard extends Evidence {
	/**
	 * Returns the value of the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Format</em>' attribute.
	 * @see #setFormat(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getModelCard_Format()
	 * @model unique="false"
	 * @generated
	 */
	String getFormat();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ModelCard#getFormat <em>Format</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format</em>' attribute.
	 * @see #getFormat()
	 * @generated
	 */
	void setFormat(String value);

} // ModelCard
