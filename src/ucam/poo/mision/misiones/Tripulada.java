package ucam.poo.mision.misiones;

import java.util.HashSet;
import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;
import ucam.poo.mision.tripulacion.*;
import ucam.poo.mision.tripulacion.Tripulante.Especialidad;

public class Tripulada extends Mision {
	//Atributos
	private Set<Tripulante> tripulacion;
	
	public Tripulada (String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, Set<Tripulante> tripulacion) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		this.asignarTripulacion(tripulacion);
	}
	
	//Calculo de masas propio sobrescrito con @Override
	@Override
	protected double calcularMasaTotal() {
		return super.calcularMasaTotal() + calculaNumAstronautas() * 120;
	}
	
	//Calcular el numero de astronautas asignados a la mision
	public int calculaNumAstronautas() {
		return tripulacion.size();
	}
	
	//Asignacion de tripulacion
	public boolean asignarTripulacion(Set<Tripulante> tripulacion) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(tripulacion == null) { //tripulacion == null significa "sin tripulacion", por lo tanto...
			this.tripulacion = new HashSet<>(); //...guardamos un conjunto vacio y asi nunca es null
			lineaBitacora("Tripulación asignada."); //Bitacora
			return true;
		}
		
		for(Tripulante tripulante : tripulacion) { //Ningun tripulante puede ser null
			if(tripulante == null) {
				return false;
			}
		}
		
		this.tripulacion = new HashSet<>(tripulacion); //Guardamos una copia
		lineaBitacora("Tripulación asignada."); //Bitacora
		return true;
	}

	//Metodos de seguridad
	//2. En una misión tripulada, el número de astronautas no supera las plazas del cohete.
	private boolean seguridadAforo() {
		if(this.tripulacion.size() == 0) {
			lineaBitacora("(Seguridad) Tripulación no asignada."); //Bitacora
			return false;
		}
		if(this.calculaNumAstronautas() > this.getCohete().getPlazas()) {
			lineaBitacora("(Seguridad) Exceso de tripulación."); //Bitacora
			return false;
		}
		return true;
	}
	
	//3. Toda misión tripulada incluye al menos un comandante y un piloto.
	private boolean seguridadComPil() {
		int coms=0, pils=0;
		
		for(Tripulante tripulante : tripulacion) {
			if(tripulante.getEspecialidad() == Especialidad.COMANDANTE) {
				coms++;
			}
			if(tripulante.getEspecialidad() == Especialidad.PILOTO) {
				pils++;
			}
		}
		
		if(coms>0 && pils>0) {
			return true;
		}
		lineaBitacora("(Seguridad) Faltan comandantes o pilotos."); //Bitacora
		return false;
	}
	
	//4. No viajan juntos dos astronautas incompatibles.
	private boolean seguridadIncompatibles() {
		if(listarIncompatibles().size() == 0) {
			return true;
		}
		
		for(Tripulante tripulante : tripulacion) {
			for(Tripulante incompatible : tripulante.getIncompatibles()) {
				if(tripulante.equals(incompatible)) {
					lineaBitacora("(Seguridad) Existen incompatibilidades en la tripulación."); //Bitacora
					return false;
				}
			}
		}
		
		return true;
	}
	
	private Set<Tripulante> listarIncompatibles() {
		Set<Tripulante> incompatibles = new HashSet<>();
		
		for(Tripulante tripulante : tripulacion) {
			for(Tripulante incompatible : tripulante.getIncompatibles()) {
				incompatibles.add(incompatible);
			}
		}
		
		return incompatibles;
	}
	
	//6. Toda misión tripulada incluye al menos un médico.
	private boolean seguridadMedico() {
		int medicos=0;
		
		for(Tripulante tripulante : tripulacion) {
			if(tripulante.getEspecialidad() == Especialidad.MEDICO) {
				medicos++;
			}
		}
		
		if(medicos>0) {
			return true;
		}
		lineaBitacora("(Seguridad) Falta un medico."); //Bitacora
		return false;
	}
	
	//Comprobacion propia de todo sobrescrita con @Override
	@Override
	protected boolean seguridadTotal() {
		//A lo comprobado en Mision, le añadimos cuatro sistemas de seguridad propios de Tripulada
		if(super.seguridadTotal() && seguridadAforo() && seguridadComPil() && seguridadIncompatibles() && seguridadMedico()) {
			return true;
		}
		
		return false;
	}
	
	@Override
    public String toString() {
		return super.toString() + " - Tripulantes: " + calculaNumAstronautas();
    }
}