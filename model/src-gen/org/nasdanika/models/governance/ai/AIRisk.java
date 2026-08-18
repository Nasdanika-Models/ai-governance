/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Risk;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AI Risk</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.AIRisk#getAiCategory <em>Ai Category</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getAIRisk()
 * @model
 * @generated
 */
public interface AIRisk extends Risk {
	/**
	 * Returns the value of the '<em><b>Ai Category</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.AiRiskCategory}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ai Category</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiRiskCategory
	 * @see #setAiCategory(AiRiskCategory)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAIRisk_AiCategory()
	 * @model unique="false"
	 * @generated
	 */
	AiRiskCategory getAiCategory();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.AIRisk#getAiCategory <em>Ai Category</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ai Category</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiRiskCategory
	 * @see #getAiCategory()
	 * @generated
	 */
	void setAiCategory(AiRiskCategory value);

} // AIRisk
