package ucam.poo.mision.tripulacion;

import java.util.*;

import ucam.poo.mision.comun.ElementoInvalidoException;
/**
 * Hereda de Tripulante. Se añade el atributo entidad.
 */
public class AstronautaInvitado extends Tripulante{

	private String entidad;
	public AstronautaInvitado(String nombre, String apellido1, String apellido2,String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			Set<String> necesidades, Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo, String entidad) throws ElementoInvalidoException {
		super(nombre, apellido1, apellido2,nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.entidad = entidad;
		
	}
	/**
	 * Se sobreescribe el método getExperienciaComputable heredado para su cálculo específico
	 */
	public int getExperienciaComputable() {
		
		return getHorasVuelo();
	}
	
	public void setEntidad( String entidad) {
		
		this.entidad = entidad;
		
	}
	
	public String getEntidad() {
		return entidad;
	}
	

}
