package ucam.poo.mision.tripulacion;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ucam.poo.mision.comun.*;


public class RegistroTripulantes {
	
	private final Map<String,Tripulante> tripulantes = new LinkedHashMap<>();
	
	public void altaTripulante(Tripulante tripulante) {
		
		if (tripulante == null) {
			throw new IllegalArgumentException("El tripulante no puede ser null");
			
		}
		
		if (tripulantes.containsKey(tripulante.getCodigo())) {
			throw new IllegalArgumentException("Ya existe el tripulante " + tripulante.getCodigo());
		}
		tripulantes.put(tripulante.getCodigo(), tripulante);
		
	}
	
	public Tripulante buscar (String codigo) throws ElementoNoEncontradoException{
		
		Tripulante tripulante = tripulantes.get(codigo);
		if (tripulante == null) {
			throw new ElementoNoEncontradoException("No existe el tripulante " + codigo);
		}
		return tripulante;
	}
	
	public void baja(String codigo) throws ElementoNoEncontradoException {
		
		
		if(buscar(codigo)==null) {
			throw new ElementoNoEncontradoException("No existe el tripulante " + codigo);
		}
		tripulantes.remove(codigo);
	}
	
	
	public List<Tripulante> listadoTripulantes (){
		
		List<Tripulante> listaTripulantes = new ArrayList<>(tripulantes.values());						
		listaTripulantes.sort(new ComparadorTripulante());
		return listaTripulantes;
		
		
		
	}
	
	public int getNumTripulantes() {
		return tripulantes.size();
	}
	
	
	
	

}
