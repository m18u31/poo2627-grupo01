package ucam.poo.mision.misiones;

//Importar paquetes necesarios del proyecto o externos
import java.util.List;
import java.util.Objects;

import ucam.poo.mision.flota.*;

public abstract class Mision {
	//Atributos
	private String codigo;
	private String nombre;
	private TipoMision tipo;
	private String fechaLanzamiento;
	private Cohete cohete;
	private CargaUtil[] cargas;
	private EstadoMision estado;
	private final Bitacora bitacora = new Bitacora();
	private static final String PREFIJO_CODIGO = "MIS-";
	private static int numCodigo=0;
	
	//Constructor
	protected Mision(String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, CargaUtil[] cargas) {
		this.setCodigo();
		numCodigo++;
		this.nombre = nombre;
		this.tipo = tipo;
		this.fechaLanzamiento = fechaLanzamiento;
		this.cohete = cohete; //Del paquete flota
		this.cargas = cargas; //Del paquete flota
		this.estado = EstadoMision.planificada;
		lineaBitacora("Misión planificada."); //Primera linea
	}
	
	//Getters
	public String getCodigo() {
		return this.codigo;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public TipoMision getTipo() {
		return this.tipo;
	}
	
	public String getFechaLanzamiento() {
		return this.fechaLanzamiento;
	}
	
	public Cohete getCohete() {
		return this.cohete;
	}
	
	public CargaUtil[] getCargas() {
		return this.cargas;
	}
	
	public EstadoMision getEstado() {
		return this.estado;
	}
	
	public double getMasaTotal() {
		return this.calcularMasaTotal();
	}
	
	public List<String> getBitacora() {
		return bitacora.getEntradas();
	}
	
	//Setters
	private void setCodigo() {
		this.codigo = PREFIJO_CODIGO + numCodigo;
	}
	
	public boolean setNombre(String nombre) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(nombre != null && !nombre.isBlank()) {
			this.nombre = nombre;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean setTipo(TipoMision tipo) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(tipo != null) { //!tipo.isBlank() daria error porque "" no esta en la enum
			this.tipo = tipo;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean setFechaLanzamiento(String fechaLanzamiento) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(fechaLanzamiento != null && !fechaLanzamiento.isBlank()) {
			this.fechaLanzamiento = fechaLanzamiento;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean setCohete(Cohete cohete) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(cohete != null) {
			this.cohete = cohete;
			return true;
		} else {
			return false;
		}
	}

	public boolean setCargas(CargaUtil[] cargas) {
		if(this.getEstado() != EstadoMision.planificada) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(cargas != null) {
			this.cargas = cargas;
			return true;
		} else {
			return false;
		}
	}

	private boolean setEstado(EstadoMision estado) {
		if(estado != null) { //!tipo.isBlank() daria error porque "" no esta en la enum
			this.estado = estado;
			return true;
		} else {
			return false;
		}
	}
	
	protected boolean lineaBitacora(String linea) {
		return bitacora.anadir(linea);
	}
	
	//Calcular el numero de cargas asignadas a la mision
	public int calculaNumCargas() {
		if(cargas == null) {
			return 0;
		}
		
		int i, contador=0;
		for(i=0; i<cargas.length; i++){ //Recorremos y sumamos
			if(cargas[i] == null) {
				continue;
			}
			contador++;
		}
		return contador;
	}
	
	protected double calcularMasaTotal() {
		if(this.cargas == null) {
			return 0.0;
		}
		int i;
		double masaTotal=0;
		for(i=0; i<this.cargas.length; i++) { //Recorremos las cargas
			if(this.cargas[i] == null) { //Si no hay carga, se salta la iteracion
				continue;
			}
			masaTotal = masaTotal + this.cargas[i].getMasaEfectiva(); //Se van sumando
		}
		
		return masaTotal;
	}
	
	//Metodos de seguridad
	//1. La masa total de lanzamiento de la misión no supera la capacidad máxima de carga del cohete.
	private boolean seguridadMasas() {
		if(this.calcularMasaTotal() > cohete.getCapacidadCargaMaxima()) {
			lineaBitacora("(Seguridad) Exceso de masa."); //Bitacora
			return false;
		}
		return true;
	}
	
	//5. El cohete está disponible: no está en mantenimiento, ni retirado, ni asignado a otra misión activa (planificada, lista o lanzada).
	//Durante la planificacion, el cohete debe estar DISPONIBLE. Con la mision lista, debe estar ASIGNADO.
	private boolean seguridadCohete() {
		if(this.getEstado() == EstadoMision.planificada && this.cohete.getEstado() == EstadoCohete.DISPONIBLE) {
			return true;
		}
		if(this.getEstado() == EstadoMision.lista && this.cohete.getEstado() == EstadoCohete.ASIGNADO) {
			return true;
		}
		
		lineaBitacora("(Seguridad) Cohete no disponible."); //Bitacora
		return false;
	}
	
	//Comprobacion de todo
	protected boolean seguridadTotal() {
		if(seguridadMasas() && seguridadCohete()) {
			return true;
		}
		
		return false;
	}
	
	//Cambios de estado de la mision
	public boolean misionLista() {
		if(this.getEstado() == EstadoMision.planificada && this.seguridadTotal()) { //Solo una mision planificada y que cumpla las medidas de seguridad puede pasar a lista
			lineaBitacora("Cohete asignado."); //Bitacora
			this.cohete.setEstado(EstadoCohete.ASIGNADO); //Cohete asignado
			lineaBitacora("Misión lista."); //Bitacora
			return this.setEstado(EstadoMision.lista); //Mision lista
		}
		return false; //Fallo
	}
	
	public boolean misionCancelada() {
		if(this.getEstado() == EstadoMision.planificada) { //Una mision planificada puede ser cancelada
			lineaBitacora("Misión cancelada."); //Bitacora
			return this.setEstado(EstadoMision.cancelada); //Mision cancelada
		}
		if(this.getEstado() == EstadoMision.lista) { //Una mision lista puede ser cancelada
			lineaBitacora("Cohete disponible."); //Bitacora
			this.cohete.setEstado(EstadoCohete.DISPONIBLE); //Cohete disponible
			lineaBitacora("Misión cancelada."); //Bitacora
			return this.setEstado(EstadoMision.cancelada); //Mision cancelada
		}
		return false; //Fallo
	}
	
	public boolean misionLanzada() {
		if(this.getEstado() == EstadoMision.lista && this.seguridadTotal()) { //Solo una mision lista y que cumpla las medidas de seguridad puede ser lanzada
			lineaBitacora("Misión lanzada."); //Bitacora
			return this.setEstado(EstadoMision.lanzada); //Mision lanzada
		}
		return false; //Fallo
	}
	
	public boolean misionCompletada() {
		if(this.getEstado() == EstadoMision.lanzada) { //Solo una miion lanzada puede ser completada
			lineaBitacora("Misión completada."); //Bitacora
			if(this.cohete.isReutilizable()) {
				lineaBitacora("Cohete disponible."); //Bitacora
				this.cohete.setEstado(EstadoCohete.DISPONIBLE); //Como el cohete es reutilizable, lo ponemos disponible.
			} else {
				lineaBitacora("Cohete retirado."); //Bitacora
				this.cohete.setEstado(EstadoCohete.RETIRADO); //Como el cohete no es reutilizable, lo retiramos.
			}
			
			return this.setEstado(EstadoMision.completada); //Mision completada
		}
		return false; //Fallo
	}
	
    // Dos misiones son la misma si tienen el mismo codigo
    @Override
    public boolean equals(Object otro) {
    	if(this == otro) {
    		return true;
    	}
    	if(otro == null || this.getClass() != otro.getClass()) {
    		return false;
    	}
    	
    	Mision temporal = (Mision) otro;
        return this.codigo.equals(temporal.codigo);
    }
    @Override
    public int hashCode() {
    	return Objects.hash(this.codigo);
    }
    
    @Override
    public String toString() {
        String texto = "Misión [" + codigo + "] " + nombre
        		+ " - Tipo: " + tipo
        		+ " - Fecha: " + fechaLanzamiento
        		+ " - Estado: " + estado
        		+ " - Cohete: " + (cohete != null ? cohete.getCodigo() : "no asignado")
        		+ " - Cargas: " + calculaNumCargas()
        		+ " - Masa total: " + getMasaTotal() + " kg";
        return texto;
    }
}
