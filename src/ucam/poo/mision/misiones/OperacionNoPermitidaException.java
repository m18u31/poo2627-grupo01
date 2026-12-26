package ucam.poo.mision.misiones;

/**
 * Excepción no comprobada que se lanza cuando se intenta una operación que el estado actual de la misión no permite.
 * <p>
 * Por ejemplo: lanzar una misión que no está lista, completar una misión que no se ha lanzado,
 * cancelar una misión ya lanzada o modificar los datos de una misión que ya no está planificada.
 * <p>
 * Es no comprobada: indica un uso incorrecto de la misión que se puede evitar consultando antes su estado.
 */
public class OperacionNoPermitidaException extends RuntimeException {
	/** Versión de la clase. */
	private static final long serialVersionUID = 1L;

	/**
	 * Crea la excepción con la explicación de por qué no se permite la operación.
	 *
	 * @param mensaje explicación de por qué no se permite la operación
	 */
	public OperacionNoPermitidaException(String mensaje) {
		super(mensaje);
	}
}