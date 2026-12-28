package ucam.poo.mision.flota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ucam.poo.mision.comun.ElementoNoEncontradoException;
import ucam.poo.mision.comun.Identificable;

/** Guarda los cohetes y las cargas de la agencia y permite buscarlos por su código. */
public class RegistroFlota {
	private final Map<String, Cohete> cohetes = new HashMap<>();
	private final Map<String, CargaUtil> cargas = new HashMap<>();
	
	/** Constructor vacío para RegistroFlota */
	public RegistroFlota() {
		
	}

	/**
	 * Da de alta un cohete. Da un error si es null o si ya existe.
	 *
	 * @param cohete cohete que se quiere guardar
	 */
	public void altaCohete(Cohete cohete) {
		if (cohete == null) {
			throw new IllegalArgumentException("El cohete no puede ser null");
		}
		if (cohetes.containsKey(cohete.getCodigo())) {
			throw new IllegalArgumentException("Ya existe el cohete " + cohete.getCodigo());
		}
		cohetes.put(cohete.getCodigo(), cohete);
	}

	/**
	 * Da de alta una carga. Da un error si es null o si ya existe.
	 *
	 * @param carga carga que se quiere guardar
	 */
	public void altaCarga(CargaUtil carga) {
		if (carga == null) {
			throw new IllegalArgumentException("La carga no puede ser null");
		}
		if (cargas.containsKey(carga.getCodigo())) {
			throw new IllegalArgumentException("Ya existe la carga " + carga.getCodigo());
		}
		cargas.put(carga.getCodigo(), carga);
	}

	/**
	 * Da de baja un cohete. Da un error si no existe o si está asignado a una misión.
	 *
	 * @param codigo código del cohete
	 * @throws ElementoNoEncontradoException si no existe ese cohete
	 * @throws CoheteNoDisponibleException si el cohete está asignado a una misión
	 */
	public void bajaCohete(String codigo) throws ElementoNoEncontradoException, CoheteNoDisponibleException {
		Cohete cohete = buscarCohete(codigo);
		if (cohete.getEstado() == EstadoCohete.ASIGNADO) {
			throw new CoheteNoDisponibleException("No se puede dar de baja " + codigo + ": está asignado a una misión");
		}
		cohetes.remove(codigo);
	}

	/**
	 * Da de baja una carga. Antes hay que comprobar que no está en una misión activa.
	 *
	 * @param codigo código de la carga
	 * @throws ElementoNoEncontradoException si no existe esa carga
	 */
	public void bajaCarga(String codigo) throws ElementoNoEncontradoException {
		buscarCarga(codigo);
		cargas.remove(codigo);
	}

	/**
	 * Busca un cohete por su código. Para cambiar sus datos se usan sus setters.
	 *
	 * @param codigo código del cohete
	 * @return el cohete encontrado
	 * @throws ElementoNoEncontradoException si no existe ese cohete
	 */
	public Cohete buscarCohete(String codigo) throws ElementoNoEncontradoException {
		Cohete cohete = cohetes.get(codigo);
		if (cohete == null) {
			throw new ElementoNoEncontradoException("No existe el cohete " + codigo);
		}
		return cohete;
	}

	/**
	 * Busca una carga por su código. Para cambiar sus datos se usan sus setters.
	 *
	 * @param codigo código de la carga
	 * @return la carga encontrada
	 * @throws ElementoNoEncontradoException si no existe esa carga
	 */
	public CargaUtil buscarCarga(String codigo) throws ElementoNoEncontradoException {
		CargaUtil carga = cargas.get(codigo);
		if (carga == null) {
			throw new ElementoNoEncontradoException("No existe la carga " + codigo);
		}
		return carga;
	}

	/**
	 * Busca un elemento de la flota por su código, sea un cohete o una carga.
	 *
	 * @param codigo código del elemento
	 * @return el elemento encontrado
	 * @throws ElementoNoEncontradoException si no existe ningún elemento con ese código
	 */
	public Identificable buscar(String codigo) throws ElementoNoEncontradoException {
		Identificable elemento = cohetes.get(codigo);
		if (elemento == null) {
			elemento = cargas.get(codigo);
		}
		if (elemento == null) {
			throw new ElementoNoEncontradoException("No existe ningún elemento con el código " + codigo);
		}
		return elemento;
	}

	/**
	 * Devuelve una copia de la lista de cohetes.
	 *
	 * @return la lista de cohetes guardados
	 */
	public List<Cohete> listarCohetes() {
		return new ArrayList<>(cohetes.values());
	}

	/**
	 * Devuelve una copia de la lista de cargas.
	 *
	 * @return la lista de cargas guardadas
	 */
	public List<CargaUtil> listarCargas() {
		return new ArrayList<>(cargas.values());
	}

}
