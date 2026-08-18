/**
 */
package org.nasdanika.models.governance.ai;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.models.governance.Assessment;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Impact Assessment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * An impact assessment as a specialized assessment: same findings and
 * evidence mechanics, plus the affected-stakeholder view that
 * distinguishes impact assessments from audits.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.ImpactAssessment#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.ImpactAssessment#getStakeholders <em>Stakeholders</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getImpactAssessment()
 * @model
 * @generated
 */
public interface ImpactAssessment extends Assessment {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.ImpactAssessmentKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessmentKind
	 * @see #setKind(ImpactAssessmentKind)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getImpactAssessment_Kind()
	 * @model unique="false"
	 * @generated
	 */
	ImpactAssessmentKind getKind();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.ImpactAssessment#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.ImpactAssessmentKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(ImpactAssessmentKind value);

	/**
	 * Returns the value of the '<em><b>Stakeholders</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Affected stakeholder groups: applicants, employees, minors, the public.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stakeholders</em>' attribute list.
	 * @see org.nasdanika.models.governance.ai.AiPackage#getImpactAssessment_Stakeholders()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getStakeholders();

} // ImpactAssessment
