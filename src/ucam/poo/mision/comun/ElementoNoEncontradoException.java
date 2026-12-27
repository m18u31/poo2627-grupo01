package ucam.poo.mision.comun;

/** Se lanza cuando se busca un elemento que no existe */
public class ElementoNoEncontradoException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Crea el error con un mensaje.
	 *
	 * @param mensaje texto que explica lo que ha pasado
	 */
	public ElementoNoEncontradoException(String mensaje) {
		super(mensaje);
	}

}
