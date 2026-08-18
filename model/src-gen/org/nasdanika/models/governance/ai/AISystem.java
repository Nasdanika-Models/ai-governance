/**
 */
package org.nasdanika.models.governance.ai;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.models.governance.Governed;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AI System</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * An AI system as a governed element: the unit that regulators, risk
 * registers, and inventories talk about. Composition of the system
 * (agents, models, tools, MCP servers) belongs to the agent and MCP
 * models; those elements are themselves governable.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getIntendedUse <em>Intended Use</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getProhibitedUses <em>Prohibited Uses</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getRiskTier <em>Risk Tier</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getActorRole <em>Actor Role</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#isGeneralPurpose <em>General Purpose</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getModels <em>Models</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.AISystem#getDatasets <em>Datasets</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem()
 * @model
 * @generated
 */
public interface AISystem extends Governed {
	/**
	 * Returns the value of the '<em><b>Intended Use</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Markdown statement of purpose and intended use.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Intended Use</em>' attribute.
	 * @see #setIntendedUse(String)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_IntendedUse()
	 * @model unique="false"
	 * @generated
	 */
	String getIntendedUse();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.AISystem#getIntendedUse <em>Intended Use</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Intended Use</em>' attribute.
	 * @see #getIntendedUse()
	 * @generated
	 */
	void setIntendedUse(String value);

	/**
	 * Returns the value of the '<em><b>Prohibited Uses</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Uses explicitly out of scope; misuse boundary.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Prohibited Uses</em>' attribute list.
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_ProhibitedUses()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getProhibitedUses();

	/**
	 * Returns the value of the '<em><b>Risk Tier</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.AiActRiskTier}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Risk Tier</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiActRiskTier
	 * @see #setRiskTier(AiActRiskTier)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_RiskTier()
	 * @model unique="false"
	 * @generated
	 */
	AiActRiskTier getRiskTier();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.AISystem#getRiskTier <em>Risk Tier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Risk Tier</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiActRiskTier
	 * @see #getRiskTier()
	 * @generated
	 */
	void setRiskTier(AiActRiskTier value);

	/**
	 * Returns the value of the '<em><b>Actor Role</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.AiActActorRole}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actor Role</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiActActorRole
	 * @see #setActorRole(AiActActorRole)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_ActorRole()
	 * @model unique="false"
	 * @generated
	 */
	AiActActorRole getActorRole();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.AISystem#getActorRole <em>Actor Role</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Actor Role</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.AiActActorRole
	 * @see #getActorRole()
	 * @generated
	 */
	void setActorRole(AiActActorRole value);

	/**
	 * Returns the value of the '<em><b>General Purpose</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  General-purpose AI model obligations may apply.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>General Purpose</em>' attribute.
	 * @see #setGeneralPurpose(boolean)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_GeneralPurpose()
	 * @model unique="false"
	 * @generated
	 */
	boolean isGeneralPurpose();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.AISystem#isGeneralPurpose <em>General Purpose</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>General Purpose</em>' attribute.
	 * @see #isGeneralPurpose()
	 * @generated
	 */
	void setGeneralPurpose(boolean value);

	/**
	 * Returns the value of the '<em><b>Models</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.governance.ai.ModelAsset}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Models</em>' containment reference list.
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_Models()
	 * @model containment="true"
	 * @generated
	 */
	EList<ModelAsset> getModels();

	/**
	 * Returns the value of the '<em><b>Datasets</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.governance.ai.DatasetAsset}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Datasets</em>' containment reference list.
	 * @see org.nasdanika.models.governance.ai.AiPackage#getAISystem_Datasets()
	 * @model containment="true"
	 * @generated
	 */
	EList<DatasetAsset> getDatasets();

} // AISystem
