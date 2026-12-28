package ucam.poo.mision.tripulacion;

import java.util.Set;

import ucam.poo.mision.comun.ElementoInvalidoException;
/**
 * Hereda de Tripulante y se añade el atributo horasSimulador.
 */
public class AstronautaFormacion extends Tripulante {
	
	private int horasSimulador;

	/**
	 * Crea un astronauta en formación con sus datos y horas de simulador.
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
	 * @param horasSimulador horas en el simulador
	 * @throws ElementoInvalidoException si un dato o relación no es válido
	 */
	public AstronautaFormacion(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			Set<String> necesidades, Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo, int horasSimulador) throws ElementoInvalidoException {
		
		super(nombre, apellido1, apellido2,nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.horasSimulador = horasSimulador;
		
	}
	/**
	 * Se sobreescribe el método getExperienciaComputable heredado para su cálculo específico
	 * @return horas de vuelo más la mitad de las horas de simulador
	 */
	public int getExperienciaComputable() {
		
		return getHorasVuelo() + (getHorasSimulador() / 2);
	}
		

	/**
	 * Obtiene las horas de simulador.
	 * @return horas de simulador
	 */
	public int getHorasSimulador() {
		return horasSimulador;
	}

	/**
	 * Establece las horas de simulador.
	 * @param horasSimulador nuevas horas de simulador
	 */
	public void setHorasSimulador(int horasSimulador) {
		this.horasSimulador = horasSimulador;
	}

}
