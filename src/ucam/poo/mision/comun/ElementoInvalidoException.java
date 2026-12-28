package ucam.poo.mision.comun;

/**
 * Excepción propia que se lanza si se intenta introducir un elemento no válido.
 */
public class ElementoInvalidoException extends Exception{
	
	/** Versión de la clase. */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Crea la excepción con un mensaje.
	 *
	 * @param mensaje explicación de por qué el elemento no es válido
	 */
	public ElementoInvalidoException (String mensaje) {
		
		super(mensaje);
	}

}
