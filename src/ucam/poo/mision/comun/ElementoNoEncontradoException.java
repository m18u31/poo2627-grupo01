package ucam.poo.mision.comun;

//Se lanza cuando se busca un elemento que no existe
public class ElementoNoEncontradoException extends Exception {
	private static final long serialVersionUID = 1L;

	public ElementoNoEncontradoException(String mensaje) {
		super(mensaje);
	}

}
