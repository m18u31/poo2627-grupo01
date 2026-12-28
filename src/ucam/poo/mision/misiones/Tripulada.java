package ucam.poo.mision.misiones;

import java.util.HashSet;
import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;
import ucam.poo.mision.tripulacion.*;
import ucam.poo.mision.tripulacion.Tripulante.Especialidad;

/**
 * Misión tripulada: añade una tripulación de astronautas.
 * <p>
 * Su masa total de lanzamiento es la suma de las masas efectivas de sus cargas más 120 kg por cada astronauta.
 * <p>
 * Además de las reglas comunes a todas las misiones, comprueba las reglas propias de las misiones tripuladas.
 */
public class Tripulada extends Mision {
	//Atributos
	/** Masa en kg que se suma por cada astronauta. */
	private static final double MASA_POR_ASTRONAUTA = 120.0;
	/** Tripulación de la misión. Nunca es null. Si no hay tripulación, está vacío. */
	private Set<Tripulante> tripulacion;
	
	//Constructor
	/**
	 * Crea una misión tripulada (planificada) con su bitácora y le asigna un código único.
	 *
	 * @param nombre                    nombre de la misión. No puede ser null ni estar vacío
	 * @param tipo                      tipo de la misión. No puede ser null
	 * @param fechaLanzamiento          fecha prevista de lanzamiento. No puede ser null ni estar vacía
	 * @param cohete                    cohete seleccionado para la misión. No puede ser null
	 * @param cargas                    cargas de la misión. Si es null, significa que la misión no lleva cargas. No puede contener elementos null
	 * @param tripulacion               tripulación de la misión. Si es null, significa que todavía no tiene tripulación. No puede contener elementos null
	 * @throws IllegalArgumentException si alguno de los datos no es válido
	 */
	public Tripulada (String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, Set<Tripulante> tripulacion) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		asignarTripulacion(tripulacion);
	}
	
	/**
	 * Devuelve la tripulación de la misión.
	 * <p>
	 * El Set devuelto es una copia y modificarlo no cambia la tripulación de la misión.
	 *
	 * @return copia del Set de tripulantes. Vacío si no hay tripulación
	 */
	public Set<Tripulante> getTripulacion() {
	    Set<Tripulante> copia = new HashSet<>(this.tripulacion);
    	return copia;
	}
	
	/**
	 * Calcula la masa total de lanzamiento (la suma de las masas efectivas de las cargas más 120 kg por cada astronauta).
	 *
	 * @return masa total de lanzamiento en kg
	 */
	@Override
	protected double calcularMasaTotal() {
		return super.calcularMasaTotal() + calculaNumAstronautas() * MASA_POR_ASTRONAUTA;
	}
	
	/**
	 * Devuelve el número de astronautas de la tripulación.
	 *
	 * @return número de astronautas
	 */
	public int calculaNumAstronautas() {
		return tripulacion.size();
	}
	
	/**
	 * Sustituye la tripulación de la misión y lo anota en la bitácora.
	 * <p>
	 * Se guarda una copia del conjunto recibido para que cambiarlo desde fuera no afecte a la misión.
	 *
	 * @param tripulacion                    nueva tripulación. null significa que la misión no lleva tripulación
	 * @throws IllegalArgumentException      si el Set contiene algún tripulante null
	 * @throws OperacionNoPermitidaException si la misión no está planificada
	 */
	public void asignarTripulacion(Set<Tripulante> tripulacion) {
	    comprobarPlanificada("cambiar la tripulación de"); //Solo se permiten los cambio durante la planificacion de la mision
	    
	    if (tripulacion == null) { //tripulacion == null significa "sin tripulacion", por lo tanto...
	    	this.tripulacion = new HashSet<>(); //...guardamos un conjunto vacio y asi nunca es null
	    	lineaBitacora("Tripulación asignada (vacia)."); //Bitacora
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
	 * Regla 2: Comprueba que el número de astronautas no supera las plazas del cohete.
	 *
	 * @throws ReglaSeguridadException si no hay tripulación o si hay más astronautas que plazas en el cohete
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
	 * Regla 3: Comprueba que la tripulación incluye al menos un comandante y un piloto.
	 *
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
	 * Regla 4: Comprueba que no viajan juntos dos astronautas incompatibles.
	 *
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
	 * Regla 6 (Variante A): Comprueba que la tripulación incluye al menos un médico.
	 *
	 * @throws ReglaSeguridadException si no hay ningún médico en la tripulación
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
	
	//Comprobacion de todo
	/**
	 * Comprueba todas las reglas de seguridad de una misión tripulada.
	 * <p>
	 * Se comprueban las reglas comunes y las propias (en orden).
	 *
	 * @throws ReglaSeguridadException con la primera regla incumplida
	 */
	@Override
	protected void seguridadTotal() throws ReglaSeguridadException {
		//A lo comprobado en Mision, le añadimos cuatro sistemas de seguridad propios de Tripulada
	    super.seguridadTotal(); // Reglas 1 y 5 (Comunes)
	    seguridadAforo(); // Regla 2
	    seguridadComPil(); // Regla 3
	    seguridadIncompatibles(); // Regla 4
	    seguridadMedico(); // Regla 6 (Variante A)
	}
	
	/**
	 * Devuelve la descripción (String) de la misión añadiendo el número de tripulantes.
	 *
	 * @return descripción de la misión
	 */
	@Override
    public String toString() {
		return super.toString() + " - Tripulantes(" + calculaNumAstronautas() + "): " + this.tripulacion;
    }
}