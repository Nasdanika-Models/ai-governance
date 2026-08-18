/**
 */
package org.nasdanika.models.governance.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Impact Assessment Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 *  ---- Impact assessments ----
 * <!-- end-model-doc -->
 * @see org.nasdanika.models.governance.ai.AiPackage#getImpactAssessmentKind()
 * @model
 * @generated
 */
public enum ImpactAssessmentKind implements Enumerator {
	/**
	 * The '<em><b>AI IMPACT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Algorithmic / AI impact assessment.
	 * <!-- end-model-doc -->
	 * @see #AI_IMPACT_VALUE
	 * @generated
	 * @ordered
	 */
	AI_IMPACT(0, "AI_IMPACT", "AI_IMPACT"),

	/**
	 * The '<em><b>DATA PROTECTION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Data protection impact assessment (GDPR Art. 35).
	 * <!-- end-model-doc -->
	 * @see #DATA_PROTECTION_VALUE
	 * @generated
	 * @ordered
	 */
	DATA_PROTECTION(0, "DATA_PROTECTION", "DATA_PROTECTION"),

	/**
	 * The '<em><b>FUNDAMENTAL RIGHTS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Fundamental rights impact assessment (EU AI Act Art. 27).
	 * <!-- end-model-doc -->
	 * @see #FUNDAMENTAL_RIGHTS_VALUE
	 * @generated
	 * @ordered
	 */
	FUNDAMENTAL_RIGHTS(0, "FUNDAMENTAL_RIGHTS", "FUNDAMENTAL_RIGHTS");

	/**
	 * The '<em><b>AI IMPACT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Algorithmic / AI impact assessment.
	 * <!-- end-model-doc -->
	 * @see #AI_IMPACT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AI_IMPACT_VALUE = 0;

	/**
	 * The '<em><b>DATA PROTECTION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Data protection impact assessment (GDPR Art. 35).
	 * <!-- end-model-doc -->
	 * @see #DATA_PROTECTION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int DATA_PROTECTION_VALUE = 0;

	/**
	 * The '<em><b>FUNDAMENTAL RIGHTS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Fundamental rights impact assessment (EU AI Act Art. 27).
	 * <!-- end-model-doc -->
	 * @see #FUNDAMENTAL_RIGHTS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int FUNDAMENTAL_RIGHTS_VALUE = 0;

	/**
	 * An array of all the '<em><b>Impact Assessment Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ImpactAssessmentKind[] VALUES_ARRAY =
		new ImpactAssessmentKind[] {
			AI_IMPACT,
			DATA_PROTECTION,
			FUNDAMENTAL_RIGHTS,
		};

	/**
	 * A public read-only list of all the '<em><b>Impact Assessment Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ImpactAssessmentKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Impact Assessment Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ImpactAssessmentKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ImpactAssessmentKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Impact Assessment Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ImpactAssessmentKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ImpactAssessmentKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Impact Assessment Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ImpactAssessmentKind get(int value) {
		switch (value) {
			case AI_IMPACT_VALUE: return AI_IMPACT;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private ImpactAssessmentKind(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //ImpactAssessmentKind
