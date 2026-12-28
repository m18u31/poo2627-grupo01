package ucam.poo.mision.comun;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import ucam.poo.mision.flota.RegistroFlota;
import ucam.poo.mision.flota.Cohete;
import ucam.poo.mision.flota.CargaUtil;
import ucam.poo.mision.flota.CoheteNoDisponibleException;
import ucam.poo.mision.misiones.EstadoMision;
import ucam.poo.mision.misiones.Mision;
import ucam.poo.mision.misiones.OperacionNoPermitidaException;
import ucam.poo.mision.misiones.RegistroMisiones;
import ucam.poo.mision.tripulacion.*;

/**
 * Agencia espacial que gestiona el Centro de Control de Misiones.
 * <p>
 * Se Aplica el patrón Facade que ofrece un único punto de entrada a flota, tripulación y misiones, de modo que los clientes 
 * no necesitan conocer los registros ni cómo se guardan los datos.
 * <p>
 * Tiene un nombre y una sede, y mantiene el registro de sus cohetes, cargas útiles, astronautas y misiones. 
 * Permite dar de alta, dar de baja, consultar y listar cada tipo de elemento, localizarlo por su código y generar los informes.
 * <p>
 * Los cohetes y las cargas se guardan en un RegistroFlota, las misiones en un RegistroMisiones y os astronautas en un RegistroTripulantes.
 * <p>
 * Para modificar un elemento se busca por su código y se usan sus propios métodos.
 */
public class AgenciaEspacial {

	/** Nombre de la agencia. */
	private String nombre;

	/** Sede de la agencia. */
	private String sede;

	/** Registro de cohetes y cargas útiles. */
	private final RegistroFlota flota = new RegistroFlota();

	/** Registro de misiones. */
	private final RegistroMisiones misiones = new RegistroMisiones();
	
	/** Registro de tripulantes. */
	private final RegistroTripulantes tripulantes = new RegistroTripulantes();

	
	/**
	 * Crea una agencia espacial vacía.
	 *
	 * @param nombre                    nombre de la agencia
	 * @param sede                      sede de la agencia
	 * @throws IllegalArgumentException si el nombre o la sede son null o están vacíos
	 */
	public AgenciaEspacial(String nombre, String sede) {
		// Si algo falla, lanza IllegalArgumentException
		setNombre(nombre);
		setSede(sede);
	}

	//Getters
	/**
	 * Devuelve el nombre de la agencia.
	 *
	 * @return nombre de la agencia
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Devuelve la sede de la agencia.
	 *
	 * @return sede de la agencia
	 */
	public String getSede() {
		return sede;
	}
	
	//Setters
	/**
	 * Cambia el nombre de la agencia.
	 *
	 * @param nombre                    nombre de la agencia
	 * @throws IllegalArgumentException si el nombre es null o está vacío
	 */
	public void setNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre de la agencia no puede estar vacío.");
		}
		
		this.nombre = nombre;
	}
	
	/**
	 * Cambia el nombre de la sede.
	 *
	 * @param sede                      nombre de la sede
	 * @throws IllegalArgumentException si la sede es null o está vacío
	 */
	public void setSede(String sede) {
		if (sede == null || sede.isBlank()) {
			throw new IllegalArgumentException("El nombre de la sede no puede estar vacío.");
		}
		
		this.sede = sede;
	}
	
	// ---------------------------------------------------------------- Cohetes
	
	/**
	 * Da de alta un cohete.
	 *
	 * @param cohete                    cohete que se registra
	 * @throws IllegalArgumentException si el cohete es null o ya existe
	 */
	public void altaCohete(Cohete cohete) {
		flota.altaCohete(cohete);
	}

	/**
	 * Da de baja un cohete que no esté asignado a una misión.
	 *
	 * @param codigo                         código del cohete
	 * @throws ElementoNoEncontradoException si no existe ese cohete
	 * @throws CoheteNoDisponibleException   si el cohete está asignado a una misión
	 */
	public void bajaCohete(String codigo) throws ElementoNoEncontradoException, CoheteNoDisponibleException {
		flota.bajaCohete(codigo);
	}

	/**
	 * Busca un cohete por su código.
	 *
	 * @param codigo                         código del cohete
	 * @throws ElementoNoEncontradoException si no existe ese cohete
	 * @return el cohete encontrado
	 */
	public Cohete buscarCohete(String codigo) throws ElementoNoEncontradoException {
		return flota.buscarCohete(codigo);
	}

	/**
	 * Devuelve una copia de la lista de cohetes.
	 *
	 * @return lista nueva con los cohetes
	 */
	public List<Cohete> listarCohetes() {
		return flota.listarCohetes();
	}
	
	
	
	// ---------------------------------------------------------------- Cargas
	
	/**
	 * Da de alta una carga útil.
	 *
	 * @param carga                     carga que se registra
	 * @throws IllegalArgumentException si la carga es null o ya existe
	 */
	public void altaCarga(CargaUtil carga) {
		flota.altaCarga(carga);
	}

	/**
	 * Da de baja una carga útil.
	 *
	 * @param codigo                         código de la carga
	 * @throws ElementoNoEncontradoException si no existe esa carga
	 */
	public void bajaCarga(String codigo) throws ElementoNoEncontradoException {
		flota.bajaCarga(codigo);
	}

	/**
	 * Busca una carga útil por su código.
	 *
	 * @param codigo                         código de la carga
	 * @throws ElementoNoEncontradoException si no existe esa carga
	 * @return la carga encontrada
	 */
	public CargaUtil buscarCarga(String codigo) throws ElementoNoEncontradoException {
		return flota.buscarCarga(codigo);
	}

	/**
	 * Devuelve una copia de la lista de cargas.
	 *
	 * @return lista nueva con las cargas
	 */
	public List<CargaUtil> listarCargas() {
		return flota.listarCargas();
	}
	
	
	// ---------------------------------------------------------------- Astronautas
	
	/**
	 * Da de alta un tripulante en la agencia espacial
	 * @param tripulante tripulante que se da de alta
	 * @throws IllegalArgumentException si el tripulante es null o ya existe otro con el mismo código
	 */
	public void altaTripulante (Tripulante tripulante) {
		tripulantes.altaTripulante(tripulante);
	}
	
	/**
	 * Busca un Tripulante por un código 
	 * @param codigo código del tripulante
	 * @return Objeto de tipo Tripulante encontrado
	 * @throws ElementoNoEncontradoException si no existe ningún tripulante con el código indicado
	 */
	public Tripulante buscarTripulante (String codigo) throws ElementoNoEncontradoException {
		return tripulantes.buscar(codigo);
	}
	/**
	 * Da de baja un tripulante de la agencia espacial
	 * @param codigo código del tripulante
	 * @throws ElementoNoEncontradoException si no existe ningún tripulante con el código indicado
	 */
	public void bajaTripulante (String codigo) throws ElementoNoEncontradoException {
		tripulantes.baja(codigo);
	}
	/**
	 * Devuelve la lista de tripulantes contenida en el registro ordenados por apellidos y nombre
	 * @return lista de tripulantes ordenada por apellidos y nombre
	 */
	public List<Tripulante> listarTripulantes(){
		return tripulantes.listadoTripulantes();
	}
	
	
	
	// ---------------------------------------------------------------- Misiones
	
	/**
	 * Da de alta una misión.
	 *
	 * @param mision                    misión que se registra
	 * @throws IllegalArgumentException si la misión es null o ya existe
	 */
	public void altaMision(Mision mision) {
		misiones.alta(mision);
	}

	/**
	 * Da de baja una misión planificada, cancelada o completada.
	 *
	 * @param codigo                         código de la misión
	 * @throws ElementoNoEncontradoException si no existe esa misión
	 * @throws OperacionNoPermitidaException si la misión está lista o lanzada
	 */
	public void bajaMision(String codigo) throws ElementoNoEncontradoException {
		misiones.baja(codigo);
	}

	/**
	 * Busca una misión por su código.
	 *
	 * @param codigo                         código de la misión
	 * @throws ElementoNoEncontradoException si no existe esa misión
	 * @return la misión encontrada
	 */
	public Mision buscarMision(String codigo) throws ElementoNoEncontradoException {
		return misiones.buscar(codigo);
	}

	/**
	 * Devuelve todas las misiones en el orden en que se dieron de alta.
	 *
	 * @return lista nueva con las misiones
	 */
	public List<Mision> listarMisiones() {
		return misiones.listar();
	}
	
	
	
	
	// ---------------------------------------------------------------- Informes
	
	/**
	 * Escribe en un fichero el listado de misiones planificadas y listas.
	 * 
	 *
	 * @param fichero      ruta del fichero
	 * @throws IOException si no se puede escribir el fichero
	 */
	public void generarInformeMisiones(String fichero) throws IOException {
		EstadoMision[] estados = { EstadoMision.PLANIFICADA, EstadoMision.LISTA };
		GeneradorInformes.informeMisiones(fichero, misiones.listarPorEstados(estados));
	}
	/**
	 * Escribe en un fichero el listado de astronautas ordenado por apellidos y nombre (variante A). Están incluidos su código y experiencia computable.
	 * @param fichero nombre del fichero
	 * @throws IOException si no se puede escribir en el fichero
	 */
	
	public void generarInformeTripulantes(String fichero) throws IOException{
		GeneradorInformes.informeTripulantes(fichero, tripulantes.listadoTripulantes());
	}
	
	
	// ---------------------------------------------------------------- Otros
	
	/**
	 * Devuelve todos los elementos de la agencia (cohetes, cargas, astronautas y misiones) en una sola lista.
	 * <p>
	 * La lista es de tipo Identificable y por lo tanto trata por igual los objetos independientemente de la clase.
	 *
	 * @return lista con todos los elementos de la agencia
	 */
	public List<Identificable> listarTodos() {
		List<Identificable> todos = new ArrayList<>();
		
		for (Cohete cohete : flota.listarCohetes()) {
			todos.add(cohete);
		}
		for (CargaUtil carga : flota.listarCargas()) {
			todos.add(carga);
		}
		for (Tripulante tripulante : tripulantes.listadoTripulantes()) {
			todos.add(tripulante);
		}
		for (Mision mision : misiones.listar()) {
			todos.add(mision);
		}
		
		return todos;
	}
	
	/**
	 * Devuelve (String) el nombre, la sede y el número de elementos de cada tipo.
	 *
	 * @return descripción de la agencia
	 */
	@Override
	public String toString() {
		return "Agencia " + nombre + " (" + sede + ") - Cohetes: " + flota.listarCohetes().size() + " - Cargas: " + flota.listarCargas().size() + " - Astronautas: " + tripulantes.getNumTripulantes() + " - Misiones: " + misiones.getNumMisiones();
	}
	
}
