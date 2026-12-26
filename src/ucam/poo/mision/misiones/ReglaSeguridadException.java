package ucam.poo.mision.misiones;

/**
 * Se lanza cuando una misión incumple una regla de seguridad al intentar pasar a lista o lanzada. 
 * Es comprobada: quien llama está obligado a tratarla.
 */
public class ReglaSeguridadException extends Exception {
	private static final long serialVersionUID = 1L;

	private final ReglaSeguridad regla;

	/**
	 * @param regla regla que se ha incumplido
	 * @param mensaje explicación del incumplimiento
	 */
	public ReglaSeguridadException(ReglaSeguridad regla, String mensaje) {
		super(mensaje);
		this.regla = regla;
	}

	/** @return regla incumplida */
	public ReglaSeguridad getRegla() {
		return regla;
	}
}