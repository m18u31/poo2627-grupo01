package ucam.poo.mision.misiones;

/**
 * Excepción comprobada que se lanza cuando una misión incumple una regla de seguridad al intentar pasar a lista o lanzada.
 * <p>
 * Es comprobada: El incumplimiento de una regla es una situación esperable aunque el programa esté bien escrito.
 * Es comprobada: quien llama está obligado a tratarla.
 * <p>
 * Además del mensaje, indica qué regla se ha incumplido.
 */
public class ReglaSeguridadException extends Exception {
	/** Versión de la clase. */
	private static final long serialVersionUID = 1L;

	/** Regla de seguridad que se ha incumplido. */
	private final ReglaSeguridad regla;

	/**
	 * Crea la excepción con la regla incumplida y la explicación del motivo.
	 *
	 * @param regla   regla de seguridad que se ha incumplido
	 * @param mensaje explicación del incumplimiento
	 */
	public ReglaSeguridadException(ReglaSeguridad regla, String mensaje) {
		super(mensaje);
		this.regla = regla;
	}

	/**
	 * Devuelve la regla de seguridad que se ha incumplido.
	 *
	 * @return regla incumplida
	 */
	public ReglaSeguridad getRegla() {
		return regla;
	}
}