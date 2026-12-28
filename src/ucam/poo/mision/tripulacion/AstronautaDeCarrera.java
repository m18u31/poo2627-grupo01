package ucam.poo.mision.tripulacion;

import java.util.Set;

import ucam.poo.mision.comun.ElementoInvalidoException;
/**
 * Hereda de Tripulante. Se añade el atributo misionesCompletadas.
 */
public class AstronautaDeCarrera extends Tripulante {
	private int misionesCompletadas;
	
	
	/**
	 * Crea un astronauta de carrera con sus datos y misiones completadas.
	 * @param nombre nombre no nulo ni en blanco
	 * @param apellido1 primer apellido no nulo ni en blanco
	 * @param apellido2 segundo apellido, o null; no puede estar en blanco
	 * @param nacionalidad nacionalidad no nula ni en blanco
	 * @param anyoNacimiento año de nacimiento dentro del rango admitido
	 * @param especialidad especialidad no nula
	 * @param necesidades necesidades iniciales, o null
	 * @param incompatibles incompatibles iniciales, o null
	 * @param preferentes preferentes iniciales, o null
	 * @param horasVuelo horas de vuelo no negativas
	 * @param misionesCompletadas número de misiones completadas
	 * @throws ElementoInvalidoException si un dato o relación no es válido
	 */
	public AstronautaDeCarrera(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			Set<String> necesidades, Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo, int misionesCompletadas) throws ElementoInvalidoException {
		super(nombre, apellido1, apellido2, nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.misionesCompletadas = misionesCompletadas;
		
	}

	

	/**
	 * Obtiene el número de misiones completadas.
	 * @return número de misiones completadas
	 */
	public int getMisionesCompletadas() {
		return misionesCompletadas;
	}
	/**
	 * Establece el número de misiones completadas.
	 * @param misionesCompletadas nuevo número de misiones completadas
	 */
	public void setMisionesCompletadas(int misionesCompletadas) {
		this.misionesCompletadas = misionesCompletadas;
	}
	
/**
 * Se sobreescribe el método getExperienciaComputable heredado para su cálculo específico
 * @return horas de vuelo más cien por cada misión completada
 */
	@Override
	public int getExperienciaComputable() {
		
		return getHorasVuelo() + (getMisionesCompletadas() * 100);
	}

	

	

	
	
	

}
