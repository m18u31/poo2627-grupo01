package ucam.poo.mision.misiones;

import java.util.HashSet;
//Importar paquetes necesarios del proyecto o externos
import java.util.List;
import java.util.Objects;
import java.util.Set;

import ucam.poo.mision.flota.*;

public abstract class Mision {
	//Atributos
	private final String codigo;
	private String nombre;
	private TipoMision tipo;
	private String fechaLanzamiento;
	private Cohete cohete;
	private Set<CargaUtil> cargas = new HashSet<>();
	private EstadoMision estado;
	private final Bitacora bitacora = new Bitacora();
	private static final String PREFIJO_CODIGO = "MIS-";
	private static int numCodigo=0;
	
	//Constructor
	protected Mision(String nombre, TipoMision tipo, String fechaLanzamiento, Cohete cohete, Set<CargaUtil> cargas) {
		this.estado = EstadoMision.PLANIFICADA;
		lineaBitacora("Misión planificada."); //Primera linea
		
		if(!this.setNombre(nombre)) {
			throw new IllegalArgumentException("El nombre de la misión no puede estar vacío.");
		}
		if(!this.setTipo(tipo)) {
			throw new IllegalArgumentException("El tipo de misión no puede ser nulo.");
		}
		if(!this.setFechaLanzamiento(fechaLanzamiento)) {
			throw new IllegalArgumentException("La fecha de lanzamiento no puede estar vacía.");
		}
		if(!this.setCohete(cohete)) { //Del paquete flota
			throw new IllegalArgumentException("La misión debe tener un cohete asignado.");
		}
		if(!this.setCargas(cargas)) { //Del paquete flota
			throw new IllegalArgumentException("Las cargas no pueden contener elementos nulos.");
		}
		
		//Asignamos el codigo al final para no gastar ningun numero si la mision devuelve una excepcion
		this.codigo = PREFIJO_CODIGO + numCodigo;
		numCodigo++;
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
	
	public Set<CargaUtil> getCargas() {
	    Set<CargaUtil> copia = new HashSet<>(this.cargas);
    	return copia;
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
	public boolean setNombre(String nombre) {
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambio durante la planificacion de la mision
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
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambio durante la planificacion de la mision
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
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambio durante la planificacion de la mision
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
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		if(cohete != null) {
			this.cohete = cohete;
			lineaBitacora("Cohete seleccionado: " + cohete.getCodigo()); //Bitacora
			return true;
		} else {
			return false;
		}
	}

	public boolean setCargas(Set<CargaUtil> cargas) {
		if(this.getEstado() != EstadoMision.PLANIFICADA) { //Solo se permiten los cambio durante la planificacion de la mision
			return false;
		}
		
		
		if(cargas == null) { //cargas == null significa "sin cargas", por lo tanto...
			this.cargas = new HashSet<>(); //...guardamos un conjunto vacio y asi nunca es null
			lineaBitacora("Misión sin cargas."); //Bitacora
			return true;
		}
		
		for(CargaUtil carga : cargas) { //Ninguna carga puede ser null
			if(carga == null) {
				return false;
			}
		}
		
		this.cargas = new HashSet<>(cargas); //Guardamos una copia
		lineaBitacora("Cargas asignadas."); //Bitacora
		return true;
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
		return cargas.size();
	}
	
	protected double calcularMasaTotal() {
		double masaTotal=0;
		for (CargaUtil carga : cargas) { //Recorremos las cargas
		    masaTotal = masaTotal + carga.getMasaEfectiva(); //Se van sumando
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
		if(this.getEstado() == EstadoMision.PLANIFICADA && this.cohete.getEstado() == EstadoCohete.DISPONIBLE) {
			return true;
		}
		if(this.getEstado() == EstadoMision.LISTA && this.cohete.getEstado() == EstadoCohete.ASIGNADO) {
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
		if(this.getEstado() != EstadoMision.PLANIFICADA || !this.seguridadTotal()) { //Solo una mision planificada y que cumpla las medidas de seguridad puede pasar a lista
			return false; //Fallo
		}
		
		if(!this.cohete.asignar()) { //Si el cohete no se puede asignar, la mision no pasa a lista
			lineaBitacora("(Error) Cohete no asignado."); //Bitacora
			return false; //Fallo
		}
		
		lineaBitacora("Cohete asignado."); //Bitacora
		lineaBitacora("Misión lista."); //Bitacora
		return this.setEstado(EstadoMision.LISTA); //Mision lista
	}
	
	public boolean misionCancelada() {
		if(this.getEstado() == EstadoMision.PLANIFICADA) { //Una mision planificada puede ser cancelada
			lineaBitacora("Misión cancelada."); //Bitacora
			return this.setEstado(EstadoMision.CANCELADA); //Mision cancelada
		}
		
		if(this.getEstado() == EstadoMision.LISTA) { //Una mision lista puede ser cancelada
			if(!this.cohete.liberar()) { //Intentamos liberar el cohete. Si no se puede...
				lineaBitacora("(Error) No se ha podido liberar el cohete."); //... Bitacora...
				return false; //...y no cancelamos la misión
			}
			
			lineaBitacora("Cohete disponible."); //Bitacora
			lineaBitacora("Misión cancelada."); //Bitacora
			return this.setEstado(EstadoMision.CANCELADA); //Mision cancelada
		}
		
		return false; //Fallo
	}
	
	public boolean misionLanzada() {
		if(this.getEstado() == EstadoMision.LISTA && this.seguridadTotal()) { //Solo una mision lista y que cumpla las medidas de seguridad puede ser lanzada
			lineaBitacora("Misión lanzada."); //Bitacora
			return this.setEstado(EstadoMision.LANZADA); //Mision lanzada
		}
		return false; //Fallo
	}
	
	public boolean misionCompletada() {
		if(this.getEstado() != EstadoMision.LANZADA) { //Solo una mision lanzada puede ser completada
			return false; //Fallo
		}
		
		if(!this.cohete.completarMision()) { //Si el cohete es reutilizable, se pondra disponible, si no, se retirará.
			lineaBitacora("(Error) Cohete no cerrado."); //Bitacora
			return false; //Fallo
		}
		
		lineaBitacora("Misión completada."); //Bitacora
		if(this.cohete.getEstado() == EstadoCohete.DISPONIBLE) {
			lineaBitacora("Cohete disponible."); //Bitacora
		} else {
			lineaBitacora("Cohete retirado."); //Bitacora
		}
		
		return this.setEstado(EstadoMision.COMPLETADA); //Mision completada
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
