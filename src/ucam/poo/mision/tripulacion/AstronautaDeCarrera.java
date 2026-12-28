package ucam.poo.mision.tripulacion;

import java.util.Set;

import ucam.poo.mision.comun.ElementoInvalidoException;
/**
 * Hereda de Tripulante. Se añade el atributo misionesCompletadas.
 */
public class AstronautaDeCarrera extends Tripulante {
	private int misionesCompletadas;
	
	
	public AstronautaDeCarrera(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			Set<String> necesidades, Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo, int misionesCompletadas) throws ElementoInvalidoException {
		super(nombre, apellido1, apellido2, nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.misionesCompletadas = misionesCompletadas;
		
	}

	

	public int getMisionesCompletadas() {
		return misionesCompletadas;
	}
	public void setMisionesCompletadas(int misionesCompletadas) {
		this.misionesCompletadas = misionesCompletadas;
	}
	
/**
 * Se sobreescribe el método getExperienciaComputable heredado para su cálculo específico
 */
	@Override
	public int getExperienciaComputable() {
		
		return getHorasVuelo() + (getMisionesCompletadas() * 100);
	}

	

	

	
	
	

}
