package ucam.poo.mision.misiones;

import java.util.HashSet;
//Importar paquetes necesarios del proyecto o externos
import java.util.List;
import java.util.Objects;
import java.util.Set;

import ucam.poo.mision.comun.Identificable;
import ucam.poo.mision.flota.*;

public abstract class Mision implements Identificable {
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
		
		// Si algo falla, lanza IllegalArgumentException
		setNombre(nombre);
		setTipo(tipo);
		setFechaLanzamiento(fechaLanzamiento);
		setCohete(cohete);
		setCargas(cargas);
		
		//Asignamos el codigo al final para no gastar ningun numero si la mision devuelve una excepcion
		this.codigo = PREFIJO_CODIGO + numCodigo;
		numCodigo++;
	}
	
	//Getters
	@Override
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

	/**
	 * @param nombre nombre de la misión
	 * @throws IllegalArgumentException si el nombre es null o está vacío
	 */
	public void setNombre(String nombre) {
		comprobarPlanificada("cambiar el nombre de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre de la misión no puede estar vacío.");
		}
		
		this.nombre = nombre;
		this.lineaBitacora("Nombre de mision asignado."); //Bitacora
	}
	
	/**
	 * @param tipo tipo de la misión
	 * @throws IllegalArgumentException si el tipo es null
	 */
	public void setTipo(TipoMision tipo) {
		comprobarPlanificada("cambiar el tipo de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (tipo == null) {
			throw new IllegalArgumentException("El tipo de misión no puede ser nulo.");
		}
		
		this.tipo = tipo;
		this.lineaBitacora("Tipo de mision asignado."); //Bitacora
	}
	
	/**
	 * @param fechaLanzamiento fecha de lanzamiento de la misión
	 * @throws IllegalArgumentException si la fecha de lanzamiento es null o está vacía
	 */
	public void setFechaLanzamiento(String fechaLanzamiento) {
		comprobarPlanificada("cambiar la fecha de lanzamiento de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (fechaLanzamiento == null || fechaLanzamiento.isBlank()) {
			throw new IllegalArgumentException("La fecha de lanzamiento no puede estar vacía.");
		}
		
		this.fechaLanzamiento = fechaLanzamiento;
		this.lineaBitacora("Fecha de lanzamiento asignada."); //Bitacora
	}
	
	/**
	 * @param cohete cohete seleccionado para la misión
	 * @throws IllegalArgumentException si el cohete es null
	 */
	public void setCohete(Cohete cohete) {
		comprobarPlanificada("cambiar el cohete de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if (cohete == null) {
			throw new IllegalArgumentException("La misión debe tener un cohete asignado.");
		}
		
		this.cohete = cohete;
		lineaBitacora("Cohete seleccionado: " + cohete.getCodigo()); //Bitacora
	}
	
	/**
	 * @param cargas cargas seleccionadas para la misión
	 * @throws IllegalArgumentException si existen cargas nulas
	 */
	public void setCargas(Set<CargaUtil> cargas) {
		comprobarPlanificada("cambiar las cargas de"); //Solo se permiten los cambio durante la planificacion de la mision
		
		if(cargas == null) { //cargas == null significa "sin cargas", por lo tanto...
			this.cargas = new HashSet<>(); //...guardamos un conjunto vacio y asi nunca es null
			lineaBitacora("Misión sin cargas."); //Bitacora
			return;
		}
		
		for(CargaUtil carga : cargas) { //Ninguna carga puede ser null
			if(carga == null) {
				throw new IllegalArgumentException("Las cargas no pueden contener elementos nulos.");
			}
		}
		
		this.cargas = new HashSet<>(cargas); //Guardamos una copia
		lineaBitacora("Cargas asignadas."); //Bitacora
	}
	
	protected boolean lineaBitacora(String linea) {
		return bitacora.anadir(linea);
	}
	
	/**
	 * Comprueba que la misión está planificada; si no, impide la operación.
	 * @param operacion descripción de la operación, para el mensaje de error
	 * @throws OperacionNoPermitidaException si la misión no está planificada
	 */
	protected void comprobarPlanificada(String operacion) {
		if (this.getEstado() != EstadoMision.PLANIFICADA) {
			throw new OperacionNoPermitidaException("No se puede " + operacion + " la misión " + this.getCodigo() + " en estado " + this.getEstado() + ".");
		}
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
	
	/** Regla 1: La masa total de lanzamiento de la misión no supera la capacidad máxima de carga del cohete. */
	private void seguridadMasas() throws ReglaSeguridadException {
		double masa = calcularMasaTotal();
		if (masa > cohete.getCapacidadCargaMaxima()) {
			throw new ReglaSeguridadException(ReglaSeguridad.MASA, "La masa total (" + masa + " kg) supera la capacidad del cohete " + cohete.getCodigo() + " (" + cohete.getCapacidadCargaMaxima() + " kg).");
		}
	}
	
	/** Regla 5: Durante la planificacion, el cohete debe estar DISPONIBLE. Con la mision lista, debe estar ASIGNADO. */
	private void seguridadCohete() throws ReglaSeguridadException {
		boolean correcto = (this.getEstado() == EstadoMision.PLANIFICADA && cohete.getEstado() == EstadoCohete.DISPONIBLE) || (this.getEstado() == EstadoMision.LISTA && cohete.getEstado() == EstadoCohete.ASIGNADO);
		if (!correcto) {
			throw new ReglaSeguridadException(ReglaSeguridad.COHETE, "El cohete " + cohete.getCodigo() + " no está disponible (estado: " + cohete.getEstado() + ").");
	    }
	}

	//Comprobacion de todo
	
	/**
	 * Comprueba todas las reglas de seguridad de la misión.
	 * @throws ReglaSeguridadException con la primera regla incumplida
	 */
	protected void seguridadTotal() throws ReglaSeguridadException {
		seguridadMasas();
		seguridadCohete();
	}
	
	//Cambios de estado de la mision
	
	/**
	 * Pasa la misión de planificada a lista si cumple todas las reglas de seguridad.
	 * @throws ReglaSeguridadException si incumple alguna regla (se anota en la bitácora)
	 * @throws OperacionNoPermitidaException si la misión no está planificada
	 */
	public void misionLista() throws ReglaSeguridadException {
		comprobarPlanificada("pasar a lista");
		
	    try {
	    	seguridadTotal();
	        if (!cohete.asignar()) { //Si el cohete no se puede asignar, la mision no pasa a lista
	            throw new ReglaSeguridadException(ReglaSeguridad.COHETE, "No se ha podido asignar el cohete " + cohete.getCodigo() + ".");
	        }
	    } catch (ReglaSeguridadException e) {
	        lineaBitacora("(Seguridad) Rechazada por " + e.getRegla() + ": " + e.getMessage()); //Bitacora
	        throw e; // La relanzamos
	    }
	    
	    lineaBitacora("Cohete asignado."); //Bitacora
	    lineaBitacora("Misión lista."); //Bitacora
	    this.estado = EstadoMision.LISTA; //Mision lista
	}
	
	/**
	 * Pasa la misión de lista a lanzada si cumple todas las reglas de seguridad.
	 * @throws ReglaSeguridadException si incumple alguna regla (se anota en la bitácora)
	 * @throws OperacionNoPermitidaException si la misión no está lista
	 */
	public void misionLanzada() throws ReglaSeguridadException {
	    if (this.getEstado() != EstadoMision.LISTA) {
	    	//Solo una mision lista y que cumpla las medidas de seguridad puede ser lanzada
	        throw new OperacionNoPermitidaException("Solo una misión lista puede lanzarse (estado actual: " + this.getEstado() + ").");
	    }
	    
	    try {
	    	seguridadTotal();
	    } catch (ReglaSeguridadException e) {
	        lineaBitacora("(Seguridad) Lanzamiento abortado por " + e.getRegla() + ": " + e.getMessage()); //Bitacora
	        throw e; //La relanzamos
	    }
	    
	    lineaBitacora("Misión lanzada."); //Bitacora
	    this.estado = EstadoMision.LANZADA; //Mision lanzada
	}
	
	public void misionCompletada() {
	    if (this.getEstado() != EstadoMision.LANZADA) { //Solo una mision lanzada puede ser completada
	        throw new OperacionNoPermitidaException("Solo una misión lanzada puede completarse (estado actual: " + this.getEstado() + ").");
	    }
	    
	    if (!this.cohete.completarMision()) { //Si el cohete es reutilizable, se pondra disponible, si no, se retirará.
	        throw new OperacionNoPermitidaException("El cohete " + cohete.getCodigo() + " no estaba asignado; no se puede cerrar la misión.");
	    }
	    
	    lineaBitacora("Misión completada."); //Bitacora
	    
	    if(this.cohete.getEstado() == EstadoCohete.DISPONIBLE) {
			lineaBitacora("Cohete disponible."); //Bitacora
		} else {
			lineaBitacora("Cohete retirado."); //Bitacora
		}
	    
	    this.estado = EstadoMision.COMPLETADA; //Mision completada
	}
	
	/**
	 * Cancela la misión. Solo se puede cancelar una misión planificada o lista.
	 * Si estaba lista, el cohete vuelve a quedar disponible.
	 * @throws OperacionNoPermitidaException si la misión no está planificada ni lista o si el cohete no se puede liberar
	 */
	public void misionCancelada() {
	    if (this.getEstado() == EstadoMision.PLANIFICADA) { //Una mision planificada puede ser cancelada
	        // El cohete todavía no está ASIGNADO, no hay que liberarlo
	        lineaBitacora("Misión cancelada."); //Bitacora
	        this.estado = EstadoMision.CANCELADA; //Mision cancelada
	        return;
	    }

	    if (this.getEstado() == EstadoMision.LISTA) { //Una mision lista puede ser cancelada
	        // El cohete está ASIGNADO a esta misión y hay que liberarlo
	        if (!this.cohete.liberar()) { //Intentamos liberar el cohete. Si no se puede, excepcion
	            throw new OperacionNoPermitidaException("No se ha podido liberar el cohete " + cohete.getCodigo() + " (estado: " + cohete.getEstado() + "); la misión no se cancela.");
	        }
	        
	        lineaBitacora("Cohete disponible."); //Bitacora
	        lineaBitacora("Misión cancelada."); //Bitacora
	        this.estado = EstadoMision.CANCELADA; //Mision cancelada
	        return;
	    }

	    // Si la mision esta LANZADA, COMPLETADA o CANCELADA: no se puede cancelar
	    throw new OperacionNoPermitidaException("No se puede cancelar la misión " + this.getCodigo() + " en estado " + this.getEstado() + ".");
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
