package ucam.poo.mision.misiones;

import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;

public class NoTripulada extends Mision {
	//Atributos
	private String centroControl;
	
	//Constructor
	public NoTripulada(String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, String centroControl) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		setCentroControl(centroControl);
	}
	
	//Getters
	public String getCentroControl() {
		return this.centroControl;
	}
	
	//Setters
	
	/**
	 * @param centroControl centro de control de la misión
	 * @throws IllegalArgumentException si el centroControl es null o está vacío
	 */
	public void setCentroControl(String centroControl) {
		comprobarPlanificada("cambiar el centro de control de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (centroControl == null || centroControl.isBlank()) {
			throw new IllegalArgumentException("El centro de control de la misión no puede estar vacío.");
		}
		
		this.centroControl = centroControl;
		this.lineaBitacora("Centro de control asignado."); //Bitacora
	}
	
    @Override
    public String toString() {
    	return super.toString() + " - Centro de control: " + centroControl;
    }
}