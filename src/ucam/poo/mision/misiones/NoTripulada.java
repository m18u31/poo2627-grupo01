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
		if(!this.setCentroControl(centroControl)) {
			throw new IllegalArgumentException("El centro de control no puede estar vacío.");
		}
	}
	
	//Getters
	public String getCentroControl() {
		return this.centroControl;
	}
	
	//Setters
	public boolean setCentroControl(String centroControl) {
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambios durante la planificacion de la mision
			return false;
		}
		
		if(centroControl == null || centroControl.isBlank()) {
			return false;
		}
		this.centroControl = centroControl;
		this.lineaBitacora("Centro de control asignado."); //Bitacora
		return true;
	}
	
    @Override
    public String toString() {
    	return super.toString() + " - Centro de control: " + centroControl;
    }
}