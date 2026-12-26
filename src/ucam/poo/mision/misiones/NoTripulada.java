package ucam.poo.mision.misiones;

import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;

/**
 * Misión no tripulada: no lleva astronautas y se opera desde un centro de control en tierra.
 * <p>
 * Su masa total de lanzamiento es la suma de las masas efectivas de sus cargas.
 * <p>
 * Solo le aplican las reglas de seguridad comunes a todas las misiones.
 */
public class NoTripulada extends Mision {
	//Atributos
	/** Nombre del centro de control en tierra. */
	private String centroControl;
	
	//Constructor
	/**
	 * Crea una misión no tripulada (planificada) con su bitácora y le asigna un código único.
	 *
	 * @param nombre                    nombre de la misión. No puede ser null ni estar vacío
	 * @param tipo                      tipo de la misión. No puede ser null
	 * @param fechaLanzamiento          fecha prevista de lanzamiento. No puede ser null ni estar vacía
	 * @param cohete                    cohete seleccionado para la misión. No puede ser null
	 * @param cargas                    cargas de la misión. Si es null, significa que la misión no lleva cargas. No puede contener elementos null
	 * @param centroControl             nombre del centro de control en tierra. No puede ser null ni estar vacío
	 * @throws IllegalArgumentException si alguno de los datos no es válido
	 */
	public NoTripulada(String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, String centroControl) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		setCentroControl(centroControl);
	}
	
	//Getters
	/**
	 * Devuelve el nombre del centro de control en tierra.
	 *
	 * @return nombre del centro de control
	 */
	public String getCentroControl() {
		return this.centroControl;
	}
	
	//Setters
	/**
	 * Cambia el centro de control de la misión y lo anota en la bitácora.
	 *
	 * @param centroControl                  centro de control de la misión
	 * @throws IllegalArgumentException      si el centro de control es null o está vacío
	 * @throws OperacionNoPermitidaException si la misión no está planificada
	 */
	public void setCentroControl(String centroControl) {
		comprobarPlanificada("cambiar el centro de control de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (centroControl == null || centroControl.isBlank()) {
			throw new IllegalArgumentException("El centro de control de la misión no puede estar vacío.");
		}
		
		this.centroControl = centroControl;
		this.lineaBitacora("Centro de control asignado."); //Bitacora
	}
	
	/**
	 * Devuelve la descripción (String) de la misión añadiendo el centro de control.
	 *
	 * @return descripción de la misión
	 */
    @Override
    public String toString() {
    	return super.toString() + " - Centro de control: " + centroControl;
    }
}