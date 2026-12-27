package ucam.poo.mision.comun;

import java.util.LinkedHashMap;
import java.util.Map;

import ucam.poo.mision.flota.RegistroFlota;
import ucam.poo.mision.misiones.OperacionNoPermitidaException;
import ucam.poo.mision.misiones.RegistroMisiones;
import ucam.poo.mision.tripulacion.Tripulante;

/**
 * Agencia espacial que gestiona el Centro de Control de Misiones.
 * <p>
 * Tiene un nombre y una sede, y mantiene el registro de sus cohetes, cargas útiles, astronautas y misiones. 
 * Permite dar de alta, dar de baja, consultar y listar cada tipo de elemento, localizarlo por su código y generar los informes.
 * <p>
 * Los cohetes y las cargas se guardan en un RegistroFlota y las misiones en un RegistroMisiones. 
 * Los astronautas se guardan, de momento, en un mapa propio que se sustituirá por RegistroAstronautas.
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

	/**
	 * Astronautas de la agencia indexados por su identificador.
	 * Provisional: se sustituirá por RegistroAstronautas.
	 */
	private final Map<String, Tripulante> astronautas = new LinkedHashMap<>();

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
	
	
	
	// ---------------------------------------------------------------- Cargas
	
	
	
	// ---------------------------------------------------------------- Astronautas
	
	
	
	// ---------------------------------------------------------------- Misiones
	
	
	
	// ---------------------------------------------------------------- Más
}
