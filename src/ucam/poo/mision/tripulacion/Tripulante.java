package ucam.poo.mision.tripulacion;
import ucam.poo.mision.comun.*;


import java.util.*;


import java.sql.Date;
import java.time.LocalDate;

public abstract class Tripulante implements Identificable {
	// Declaramos la especialidad como enumeración
	public enum Especialidad {
		COMANDANTE,
		PILOTO,
		INGENIERO,
		MEDICO,
		CIENTIFICO
	}
	private String nombre;
	private String apellido1;
	private String apellido2;
	private String nacionalidad;
	private int anyoNacimiento;
	private Especialidad especialidad;
	private Set<String> necesidades = new HashSet<>();
	private Set<Tripulante> incompatibles = new HashSet<>(); 
	/*Utilizamos una colección con la interfaz Set 
	a través de la clase HashSet. Nos poermite almacenar objetos que no se repiten. Sobreescribimos equals 
	y hashcode para aplicar criterios de comparacion */
	private Set<Tripulante> preferentes = new HashSet<>();
	private int horasVuelo;
	private final String prefijoId = "AST-";
	private static int numId=0;
	private final String id;
	
		
	
	@Override
	public String getCodigo() {
		return this.id;
	}
	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre)throws ElementoInvalidoException {
		
		if((nombre!=null)&&(!nombre.isBlank()))	
		this.nombre = nombre;
		else {
			throw new ElementoInvalidoException("Los valores introducidos en 'nombre' no son válidos");
		}
	}


	public String getApellido1() {
		if (apellido1 == null) return "";
		else return apellido1;
	}




	public void setApellido1(String apellido1) throws ElementoInvalidoException {
		
		if((apellido1!=null)&&(!apellido1.isBlank()))
		this.apellido1 = apellido1;
		else {
			throw new ElementoInvalidoException("Los valores introducidos en 'apellido1' no son válidos");
		}
	}

	

	public String getApellido2() {
		if (apellido2 == null)return "";
		else 
			return apellido2;
	}




	public void setApellido2(String apellido2)throws ElementoInvalidoException {
		
		
		if (apellido2 == null || !apellido2.isBlank())			
		this.apellido2 = apellido2;
		else  {
			throw new ElementoInvalidoException ("El valor de 'apellido2' no es válido");
		}
	}
	
	public String getApellidosNombre() {
		
		return this.getApellido1().trim()+this.getApellido2().trim()+this.getNombre().trim();
		
	}
	
	public String getNacionalidad() {
		return nacionalidad;
	}
	
	public void setNacionalidad(String nacionalidad)throws ElementoInvalidoException {
		
		if((nacionalidad!=null)&&(!nacionalidad.isBlank()))
		this.nacionalidad = nacionalidad;
		else{
			throw new ElementoInvalidoException ("El valor de 'nacionalidad' no es válido");
		}
		
	}




	public int getAnyoNacimiento() {
		return anyoNacimiento;
	}




	public void setAnyoNacimiento(int anyoNacimiento)throws ElementoInvalidoException {
		
		LocalDate fechaHoy = LocalDate.now();
		int anyoHoy = fechaHoy.getYear();
		
		
		if((anyoNacimiento < (anyoHoy-18))&&(anyoNacimiento > (anyoHoy-120)))
		this.anyoNacimiento = anyoNacimiento;
		else {
			throw new ElementoInvalidoException ("El valor de 'anyoNacimineto' está fuera de rango. Debe ser menor que " +(anyoHoy-18)+ " y mayor que "+(anyoHoy-120));
		}
	}
	
	public Especialidad getEspecialidad() {
		return especialidad;
	}
	
	public void setEspecialidad(Especialidad especialidad) throws ElementoInvalidoException {
		if (especialidad!=null) {
		this.especialidad = especialidad;
		}
		else throw new ElementoInvalidoException ("No se permiten valores null para 'especialidad'");
	}


	public Set<String> getNecesidades(){
		
		 return Set.copyOf(necesidades);
	}
	

//para los getters de incompatibles y preferentes, se devuelve una copia como método de encapsulación.
	public Set<Tripulante> getIncompatibles(){
		
		return Set.copyOf(incompatibles);
		
		
	}
	
	public Set<Tripulante> getPreferentes(){
		
		return Set.copyOf(preferentes);
	}
	
	public boolean anadirIncompatible(Tripulante tripulante) throws ElementoInvalidoException {
		
		if (tripulante == null) {
			throw new ElementoInvalidoException ("No se puede introducir un tripulante incompatible con valor null");
		}
		
		if (this.equals(tripulante)) {
			throw new ElementoInvalidoException ("Un tripulante no se puede declarar como incompatible de si mismo");
		}
		
		if (this.preferentes.contains(tripulante)) {
			throw new ElementoInvalidoException ("No se puede declarar como incompatible un tripulante que ya ha sido declarado como preferente");
		}
		
		if (tripulante instanceof Tripulante) {
			
		return incompatibles.add(tripulante);
		} return false;
	}
	
	public boolean eliminarIncompatible(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
		return incompatibles.remove(tripulante);
		} return false;
	}
	
	public boolean anadirPreferente(Tripulante tripulante)throws ElementoInvalidoException {
		
		if (tripulante == null) {
			throw new ElementoInvalidoException ("No se puede introducir un tripulante preferente con valor null");
		}
		
		if (this.equals(tripulante)) {
			throw new ElementoInvalidoException ("Un tripulante no se puede declarar como preferente de si mismo");
		}
		
		if (this.incompatibles.contains(tripulante)) {
			throw new ElementoInvalidoException ("No se puede declarar como preferente un tripulante que ya ha sido declarado como incompatible");
		}
		
		if (tripulante instanceof Tripulante) {
		return preferentes.add(tripulante);
		} return false;
	}
	public boolean eliminarPreferentes(Tripulante tripulante) {
		
		if (tripulante instanceof Tripulante) {
		return preferentes.remove(tripulante);
		} return false;
	}
	public boolean anadirNecesidad(String necesidad)throws ElementoInvalidoException {
		
		if (necesidad == null || necesidad.isBlank()) {
			throw new ElementoInvalidoException("La necesidad no puede ser nula, estar vacía ni contener únicamente espacios en blanco");
		}
		return this.necesidades.add(necesidad);
		
	}
	
	public boolean eliminarNecesidad(String necesidad) {
		
		return this.necesidades.remove(necesidad);
	}



	public int getHorasVuelo() {
		return horasVuelo;
	}




	public void setHorasVuelo(int horasVuelo)throws ElementoInvalidoException {
		if (horasVuelo >= 0)
		this.horasVuelo = horasVuelo;
		else {
			throw new ElementoInvalidoException ("No se admiten valores negativos para 'horasVuelo'");
		}
	}




	public abstract int getExperienciaComputable();




	
	public int getnumId() {
		return numId;
	}




	

	public String getPrefijoId() {
		return prefijoId;
	}

		
	public void reciprocoIncompatible (Set<Tripulante> incompatibles) throws ElementoInvalidoException {
		
		for (Tripulante tripulante : incompatibles) {
			
			tripulante.anadirIncompatible(this);
		}
		
		
	}
	
		
	
	
	@Override
	
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Tripulante))return false;
		Tripulante tripulante = (Tripulante)obj;
		return this.getCodigo().equals(tripulante.getCodigo());//se utiliza equals de la clase String
				
	}
	@Override
	public int hashCode() {
		return id.hashCode();
	}
	
	@Override
	
	public String toString() {
		
		
		return id + "-" + nombre + " " + apellido1 + " " + apellido2 + " (" + especialidad + ")"; 
		
		
			
	}


	public Tripulante(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad, Set<String> necesidades,
			Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo) throws ElementoInvalidoException {
		super();
		this.id = prefijoId + numId++; //El atributo id debe inicializarse al ppio del constructor ya que la inicialización de incompatibles y preferentes dependen del mismo a través de equals.
		// De otro modo se inicializarán los preferentes e incompatibles violando la restricción equals ya que el ID no existiría todavía.
		this.setNombre(nombre);
		this.setApellido1(apellido1);
		this.setApellido2(apellido2);
		this.setNacionalidad(nacionalidad);
		this.setAnyoNacimiento(anyoNacimiento);
		this.setEspecialidad(especialidad);
		if (necesidades != null) {
			
			for (String necesidad : necesidades) {
				
				this.anadirNecesidad(necesidad);
				
			}
		}
			
		if (incompatibles != null) {
			
			for (Tripulante tripulante : incompatibles) {
				this.anadirIncompatible(tripulante);
			}
			
		}
			
		if (preferentes != null) {
			
			for (Tripulante preferente : preferentes) {
				
				this.anadirPreferente(preferente);
			}
		}
		
		this.setHorasVuelo(horasVuelo);
		
		
		
	}



}
