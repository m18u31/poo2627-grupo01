package ucam.poo.mision.misiones;

import java.util.HashSet;
import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;
import ucam.poo.mision.tripulacion.*;
import ucam.poo.mision.tripulacion.Tripulante.Especialidad;

public class Tripulada extends Mision {
	//Atributos
	private static final double MASA_POR_ASTRONAUTA = 120.0;
	private Set<Tripulante> tripulacion;
	
	public Tripulada (String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, Set<Tripulante> tripulacion) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		asignarTripulacion(tripulacion);
	}
	
	public Set<Tripulante> getTripulacion() {
	    Set<Tripulante> copia = new HashSet<>(this.tripulacion);
    	return copia;
	}
	
	//Calculo de masas propio sobrescrito con @Override
	@Override
	protected double calcularMasaTotal() {
		return super.calcularMasaTotal() + calculaNumAstronautas() * MASA_POR_ASTRONAUTA;
	}
	
	//Calcular el numero de astronautas asignados a la mision
	public int calculaNumAstronautas() {
		return tripulacion.size();
	}
	
	//Asignacion de tripulacion
	public void asignarTripulacion(Set<Tripulante> tripulacion) {
	    comprobarPlanificada("cambiar la tripulación de"); //Solo se permiten los cambio durante la planificacion de la mision
	    
	    if (tripulacion == null) { //tripulacion == null significa "sin tripulacion", por lo tanto...
	    	this.tripulacion = new HashSet<>(); //...guardamos un conjunto vacio y asi nunca es null
	    	lineaBitacora("Tripulación asignada."); //Bitacora
			return;
	    }
	    
	    for(Tripulante tripulante : tripulacion) { //Ningun tripulante puede ser null
			if(tripulante == null) {
				throw new IllegalArgumentException("La tripulación no puede contener tripulantes nulos.");
			}
		}
	    
	    this.tripulacion = new HashSet<>(tripulacion); //Guardamos una copia
		lineaBitacora("Tripulación asignada."); //Bitacora
	}
	
	//Metodos de seguridad
	
	/**
	 * Regla 2: En una misión tripulada, el número de astronautas no supera las plazas del cohete.
	 * @throws ReglaSeguridadException si no hay tripulantes
	 */
	private void seguridadAforo() throws ReglaSeguridadException {
	    if (this.tripulacion.size() == 0) {
	        throw new ReglaSeguridadException(ReglaSeguridad.AFORO, "La misión tripulada no tiene tripulación.");
	    }
	    
	    if (calculaNumAstronautas() > this.getCohete().getPlazas()) {
	        throw new ReglaSeguridadException(ReglaSeguridad.AFORO, calculaNumAstronautas() + " astronautas para " + getCohete().getPlazas() + " plazas.");
	    }
	}
	
	/**
	 * Regla 3: Toda misión tripulada incluye al menos un comandante y un piloto.
	 * @throws ReglaSeguridadException si falta el comandante, el piloto o ambos
	 */
	private void seguridadComPil() throws ReglaSeguridadException {
		int coms=0, pils=0;
		
		for(Tripulante tripulante : tripulacion) {
			if(tripulante.getEspecialidad() == Especialidad.COMANDANTE) {
				coms++;
			}
			if(tripulante.getEspecialidad() == Especialidad.PILOTO) {
				pils++;
			}
		}
		
		if (coms == 0 && pils == 0) {
	    	throw new ReglaSeguridadException(ReglaSeguridad.COMANDANTE_PILOTO, "La tripulación no tiene ni comandante ni piloto.");
	    }
	    if (coms == 0) {
	    	throw new ReglaSeguridadException(ReglaSeguridad.COMANDANTE_PILOTO, "La tripulación no tiene comandante.");
	    }
	    if (pils == 0) {
	        throw new ReglaSeguridadException(ReglaSeguridad.COMANDANTE_PILOTO, "La tripulación no tiene piloto.");
	    }
	}
	
	/**
	 * Regla 4: no viajan juntos dos astronautas incompatibles.
	 * @throws ReglaSeguridadException si los tripulantes son incompatibles
	 */
	private void seguridadIncompatibles() throws ReglaSeguridadException {
		for(Tripulante tripulante : tripulacion) {
			for(Tripulante incompatible : tripulante.getIncompatibles()) {
				if(tripulacion.contains(incompatible)) {
					throw new ReglaSeguridadException(ReglaSeguridad.INCOMPATIBLES, tripulante.getNombre() + " " + tripulante.getApellido1() + " y " + incompatible.getNombre() + " " + incompatible.getApellido1() + " son incompatibles.");
	            }
			}
		}
	}
	
	/**
	 * Regla 6: Toda misión tripulada incluye al menos un médico.
	 * @throws ReglaSeguridadException si falta el medico
	 */
	private void seguridadMedico() throws ReglaSeguridadException {
		int medicos=0;
		
		for(Tripulante tripulante : tripulacion) {
			if(tripulante.getEspecialidad() == Especialidad.MEDICO) {
				medicos++;
			}
		}
		
		if (medicos == 0) {
	        throw new ReglaSeguridadException(ReglaSeguridad.MEDICO, "La tripulación no tiene medico.");
	    }
	}
	
	//Comprobacion propia de todo sobrescrita con @Override
	@Override
	protected void seguridadTotal() throws ReglaSeguridadException {
		//A lo comprobado en Mision, le añadimos cuatro sistemas de seguridad propios de Tripulada
	    super.seguridadTotal(); // Reglas 1 y 5 (Comunes)
	    seguridadAforo(); // Regla 2
	    seguridadComPil(); // Regla 3
	    seguridadIncompatibles(); // Regla 4
	    seguridadMedico(); // Regla 6 (Variante A)
	}
	
	@Override
    public String toString() {
		return super.toString() + " - Tripulantes: " + calculaNumAstronautas();
    }
}