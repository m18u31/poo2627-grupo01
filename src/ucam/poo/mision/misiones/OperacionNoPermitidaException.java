package ucam.poo.mision.misiones;

/**
 * Se lanza cuando se intenta una operación que el estado actual de la misión
 * no permite (por ejemplo, lanzar una misión planificada o modificar una misión lista).
 */
public class OperacionNoPermitidaException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	/** @param mensaje explicación de por qué no se permite la operación */
	public OperacionNoPermitidaException(String mensaje) {
		super(mensaje);
	}
}