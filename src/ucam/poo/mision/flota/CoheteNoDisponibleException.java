package ucam.poo.mision.flota;

//Se lanza cuando un cohete no se puede dar de baja porque está asignado a una misión
public class CoheteNoDisponibleException extends Exception {
	private static final long serialVersionUID = 1L;

	public CoheteNoDisponibleException(String mensaje) {
		super(mensaje);
	}

}
