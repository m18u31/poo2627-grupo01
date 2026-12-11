package ucam.poo.mision.tripulacion;

public class AstronautaFormacion extends Tripulante {
	
	private int horasSimulador;

	public AstronautaFormacion(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad,
			String[] necesidades, Tripulante[] incompatibles, Tripulante[] preferentes, int horasVuelo, int horasSimulador) {
		
		super(nombre, apellido1, apellido2,nacionalidad, anyoNacimiento, especialidad, necesidades, incompatibles, preferentes, horasVuelo);
		this.horasSimulador = horasSimulador;
		
	}

	public int getExperienciaComputable() {
		
		return getHorasVuelo() + (getHorasSimulador() / 2);
	}
		

	public int getHorasSimulador() {
		return horasSimulador;
	}

	public void setHorasSimulador(int horasSimulador) {
		this.horasSimulador = horasSimulador;
	}

}
