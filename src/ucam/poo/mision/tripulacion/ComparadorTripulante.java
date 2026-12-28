package ucam.poo.mision.tripulacion;

import java.util.Comparator;


/**
 *Implementa interfaz de Java Comparator.Devuelve un negativo si el primer objeto es menor que el segundo. 
 *Devuelve un positivo si el preimer objeto es mayor que el segundo.
 *Devuelve 0 si los objetos son iguales.
 */
public class ComparadorTripulante implements Comparator<Tripulante> {
	
	/** Constructor vacío para ComparadorTripulante */
	public ComparadorTripulante() {
		
	}
	
	/**
	 * Comparamos primero el primer apellido, luego el sugundo y si son iguales finalmente el nombre.
	 * @param o1 primer tripulante
	 * @param o2 segundo tripulante
	 * @return valor negativo, cero o positivo según el orden
	 */
	@Override
	public int compare(Tripulante o1, Tripulante o2) {
		if (o1.getApellido1().compareToIgnoreCase(o2.getApellido1())==0) {
			if (o1.getApellido2().compareToIgnoreCase(o2.getApellido2())==0){
				return o1.getNombre().compareToIgnoreCase(o2.getNombre());
			}return o1.getApellido2().compareToIgnoreCase(o2.getApellido2());
		}
		return o1.getApellido1().compareToIgnoreCase(o2.getApellido1());
		
	}

	

}
