package ucam.poo.mision.flota;

/** Error que se produce cuando un cohete no está disponible para lo que se pide, por ejemplo al darlo de baja si está asignado a una misión. */
public class CoheteNoDisponibleException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Crea el error con un mensaje.
	 *
	 * @param mensaje texto que explica lo que ha pasado
	 */
	public CoheteNoDisponibleException(String mensaje) {
		super(mensaje);
	}

}
