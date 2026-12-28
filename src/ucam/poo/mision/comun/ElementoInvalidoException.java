package ucam.poo.mision.comun;
/**
 * Excepción propia que se lanza si se intenta introducir un elemento no válido.
 */
public class ElementoInvalidoException extends Exception{
	
	//Se lanza cuando se intenta introducir un elemento no válido

	private static final long serialVersionUID = 1L;
	
	public ElementoInvalidoException (String mensaje) {
		
		super(mensaje);
	}

}
