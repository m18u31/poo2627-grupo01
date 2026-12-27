package ucam.poo.mision.misiones;

import java.util.HashSet;
//Importar paquetes necesarios del proyecto o externos
import java.util.List;
import java.util.Objects;
import java.util.Set;

import ucam.poo.mision.comun.Identificable;
import ucam.poo.mision.flota.*;

/**
 * Misión espacial: base común de las misiones tripuladas y no tripuladas.
 * <p>
 * Una misión tiene un código único, un nombre, un tipo, una fecha prevista de lanzamiento, un cohete, un conjunto de cargas útiles,
 * un estado y una bitacora propia en la que se anota cada cambio relevante.
 * <p>
 * Sus datos solo se pueden modificar mientras está planificada.
 * Para pasar a lista y para lanzarse debe cumplir las reglas de seguridad. Si incumple alguna, la operación se impide con una
 * excepcion (ReglaSeguridadException) y el motivo queda anotado en la bitácora.
 * <p>
 * Cada subclase calcula de forma distinta su masa total de lanzamiento y puede añadir sus propias reglas de seguridad.
 */
public abstract class Mision implements Identificable {
	//Atributos
	/** Código único de la misión, con el formato {@code MIS-n}. */
	private final String codigo;
	/** Nombre de la misión. */
	private String nombre;
	/** Tipo de la misión. */
	private TipoMision tipo;
	/** Fecha prevista de lanzamiento. */
	private String fechaLanzamiento;
	/** Cohete seleccionado para la misión. */
	private Cohete cohete;
	/** Cargas útiles de la misión. Nunca es null. Si no hay cargas, está vacío. */
	private Set<CargaUtil> cargas = new HashSet<>();
	/** Estado actual de la misión. */
	private EstadoMision estado;
	/** Bitácora propia de la misión. Se crea con la misión y no se comparte. */
	private final Bitacora bitacora = new Bitacora();
	/** Prefijo de los códigos de misión. */
	private static final String PREFIJO_CODIGO = "MIS-";
	/** Contador para generar el siguiente código de misión. */
	private static int numCodigo=0;
	
	//Constructor
	/**
	 * Crea una misión planificada con su bitácora y le asigna un código único.
	 * <p>
	 * El código se asigna al final, de modo que, si alguno de estos datos no es válido, no se gasta ningún número del código.
	 *
	 * @param nombre                    nombre de la misión. No puede ser null ni estar vacío
	 * @param tipo                      tipo de la misión. No puede ser null
	 * @param fechaLanzamiento          fecha prevista de lanzamiento. No puede ser null ni estar vacía
	 * @param cohete                    cohete seleccionado para la misión. No puede ser null
	 * @param cargas                    cargas de la misión. Si es null, significa que la misión no lleva cargas. No puede contener elementos null
	 * @throws IllegalArgumentException si alguno de los datos no es válido
	 */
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
	/**
	 * Devuelve el código único de la misión.
	 *
	 * @return código de la misión
	 */
	@Override
	public String getCodigo() {
		return this.codigo;
	}
	
	/**
	 * Devuelve el nombre de la misión.
	 *
	 * @return nombre de la misión
	 */
	public String getNombre() {
		return this.nombre;
	}
	
	/**
	 * Devuelve el tipo de la misión.
	 *
	 * @return tipo de la misión
	 */
	public TipoMision getTipo() {
		return this.tipo;
	}
	
	/**
	 * Devuelve la fecha de lanzamiento.
	 *
	 * @return fecha de lanzamiento
	 */
	public String getFechaLanzamiento() {
		return this.fechaLanzamiento;
	}
	
	/**
	 * Devuelve el cohete seleccionado para la misión.
	 *
	 * @return cohete de la misión
	 */
	public Cohete getCohete() {
		return this.cohete;
	}
	
	/**
	 * Devuelve las cargas útiles de la misión.
	 * <p>
	 * El Set devuelto es una copia y modificarlo no cambia las cargas de la misión.
	 *
	 * @return copia del Set de cargas. Vacío si la misión no lleva cargas
	 */
	public Set<CargaUtil> getCargas() {
	    Set<CargaUtil> copia = new HashSet<>(this.cargas);
    	return copia;
	}
	
	/**
	 * Devuelve el estado actual de la misión.
	 *
	 * @return estado de la misión
	 */
	public EstadoMision getEstado() {
		return this.estado;
	}
	
	/**
	 * Devuelve la masa total de lanzamiento de la misión en kg.
	 * <p>
	 * Se calcula en el momento de la consulta, así que siempre refleja las cargas y la tripulación actuales.
	 *
	 * @return masa total de lanzamiento en kg
	 */
	public double getMasaTotal() {
		return this.calcularMasaTotal();
	}
	
	/**
	 * Devuelve las entradas de la bitácora de la misión.
	 * <p>
	 * La lista devuelta es una copia y modificarla no cambia la bitácora.
	 *
	 * @return copia de las entradas de la bitácora, cada una con su fecha y su texto
	 */
	public List<String> getBitacora() {
		return bitacora.getEntradas();
	}
	
	//Setters
	/**
	 * Cambia el nombre de la misión y lo anota en la bitácora.
	 *
	 * @param nombre                         nuevo nombre de la misión
	 * @throws IllegalArgumentException      si el nombre es null o está vacío
	 * @throws OperacionNoPermitidaException si la misión no está planificada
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
	 * Cambia el tipo de la misión y lo anota en la bitácora.
	 *
	 * @param tipo                           nuevo tipo de la misión
	 * @throws IllegalArgumentException      si el tipo es null
	 * @throws OperacionNoPermitidaException si la misión no está planificada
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
	 * Cambia la fecha prevista de lanzamiento y lo anota en la bitácora.
	 *
	 * @param fechaLanzamiento               nueva fecha prevista de lanzamiento
	 * @throws IllegalArgumentException      si la fecha es null o está vacía
	 * @throws OperacionNoPermitidaException si la misión no está planificada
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
	 * Selecciona el cohete de la misión y lo anota en la bitácora.
	 * <p>
	 * El cohete no se asigna (no cambia de estado) hasta que la misión pasa a lista.
	 *
	 * @param cohete                         cohete seleccionado para la misión
	 * @throws IllegalArgumentException      si el cohete es null
	 * @throws OperacionNoPermitidaException si la misión no está planificada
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
	 * Sustituye las cargas de la misión y lo anota en la bitácora.
	 * <p>
	 * Se guarda una copia del conjunto recibido para que cambiarlo desde fuera no afecte a la misión.
	 *
	 * @param cargas                         nuevas cargas de la misión. null significa que la misión no lleva cargas
	 * @throws IllegalArgumentException      si el Set contiene alguna carga null
	 * @throws OperacionNoPermitidaException si la misión no está planificada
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
	
	/**
	 * Crea una entrada en la bitácora de la misión con la fecha actual.
	 *
	 * @param linea texto de la entrada
	 * @return devuelve true si se ha anotado y false si el texto es null o está vacio
	 */
	protected boolean lineaBitacora(String linea) {
		return bitacora.anadir(linea);
	}
	
	/**
	 * Comprueba que la misión está planificada. Si no lo está, lanza una excepción.
	 * <p>
	 * La usan todos los métodos que modifican los datos de la misión.
	 *
	 * @param operacion                      descripción de la operación para el mensaje de error
	 * @throws OperacionNoPermitidaException si la misión no está planificada
	 */
	protected void comprobarPlanificada(String operacion) {
		if (this.getEstado() != EstadoMision.PLANIFICADA) {
			throw new OperacionNoPermitidaException("No se puede " + operacion + " la misión " + this.getCodigo() + " en estado " + this.getEstado() + ".");
		}
	}
	
	/**
	 * Devuelve el número de cargas útiles de la misión.
	 *
	 * @return número de cargas
	 */
	public int calculaNumCargas() {
		return cargas.size();
	}
	
	/**
	 * Calcula la masa total de lanzamiento (la suma de las masas efectivas de las cargas).
	 * <p>
	 * Las subclases la redefinen para añadir lo que corresponda a cada tipo de misión.
	 *
	 * @return masa total de lanzamiento en kg
	 */
	protected double calcularMasaTotal() {
		double masaTotal=0;
		for (CargaUtil carga : cargas) { //Recorremos las cargas
		    masaTotal = masaTotal + carga.getMasaEfectiva(); //Se van sumando
		}
		return masaTotal;
	}
	
	//Metodos de seguridad
	/**
	 * Regla 1: Comprueba que la masa total de lanzamiento no supera la capacidad máxima de carga del cohete.
	 *
	 * @throws ReglaSeguridadException si la masa total supera la capacidad del cohete
	 */
	private void seguridadMasas() throws ReglaSeguridadException {
		double masa = calcularMasaTotal();
		if (masa > cohete.getCapacidadCargaMaxima()) {
			throw new ReglaSeguridadException(ReglaSeguridad.MASA, "La masa total (" + masa + " kg) supera la capacidad del cohete " + cohete.getCodigo() + " (" + cohete.getCapacidadCargaMaxima() + " kg).");
		}
	}
	
	/**
	 * Regla 5: Comprueba que el cohete está disponible para la misión.
	 * <p>
	 * Durante la planificacion, el cohete debe estar DISPONIBLE. Con la mision lista, debe estar ASIGNADO.
	 *
	 * @throws ReglaSeguridadException si el cohete está en mantenimiento, retirado o no está en el estado esperado
	 */
	private void seguridadCohete() throws ReglaSeguridadException {
		boolean correcto = (this.getEstado() == EstadoMision.PLANIFICADA && cohete.getEstado() == EstadoCohete.DISPONIBLE) || (this.getEstado() == EstadoMision.LISTA && cohete.getEstado() == EstadoCohete.ASIGNADO);
		if (!correcto) {
			throw new ReglaSeguridadException(ReglaSeguridad.COHETE, "El cohete " + cohete.getCodigo() + " no está disponible (estado: " + cohete.getEstado() + ").");
	    }
	}

	//Comprobacion de todo
	/**
	 * Comprueba todas las reglas de seguridad comunes de la misión.
	 * <p>
	 * Las subclases la redefinen para incluir sus propias reglas (en orden).
	 *
	 * @throws ReglaSeguridadException con la primera regla incumplida
	 */
	protected void seguridadTotal() throws ReglaSeguridadException {
		seguridadMasas();
		seguridadCohete();
	}
	
	//Cambios de estado de la mision
	/**
	 * Pasa la misión de planificada a lista si cumple todas las reglas de seguridad y asigna el cohete a la misión.
	 * <p>
	 * Si se incumple alguna regla, la misión sigue planificada y el motivo se incluye en la bitácora.
	 *
	 * @throws ReglaSeguridadException       si se incumple alguna regla de seguridad o el cohete no se puede asignar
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
	 * <p>
	 * Si se incumple alguna regla, el lanzamiento se aborta, la misión sigue lista y el motivo se incluye en la bitácora.
	 *
	 * @throws ReglaSeguridadException       si se incumple alguna regla de seguridad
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
	
	/**
	 * Pasa la misión de lanzada a completada y cierra el cohete.
	 * <p>
	 * Si el cohete es reutilizable vuelve a estar disponible. Si no lo es, queda retirado. Todo se incluye en la bitácora.
	 *
	 * @throws OperacionNoPermitidaException si la misión no está lanzada o si el cohete no estaba asignado
	 */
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
	 * <p>
	 * Si la misión estaba lista, el cohete vuelve a quedar disponible. Todo se incluye en la bitácora.
	 *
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
	
    /**
	 * Dos misiones son iguales si son de la misma clase y tienen el mismo código.
	 *
	 * @param otro objeto con el que se compara
	 * @return devuelve true si las misiones son iguales
	 */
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
    /**
     * Devuelve el hash de la misión calculado a partir de su código.
     *
     * @return código hash de la misión
     */
    @Override
    public int hashCode() {
    	return Objects.hash(this.codigo);
    }
    
    /**
     * Devuelve la descripción (String) de la misión.
     *
     * @return descripción de la misión
     */
    @Override
    public String toString() {
        String texto = "Misión [" + codigo + "] " + nombre
        		+ " - Tipo: " + tipo
        		+ " - Fecha: " + fechaLanzamiento
        		+ " - Estado: " + estado
        		+ " - Cohete: " + (cohete != null ? cohete.getCodigo() : "no asignado")
        		+ " - Cargas(" + calculaNumCargas() + "): " + this.cargas
        		+ " - Masa total: " + getMasaTotal() + " kg";
        return texto;
    }
}
