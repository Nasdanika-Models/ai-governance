/**
 */
package org.nasdanika.models.governance.ai.impl;

import java.util.Collection;
import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.governance.Control;
import org.nasdanika.models.governance.Level;

import org.nasdanika.models.governance.ai.AISystem;
import org.nasdanika.models.governance.ai.AiPackage;
import org.nasdanika.models.governance.ai.Incident;
import org.nasdanika.models.governance.ai.IncidentStatus;

import org.nasdanika.models.nxcore.impl.ModelElementImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Incident</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#getOccurred <em>Occurred</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#getSeverity <em>Severity</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#getStatus <em>Status</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#getSystem <em>System</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#isReportable <em>Reportable</em>}</li>
 *   <li>{@link org.nasdanika.models.governance.ai.impl.IncidentImpl#getCorrectiveActions <em>Corrective Actions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class IncidentImpl extends ModelElementImpl implements Incident {
	/**
	 * The default value of the '{@link #getOccurred() <em>Occurred</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOccurred()
	 * @generated
	 * @ordered
	 */
	protected static final Date OCCURRED_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getSeverity() <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverity()
	 * @generated
	 * @ordered
	 */
	protected static final Level SEVERITY_EDEFAULT = Level.VERY_LOW;

	/**
	 * The default value of the '{@link #getStatus() <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatus()
	 * @generated
	 * @ordered
	 */
	protected static final IncidentStatus STATUS_EDEFAULT = IncidentStatus.REPORTED;

	/**
	 * The default value of the '{@link #isReportable() <em>Reportable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReportable()
	 * @generated
	 * @ordered
	 */
	protected static final boolean REPORTABLE_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected IncidentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AiPackage.Literals.INCIDENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getOccurred() {
		return (Date)eDynamicGet(AiPackage.INCIDENT__OCCURRED, AiPackage.Literals.INCIDENT__OCCURRED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOccurred(Date newOccurred) {
		eDynamicSet(AiPackage.INCIDENT__OCCURRED, AiPackage.Literals.INCIDENT__OCCURRED, newOccurred);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Level getSeverity() {
		return (Level)eDynamicGet(AiPackage.INCIDENT__SEVERITY, AiPackage.Literals.INCIDENT__SEVERITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeverity(Level newSeverity) {
		eDynamicSet(AiPackage.INCIDENT__SEVERITY, AiPackage.Literals.INCIDENT__SEVERITY, newSeverity);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public IncidentStatus getStatus() {
		return (IncidentStatus)eDynamicGet(AiPackage.INCIDENT__STATUS, AiPackage.Literals.INCIDENT__STATUS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStatus(IncidentStatus newStatus) {
		eDynamicSet(AiPackage.INCIDENT__STATUS, AiPackage.Literals.INCIDENT__STATUS, newStatus);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AISystem getSystem() {
		return (AISystem)eDynamicGet(AiPackage.INCIDENT__SYSTEM, AiPackage.Literals.INCIDENT__SYSTEM, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AISystem basicGetSystem() {
		return (AISystem)eDynamicGet(AiPackage.INCIDENT__SYSTEM, AiPackage.Literals.INCIDENT__SYSTEM, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSystem(AISystem newSystem) {
		eDynamicSet(AiPackage.INCIDENT__SYSTEM, AiPackage.Literals.INCIDENT__SYSTEM, newSystem);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isReportable() {
		return (Boolean)eDynamicGet(AiPackage.INCIDENT__REPORTABLE, AiPackage.Literals.INCIDENT__REPORTABLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReportable(boolean newReportable) {
		eDynamicSet(AiPackage.INCIDENT__REPORTABLE, AiPackage.Literals.INCIDENT__REPORTABLE, newReportable);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Control> getCorrectiveActions() {
		return (EList<Control>)eDynamicGet(AiPackage.INCIDENT__CORRECTIVE_ACTIONS, AiPackage.Literals.INCIDENT__CORRECTIVE_ACTIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AiPackage.INCIDENT__OCCURRED:
				return getOccurred();
			case AiPackage.INCIDENT__SEVERITY:
				return getSeverity();
			case AiPackage.INCIDENT__STATUS:
				return getStatus();
			case AiPackage.INCIDENT__SYSTEM:
				if (resolve) return getSystem();
				return basicGetSystem();
			case AiPackage.INCIDENT__REPORTABLE:
				return isReportable();
			case AiPackage.INCIDENT__CORRECTIVE_ACTIONS:
				return getCorrectiveActions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AiPackage.INCIDENT__OCCURRED:
				setOccurred((Date)newValue);
				return;
			case AiPackage.INCIDENT__SEVERITY:
				setSeverity((Level)newValue);
				return;
			case AiPackage.INCIDENT__STATUS:
				setStatus((IncidentStatus)newValue);
				return;
			case AiPackage.INCIDENT__SYSTEM:
				setSystem((AISystem)newValue);
				return;
			case AiPackage.INCIDENT__REPORTABLE:
				setReportable((Boolean)newValue);
				return;
			case AiPackage.INCIDENT__CORRECTIVE_ACTIONS:
				getCorrectiveActions().clear();
				getCorrectiveActions().addAll((Collection<? extends Control>)newValue);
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
			case AiPackage.INCIDENT__OCCURRED:
				setOccurred(OCCURRED_EDEFAULT);
				return;
			case AiPackage.INCIDENT__SEVERITY:
				setSeverity(SEVERITY_EDEFAULT);
				return;
			case AiPackage.INCIDENT__STATUS:
				setStatus(STATUS_EDEFAULT);
				return;
			case AiPackage.INCIDENT__SYSTEM:
				setSystem((AISystem)null);
				return;
			case AiPackage.INCIDENT__REPORTABLE:
				setReportable(REPORTABLE_EDEFAULT);
				return;
			case AiPackage.INCIDENT__CORRECTIVE_ACTIONS:
				getCorrectiveActions().clear();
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
			case AiPackage.INCIDENT__OCCURRED:
				return OCCURRED_EDEFAULT == null ? getOccurred() != null : !OCCURRED_EDEFAULT.equals(getOccurred());
			case AiPackage.INCIDENT__SEVERITY:
				return getSeverity() != SEVERITY_EDEFAULT;
			case AiPackage.INCIDENT__STATUS:
				return getStatus() != STATUS_EDEFAULT;
			case AiPackage.INCIDENT__SYSTEM:
				return basicGetSystem() != null;
			case AiPackage.INCIDENT__REPORTABLE:
				return isReportable() != REPORTABLE_EDEFAULT;
			case AiPackage.INCIDENT__CORRECTIVE_ACTIONS:
				return !getCorrectiveActions().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //IncidentImpl
