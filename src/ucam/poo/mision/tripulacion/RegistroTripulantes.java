package ucam.poo.mision.tripulacion;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ucam.poo.mision.comun.*;

/**
 * Utilizamos LinkedHashMap para representar la colección de tripulantes.
	 * Nos permite buscar tripulantes por clave. 
	 * se podría haber utilizado HashMap porque ya ordenamos explícitamente los tripulantes.
	 * LinkedHashMap sirve por si dos o más tripulantes tienen el mismo nombre y apellidos ya que los ordenará por orden de alta.
	 * Esta clase añade un nivel de abstracción y sigue los principios de bajo acoplamiento compatible con el patrón de diseño Repository. 
	 * De este modo, los cambios realizados en el futuro en esta clase no afectarán a la clase AgenciaEspacial.
 */
public class RegistroTripulantes {
	
	private final Map<String,Tripulante> tripulantes = new LinkedHashMap<>();
	
	/** Constructor vacío para RegistroTripulantes */
	public RegistroTripulantes() {
		
	}
	
	/**
	 * Método para dar de alta a un tripulante.Manejamos los casos en que ya existe o es null.
	 * @param tripulante El tripulante que queremos dar de alta
	 */
	public void altaTripulante(Tripulante tripulante) {
		
		if (tripulante == null) {
			throw new IllegalArgumentException("El tripulante no puede ser null");
			
		}
		
		if (tripulantes.containsKey(tripulante.getCodigo())) {
			throw new IllegalArgumentException("Ya existe el tripulante " + tripulante.getCodigo());
		}
		tripulantes.put(tripulante.getCodigo(), tripulante);
		
	}
	/**
	 * Devuelve un Tripulante a partir de un código si éste existe
	 * @param codigo Código identificador para la búsqueda
	 * @return Tripulante encontrado
	 * @throws ElementoNoEncontradoException Si no se encuentra el tripulante
	 */
	public Tripulante buscar (String codigo) throws ElementoNoEncontradoException{
		
		Tripulante tripulante = tripulantes.get(codigo);
		if (tripulante == null) {
			throw new ElementoNoEncontradoException("No existe el tripulante " + codigo);
		}
		return tripulante;
	}
	/**
	 * Permite dar de baja a un tripulante por su código. Se utiliza el método buscar(String codigo) 
	 * Sie el Tripulante existe se da de baja.
	 * @param codigo código del tripulante que se dará de baja
	 * @throws ElementoNoEncontradoException Si el tripulante no existe
	 */
	
	public void baja(String codigo) throws ElementoNoEncontradoException {
		
		
		if(buscar(codigo)==null) {
			throw new ElementoNoEncontradoException("No existe el tripulante " + codigo);
		}
		tripulantes.remove(codigo);
	}
	
	/**
	 * Devuelve una lista de tripulantes ordenados por apellido y nombre
	 * @return lista de tripulantes ordenada por apellido y nombre 
	 */
	public List<Tripulante> listadoTripulantes (){
		
		List<Tripulante> listaTripulantes = new ArrayList<>(tripulantes.values());						
		listaTripulantes.sort(new ComparadorTripulante());
		return listaTripulantes;
		
		
		
	}
	/**
	 * Devuelve un entero con el tamaño del registro de tripulantes.
	 * @return número de tripulantes registrados
	 */
	public int getNumTripulantes() {
		return tripulantes.size();
	}
	
	
	
	

}
