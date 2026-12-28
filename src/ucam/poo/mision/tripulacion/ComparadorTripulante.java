package ucam.poo.mision.tripulacion;

import java.util.Comparator;


/**
 *Implementa interfaz de Java Comparator.Devuelve un negativo si el primer objeto es menor que el segundo. 
 *Devuelve un positivo si el preimer objeto es mayor que el segundo.
 *Devuelve 0 si los objetos son iguales.
 */
public class ComparadorTripulante implements Comparator<Tripulante> {

	@Override
	public int compare(Tripulante o1, Tripulante o2) {
		
		return o1.getApellidosNombre().compareToIgnoreCase(o2.getApellidosNombre());
		
	}

	

}
