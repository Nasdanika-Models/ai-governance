/**
 */
package org.nasdanika.models.governance.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Risk Category</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 *  ---- AI risk taxonomy ----
 * <!-- end-model-doc -->
 * @see org.nasdanika.models.governance.ai.AiPackage#getAiRiskCategory()
 * @model
 * @generated
 */
public enum AiRiskCategory implements Enumerator {
	/**
	 * The '<em><b>BIAS DISCRIMINATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BIAS_DISCRIMINATION_VALUE
	 * @generated
	 * @ordered
	 */
	BIAS_DISCRIMINATION(0, "BIAS_DISCRIMINATION", "BIAS_DISCRIMINATION"),

	/**
	 * The '<em><b>PRIVACY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRIVACY_VALUE
	 * @generated
	 * @ordered
	 */
	PRIVACY(0, "PRIVACY", "PRIVACY"),

	/**
	 * The '<em><b>SECURITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Prompt injection, data exfiltration, model theft, supply chain.
	 * <!-- end-model-doc -->
	 * @see #SECURITY_VALUE
	 * @generated
	 * @ordered
	 */
	SECURITY(0, "SECURITY", "SECURITY"),

	/**
	 * The '<em><b>HALLUCINATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HALLUCINATION_VALUE
	 * @generated
	 * @ordered
	 */
	HALLUCINATION(0, "HALLUCINATION", "HALLUCINATION"),

	/**
	 * The '<em><b>TOXICITY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOXICITY_VALUE
	 * @generated
	 * @ordered
	 */
	TOXICITY(0, "TOXICITY", "TOXICITY"),

	/**
	 * The '<em><b>IP COPYRIGHT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #IP_COPYRIGHT_VALUE
	 * @generated
	 * @ordered
	 */
	IP_COPYRIGHT(0, "IP_COPYRIGHT", "IP_COPYRIGHT"),

	/**
	 * The '<em><b>TRANSPARENCY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Users unaware they interact with or are affected by AI.
	 * <!-- end-model-doc -->
	 * @see #TRANSPARENCY_VALUE
	 * @generated
	 * @ordered
	 */
	TRANSPARENCY(0, "TRANSPARENCY", "TRANSPARENCY"),

	/**
	 * The '<em><b>SAFETY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SAFETY_VALUE
	 * @generated
	 * @ordered
	 */
	SAFETY(0, "SAFETY", "SAFETY"),

	/**
	 * The '<em><b>DRIFT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Silent degradation of model or data over time.
	 * <!-- end-model-doc -->
	 * @see #DRIFT_VALUE
	 * @generated
	 * @ordered
	 */
	DRIFT(0, "DRIFT", "DRIFT"),

	/**
	 * The '<em><b>MISUSE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Deliberate use outside the intended purpose.
	 * <!-- end-model-doc -->
	 * @see #MISUSE_VALUE
	 * @generated
	 * @ordered
	 */
	MISUSE(0, "MISUSE", "MISUSE"),

	/**
	 * The '<em><b>OVERRELIANCE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Excessive delegation to agents; rubber-stamped oversight.
	 * <!-- end-model-doc -->
	 * @see #OVERRELIANCE_VALUE
	 * @generated
	 * @ordered
	 */
	OVERRELIANCE(0, "OVERRELIANCE", "OVERRELIANCE");

	/**
	 * The '<em><b>BIAS DISCRIMINATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BIAS_DISCRIMINATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int BIAS_DISCRIMINATION_VALUE = 0;

	/**
	 * The '<em><b>PRIVACY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRIVACY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PRIVACY_VALUE = 0;

	/**
	 * The '<em><b>SECURITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Prompt injection, data exfiltration, model theft, supply chain.
	 * <!-- end-model-doc -->
	 * @see #SECURITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SECURITY_VALUE = 0;

	/**
	 * The '<em><b>HALLUCINATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HALLUCINATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HALLUCINATION_VALUE = 0;

	/**
	 * The '<em><b>TOXICITY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOXICITY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TOXICITY_VALUE = 0;

	/**
	 * The '<em><b>IP COPYRIGHT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #IP_COPYRIGHT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int IP_COPYRIGHT_VALUE = 0;

	/**
	 * The '<em><b>TRANSPARENCY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Users unaware they interact with or are affected by AI.
	 * <!-- end-model-doc -->
	 * @see #TRANSPARENCY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TRANSPARENCY_VALUE = 0;

	/**
	 * The '<em><b>SAFETY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SAFETY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SAFETY_VALUE = 0;

	/**
	 * The '<em><b>DRIFT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Silent degradation of model or data over time.
	 * <!-- end-model-doc -->
	 * @see #DRIFT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int DRIFT_VALUE = 0;

	/**
	 * The '<em><b>MISUSE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Deliberate use outside the intended purpose.
	 * <!-- end-model-doc -->
	 * @see #MISUSE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int MISUSE_VALUE = 0;

	/**
	 * The '<em><b>OVERRELIANCE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Excessive delegation to agents; rubber-stamped oversight.
	 * <!-- end-model-doc -->
	 * @see #OVERRELIANCE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OVERRELIANCE_VALUE = 0;

	/**
	 * An array of all the '<em><b>Risk Category</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final AiRiskCategory[] VALUES_ARRAY =
		new AiRiskCategory[] {
			BIAS_DISCRIMINATION,
			PRIVACY,
			SECURITY,
			HALLUCINATION,
			TOXICITY,
			IP_COPYRIGHT,
			TRANSPARENCY,
			SAFETY,
			DRIFT,
			MISUSE,
			OVERRELIANCE,
		};

	/**
	 * A public read-only list of all the '<em><b>Risk Category</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<AiRiskCategory> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Risk Category</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static AiRiskCategory get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			AiRiskCategory result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Risk Category</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static AiRiskCategory getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			AiRiskCategory result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Risk Category</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static AiRiskCategory get(int value) {
		switch (value) {
			case BIAS_DISCRIMINATION_VALUE: return BIAS_DISCRIMINATION;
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
	private AiRiskCategory(int value, String name, String literal) {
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
	
} //AiRiskCategory
