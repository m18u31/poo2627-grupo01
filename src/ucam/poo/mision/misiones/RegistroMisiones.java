package ucam.poo.mision.misiones;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ucam.poo.mision.comun.ElementoNoEncontradoException;

/**
 * Registro de las misiones de la agencia localizadas por su código.
 * <p>
 * Guarda las misiones en un LinkedHashMap con el código como clave y además se conserva el orden en que se dieron de alta.
 */
public class RegistroMisiones {
	/** Misiones registradas indexadas por su código. */
	private final Map<String, Mision> misiones = new LinkedHashMap<>();
	
	/** Constructor vacío para RegistroMisiones */
	public RegistroMisiones() {
		
	}

	/**
	 * Da de alta una misión en el registro.
	 *
	 * @param mision                    misión que se registra
	 * @throws IllegalArgumentException si la misión es null o ya existe una con el mismo código
	 */
	public void alta(Mision mision) {
		if (mision == null) {
			throw new IllegalArgumentException("La misión no puede ser null.");
		}
		if (misiones.containsKey(mision.getCodigo())) {
			throw new IllegalArgumentException("Ya existe la misión " + mision.getCodigo() + ".");
		}
		misiones.put(mision.getCodigo(), mision);
	}

	/**
	 * Busca una misión por su código.
	 * <p>
	 * Devuelve la misión real (no una copia) y se podrá modificar con sus propios métodos.
	 *
	 * @param codigo                         código de la misión
	 * @throws ElementoNoEncontradoException si no existe ninguna misión con ese código
	 * @return la misión con ese código
	 */
	public Mision buscar(String codigo) throws ElementoNoEncontradoException {
		Mision mision = misiones.get(codigo);
		if (mision == null) {
			throw new ElementoNoEncontradoException("No existe la misión " + codigo + ".");
		}
		return mision;
	}

	/**
	 * Da de baja una misión.
	 * <p>
	 * Solo se pueden dar de baja misiones planificadas, canceladas o completadas.
	 * Una misión lista tiene un cohete asignado, así que antes hay que cancelarla para liberarlo.
	 * Una misión lanzada no se puede dar de baja.
	 *
	 * @param codigo                         código de la misión
	 * @throws ElementoNoEncontradoException si no existe ninguna misión con ese código
	 * @throws OperacionNoPermitidaException si la misión está lista o lanzada
	 */
	public void baja(String codigo) throws ElementoNoEncontradoException {
		Mision mision = buscar(codigo);
		EstadoMision estado = mision.getEstado();
		if (estado == EstadoMision.LISTA || estado == EstadoMision.LANZADA) {
			throw new OperacionNoPermitidaException("No se puede dar de baja la misión " + codigo + " en estado " + estado + ".");
		}
		misiones.remove(codigo);
	}

	/**
	 * Indica si existe una misión con el código dado.
	 *
	 * @param codigo código de la misión
	 * @return devuelve true si existe y false si no existe
	 */
	public boolean contiene(String codigo) {
		return misiones.containsKey(codigo);
	}

	/**
	 * Devuelve todas las misiones en el orden en que se dieron de alta.
	 * <p>
	 * La lista es una copia (añadir o quitar elementos de ella no cambia el registro).
	 *
	 * @return lista con todas las misiones
	 */
	public List<Mision> listar() {
		List<Mision> resultado = new ArrayList<>();
		for (Mision mision : misiones.values()) {
			resultado.add(mision);
		}
		return resultado;
	}
	
	/**
	 * Devuelve las misiones que están en alguno de los estados indicados.
	 *
	 * @param estados estados que se buscan
	 * @return lista nueva con las misiones que están en alguno de esos estados (o vacía si estados es null)
	 */
	public List<Mision> listarPorEstados(EstadoMision[] estados) {
		List<Mision> resultado = new ArrayList<>();
		if (estados == null) {
			return resultado; // sin estados que buscar, la lista queda vacía
		}
		for (Mision mision : misiones.values()) {
			for (EstadoMision estado : estados) {
				if (mision.getEstado() == estado) {
					resultado.add(mision);
					break; // una vez añadida no hace falta comprobar más estados
				}
			}
		}
		return resultado;
	}

	/**
	 * Devuelve el número de misiones registradas.
	 *
	 * @return número de misiones
	 */
	public int getNumMisiones() {
		return misiones.size();
	}
}
