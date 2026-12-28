package ucam.poo.mision.tripulacion;

import java.util.*;

import ucam.poo.mision.comun.ElementoInvalidoException;
/**
 * Hereda de Tripulante. Se añade el atributo entidad.
 */
public class AstronautaInvitado extends Tripulante{

	private String entidad;
	/**
	 * Crea un astronauta invitado con sus datos y entidad.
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
	 * @param entidad entidad del astronauta invitado
	 * @throws ElementoInvalidoException si un dato o relación no es válido
	 */
	public AstronautaInvitado(String nombre, String apellido1, String apellido2,String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			Set<String> necesidades, Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo, String entidad) throws ElementoInvalidoException {
		super(nombre, apellido1, apellido2,nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.entidad = entidad;
		
	}
	/**
	 * Se sobreescribe el método getExperienciaComputable heredado para su cálculo específico
	 * @return horas de vuelo del astronauta
	 */
	public int getExperienciaComputable() {
		
		return getHorasVuelo();
	}
	
	/**
	 * Establece la entidad del astronauta invitado.
	 * @param entidad nueva entidad
	 */
	public void setEntidad( String entidad) {
		
		this.entidad = entidad;
		
	}
	
	/**
	 * Obtiene la entidad del astronauta invitado.
	 * @return entidad del astronauta
	 */
	public String getEntidad() {
		return entidad;
	}
	

}
