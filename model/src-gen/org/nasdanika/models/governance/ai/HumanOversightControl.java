/**
 */
package org.nasdanika.models.governance.ai;

import org.nasdanika.models.governance.Control;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Human Oversight Control</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  Human oversight as a typed control (EU AI Act Art. 14, AI RMF MANAGE).
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.HumanOversightControl#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getHumanOversightControl()
 * @model
 * @generated
 */
public interface HumanOversightControl extends Control {
	/**
	 * Returns the value of the '<em><b>Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.OversightMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mode</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.OversightMode
	 * @see #setMode(OversightMode)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getHumanOversightControl_Mode()
	 * @model unique="false"
	 * @generated
	 */
	OversightMode getMode();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.HumanOversightControl#getMode <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mode</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.OversightMode
	 * @see #getMode()
	 * @generated
	 */
	void setMode(OversightMode value);

} // HumanOversightControl
