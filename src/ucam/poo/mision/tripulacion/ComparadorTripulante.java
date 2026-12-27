package ucam.poo.mision.tripulacion;

import java.util.Comparator;



public class ComparadorTripulante implements Comparator<Tripulante> {

	@Override
	public int compare(Tripulante o1, Tripulante o2) {
		
		return o1.getApellidosNombre().compareToIgnoreCase(o2.getApellidosNombre());
		
	}

	

}
