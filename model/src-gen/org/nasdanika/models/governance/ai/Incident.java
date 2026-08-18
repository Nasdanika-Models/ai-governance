/**
 */
package org.nasdanika.models.governance.ai;

import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.models.governance.Control;
import org.nasdanika.models.governance.Level;

import org.nasdanika.models.nxcore.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Incident</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * An AI incident or serious malfunction: the record behind EU AI Act
 * serious-incident reporting and internal post-mortems.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#getOccurred <em>Occurred</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#getSeverity <em>Severity</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#getStatus <em>Status</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#getSystem <em>System</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#isReportable <em>Reportable</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.Incident#getCorrectiveActions <em>Corrective Actions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident()
 * @model
 * @generated
 */
public interface Incident extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Occurred</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Occurred</em>' attribute.
	 * @see #setOccurred(Date)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_Occurred()
	 * @model unique="false"
	 * @generated
	 */
	Date getOccurred();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Incident#getOccurred <em>Occurred</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Occurred</em>' attribute.
	 * @see #getOccurred()
	 * @generated
	 */
	void setOccurred(Date value);

	/**
	 * Returns the value of the '<em><b>Severity</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.Level}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Severity</em>' attribute.
	 * @see org.nasdanika.models.governance.Level
	 * @see #setSeverity(Level)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_Severity()
	 * @model unique="false"
	 * @generated
	 */
	Level getSeverity();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Incident#getSeverity <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Severity</em>' attribute.
	 * @see org.nasdanika.models.governance.Level
	 * @see #getSeverity()
	 * @generated
	 */
	void setSeverity(Level value);

	/**
	 * Returns the value of the '<em><b>Status</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.governance.ai.IncidentStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Status</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.IncidentStatus
	 * @see #setStatus(IncidentStatus)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_Status()
	 * @model unique="false"
	 * @generated
	 */
	IncidentStatus getStatus();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Incident#getStatus <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Status</em>' attribute.
	 * @see org.nasdanika.models.governance.ai.IncidentStatus
	 * @see #getStatus()
	 * @generated
	 */
	void setStatus(IncidentStatus value);

	/**
	 * Returns the value of the '<em><b>System</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>System</em>' reference.
	 * @see #setSystem(AISystem)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_System()
	 * @model
	 * @generated
	 */
	AISystem getSystem();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Incident#getSystem <em>System</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>System</em>' reference.
	 * @see #getSystem()
	 * @generated
	 */
	void setSystem(AISystem value);

	/**
	 * Returns the value of the '<em><b>Reportable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Reportable to a regulator, e.g. EU AI Act Art. 73.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Reportable</em>' attribute.
	 * @see #setReportable(boolean)
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_Reportable()
	 * @model unique="false"
	 * @generated
	 */
	boolean isReportable();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.governance.ai.Incident#isReportable <em>Reportable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reportable</em>' attribute.
	 * @see #isReportable()
	 * @generated
	 */
	void setReportable(boolean value);

	/**
	 * Returns the value of the '<em><b>Corrective Actions</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.models.governance.Control}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Corrective controls introduced or strengthened in response.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Corrective Actions</em>' reference list.
	 * @see org.nasdanika.models.governance.ai.AiPackage#getIncident_CorrectiveActions()
	 * @model
	 * @generated
	 */
	EList<Control> getCorrectiveActions();

} // Incident
