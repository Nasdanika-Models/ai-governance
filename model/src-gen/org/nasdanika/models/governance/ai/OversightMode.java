/**
 */
package org.nasdanika.models.governance.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Oversight Mode</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 *  ---- Human oversight ----
 * <!-- end-model-doc -->
 * @see org.nasdanika.models.governance.ai.AiPackage#getOversightMode()
 * @model
 * @generated
 */
public enum OversightMode implements Enumerator {
	/**
	 * The '<em><b>HUMAN IN THE LOOP</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human approves each consequential action before it takes effect.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_IN_THE_LOOP_VALUE
	 * @generated
	 * @ordered
	 */
	HUMAN_IN_THE_LOOP(0, "HUMAN_IN_THE_LOOP", "HUMAN_IN_THE_LOOP"),

	/**
	 * The '<em><b>HUMAN ON THE LOOP</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human monitors and can intervene; actions proceed by default.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_ON_THE_LOOP_VALUE
	 * @generated
	 * @ordered
	 */
	HUMAN_ON_THE_LOOP(0, "HUMAN_ON_THE_LOOP", "HUMAN_ON_THE_LOOP"),

	/**
	 * The '<em><b>HUMAN IN COMMAND</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human retains overall authority: kill switch, scope changes.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_IN_COMMAND_VALUE
	 * @generated
	 * @ordered
	 */
	HUMAN_IN_COMMAND(0, "HUMAN_IN_COMMAND", "HUMAN_IN_COMMAND");

	/**
	 * The '<em><b>HUMAN IN THE LOOP</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human approves each consequential action before it takes effect.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_IN_THE_LOOP
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HUMAN_IN_THE_LOOP_VALUE = 0;

	/**
	 * The '<em><b>HUMAN ON THE LOOP</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human monitors and can intervene; actions proceed by default.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_ON_THE_LOOP
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HUMAN_ON_THE_LOOP_VALUE = 0;

	/**
	 * The '<em><b>HUMAN IN COMMAND</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  A human retains overall authority: kill switch, scope changes.
	 * <!-- end-model-doc -->
	 * @see #HUMAN_IN_COMMAND
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HUMAN_IN_COMMAND_VALUE = 0;

	/**
	 * An array of all the '<em><b>Oversight Mode</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final OversightMode[] VALUES_ARRAY =
		new OversightMode[] {
			HUMAN_IN_THE_LOOP,
			HUMAN_ON_THE_LOOP,
			HUMAN_IN_COMMAND,
		};

	/**
	 * A public read-only list of all the '<em><b>Oversight Mode</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<OversightMode> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Oversight Mode</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OversightMode get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			OversightMode result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Oversight Mode</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OversightMode getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			OversightMode result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Oversight Mode</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OversightMode get(int value) {
		switch (value) {
			case HUMAN_IN_THE_LOOP_VALUE: return HUMAN_IN_THE_LOOP;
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
	private OversightMode(int value, String name, String literal) {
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
	
} //OversightMode
