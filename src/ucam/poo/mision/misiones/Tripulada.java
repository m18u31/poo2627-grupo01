package ucam.poo.mision.misiones;

import java.util.Set;

//Importar paquetes necesarios del proyecto o externos
import ucam.poo.mision.flota.*;
import ucam.poo.mision.tripulacion.*;
import ucam.poo.mision.tripulacion.Tripulante.Especialidad;

public class Tripulada extends Mision {
	//Atributos
	private Tripulante[] tripulacion;
	
	public Tripulada (String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas, Tripulante[] tripulacion) {
		super(nombre, tipo, fechaLanzamiento, cohete, cargas);
		this.asignarTripulacion(tripulacion);
	}
	
	//Calculo de masas propio sobrescrito con @Override
	@Override
	protected double calcularMasaTotal() {
		return super.calcularMasaTotal() + calculaNumAstronautas() * 120;
	}
	
	//Calcular el numero de astronautas asignados a la mision
	private int calculaNumAstronautas() {
		if(tripulacion == null) {
			return 0;
		}
		
		int i, contador=0;
		for(i=0; i<tripulacion.length; i++){ //Recorremos y sumamos
			if(tripulacion[i] == null) {
				continue;
			}
			contador++;
		}
		return contador;
	}
	
	//Asignacion de tripulacion
	public boolean asignarTripulacion(Tripulante[] tripulacion) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		this.tripulacion = tripulacion;
		this.lineaBitacora("Tripulación asignada."); //Bitacora
		return true;
	}
	
	//Metodos de seguridad
	//2. En una misión tripulada, el número de astronautas no supera las plazas del cohete.
	private boolean seguridadAforo() {
		if(this.tripulacion == null) {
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
		if(this.tripulacion == null) {
			return false;
		}
		
		int i, coms=0, pils=0;
		for(i=0; i<tripulacion.length; i++) {
			if(tripulacion[i] == null) {
				continue;
			}
			if(this.tripulacion[i].getEspecialidad() == Especialidad.COMANDANTE) {
				coms++;
			}
			if(this.tripulacion[i].getEspecialidad() == Especialidad.PILOTO) {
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
		if(this.tripulacion == null) {
			return false;
		}
		
		if(listarIncompatibles() == null) {
			return true;
		}
		
		int i, j;
		for(i=0; i<this.tripulacion.length; i++) {
			for(j=0; j<listarIncompatibles().length; j++) {
				if(tripulacion[i].equals(listarIncompatibles()[j])) {
					lineaBitacora("(Seguridad) Existen incompatibilidades en la tripulación."); //Bitacora
					return false;
				}
			}
		}
		return true;
	}
	
	private Tripulante[] listarIncompatibles() {
		if(this.tripulacion == null) {
			return null;
		}
		
		Tripulante[] incompatibles = new Tripulante[contarIncompatibles()];
		int i, j, contador=0;
		for(i=0; i<tripulacion.length; i++) {
			if(tripulacion[i] == null || tripulacion[i].getIncompatibles() == null) {
				continue;
			}
			
			for(j=0; j<tripulacion[i].getIncompatibles().length; j++) {
				if(tripulacion[i].getIncompatibles()[j] == null) {
					continue;
				}
				incompatibles[contador] = tripulacion[i].getIncompatibles()[j];
				contador++;
			}
		}
		
		return incompatibles;
	}
	
	private int contarIncompatibles() {
		if(this.tripulacion == null) {
			return 0;
		}
		
		int i, contador=0;
		for(i=0; i<this.tripulacion.length; i++) {
			if(tripulacion[i] == null || tripulacion[i].getIncompatibles() == null) {
				continue;
			}
			contador = contador + tripulacion[i].getIncompatibles().length;
		}
		return contador;
	}
	
	//6. Toda misión tripulada incluye al menos un médico.
	private boolean seguridadMedico() {
		if(this.tripulacion == null) {
			return false;
		}
			
		int i, medicos=0;
		for(i=0; i<tripulacion.length; i++) {
			if(tripulacion[i] == null) {
				continue;
			}
			if(this.tripulacion[i].getEspecialidad() == Especialidad.MEDICO) {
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