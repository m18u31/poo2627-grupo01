package ucam.poo.mision.flota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ucam.poo.mision.comun.ElementoNoEncontradoException;
import ucam.poo.mision.comun.Identificable;

//Registro de cohetes y cargas de la agencia, se localizan por su código
public class RegistroFlota {
	private final Map<String, Cohete> cohetes = new HashMap<>();
	private final Map<String, CargaUtil> cargas = new HashMap<>();

	//Alta de un cohete, lanza IllegalArgumentException si es null o ya existe
	public void altaCohete(Cohete cohete) {
		if (cohete == null) {
			throw new IllegalArgumentException("El cohete no puede ser null");
		}
		if (cohetes.containsKey(cohete.getCodigo())) {
			throw new IllegalArgumentException("Ya existe el cohete " + cohete.getCodigo());
		}
		cohetes.put(cohete.getCodigo(), cohete);
	}

	//Alta de una carga, lanza IllegalArgumentException si es null o ya existe
	public void altaCarga(CargaUtil carga) {
		if (carga == null) {
			throw new IllegalArgumentException("La carga no puede ser null");
		}
		if (cargas.containsKey(carga.getCodigo())) {
			throw new IllegalArgumentException("Ya existe la carga " + carga.getCodigo());
		}
		cargas.put(carga.getCodigo(), carga);
	}

	//Baja de un cohete, no se puede si está asignado a una misión
	public void bajaCohete(String codigo) throws ElementoNoEncontradoException, CoheteNoDisponibleException {
		Cohete cohete = buscarCohete(codigo);
		if (cohete.getEstado() == EstadoCohete.ASIGNADO) {
			throw new CoheteNoDisponibleException("No se puede dar de baja " + codigo + ": está asignado a una misión");
		}
		cohetes.remove(codigo);
	}

	//Baja de una carga (la agencia debe comprobar antes que no esté en una misión activa)
	public void bajaCarga(String codigo) throws ElementoNoEncontradoException {
		buscarCarga(codigo);
		cargas.remove(codigo);
	}

	//Busca un cohete, para modificarlo se usan sus setters
	public Cohete buscarCohete(String codigo) throws ElementoNoEncontradoException {
		Cohete cohete = cohetes.get(codigo);
		if (cohete == null) {
			throw new ElementoNoEncontradoException("No existe el cohete " + codigo);
		}
		return cohete;
	}

	//Busca una carga, para modificarla se usan sus setters
	public CargaUtil buscarCarga(String codigo) throws ElementoNoEncontradoException {
		CargaUtil carga = cargas.get(codigo);
		if (carga == null) {
			throw new ElementoNoEncontradoException("No existe la carga " + codigo);
		}
		return carga;
	}

	//Busca cualquier elemento de la flota por su código, sea cohete o carga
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

	//Lista de cohetes (una copia)
	public List<Cohete> listarCohetes() {
		return new ArrayList<>(cohetes.values());
	}

	//Lista de cargas (una copia)
	public List<CargaUtil> listarCargas() {
		return new ArrayList<>(cargas.values());
	}

}
