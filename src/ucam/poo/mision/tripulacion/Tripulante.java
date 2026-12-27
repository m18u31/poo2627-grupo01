package ucam.poo.mision.tripulacion;
import java.util.*;


import java.sql.Date;
import java.time.LocalDate;

public abstract class Tripulante {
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
	
		
	

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		
		if((nombre!=null)&&(!nombre.isEmpty()&&(!nombre.isBlank())))	this.nombre = nombre;
	}


	public String getApellido1() {
		if (apellido1 == null) return "";
		else return apellido1;
	}




	public void setApellido1(String apellido1) {
		
		if((apellido1!=null)&&(!apellido1.isEmpty())&&(!apellido1.isBlank()))
		this.apellido1 = apellido1;
	}

	

	public String getApellido2() {
		if (apellido2 == null)return "";
		else 
			return apellido2;
	}




	public void setApellido2(String apellido2) {
		if((apellido2!=null)&&(!apellido2.isEmpty())&&(!apellido2.isBlank()))
			
		this.apellido2 = apellido2;
	}
	
	public String getApellidosNombre() {
		
		return this.getApellido1().trim()+this.getApellido2().trim()+this.getNombre().trim();
		
	}
	
	public String getNacionalidad() {
		return nacionalidad;
	}
	
	public void setNacionalidad(String nacionalidad) {
		
		if((nacionalidad!=null)&&(!nacionalidad.isEmpty())&&(nacionalidad.isBlank()))
		this.nacionalidad = nacionalidad;
		
	}




	public int getAnyoNacimiento() {
		return anyoNacimiento;
	}




	public void setAnyoNacimiento(int anyoNacimiento) {
		
		
		LocalDate fechaHoy = LocalDate.now();
		int anyoHoy = fechaHoy.getYear();
		
		
		if((anyoNacimiento < (anyoHoy-18))&&(anyoNacimiento > (anyoHoy-120)))
		this.anyoNacimiento = anyoNacimiento;
	}
	
	public Especialidad getEspecialidad() {
		return especialidad;
	}
	
	public void setEspecialidad(Especialidad especialidad) {
		this.especialidad = especialidad;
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
	
	public boolean anadirIncompatible(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
			
		return incompatibles.add(tripulante);
		} return false;
	}
	
	public boolean eliminarIncompatible(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
		return incompatibles.remove(tripulante);
		} return false;
	}
	
	public boolean anadirPreferente(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
		return preferentes.add(tripulante);
		} return false;
	}
	public boolean eliminarPreferentes(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
		return preferentes.remove(tripulante);
		} return false;
	}
	public boolean anadirNecesidad(String necesidad) {
		if (this.necesidades.add(necesidad)) return true;
		return false;
		
	}
	
	public boolean eliminarNecesidad(String necesidad) {
		
		if (this.necesidades.isEmpty()) return false;
		if (this.necesidades.contains(necesidad))
		{
			this.necesidades.remove(necesidad);
			return true;
			}
		
		else return false;
		}
	




	public int getHorasVuelo() {
		return horasVuelo;
	}




	public void setHorasVuelo(int horasVuelo) {
		this.horasVuelo = horasVuelo;
	}




	public abstract int getExperienciaComputable();




	
	public int getnumId() {
		return numId;
	}




	

	public String getPrefijoId() {
		return prefijoId;
	}

	public String getId() {
			
		return this.id;
	}
	
	public void reciprocoIncompatible (Set<Tripulante> incompatibles) {
		
		for (Tripulante tripulante : incompatibles) {
			
			tripulante.anadirIncompatible(this);
		}
		
		
	}
	
		
	
	
	@Override
	
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Tripulante))return false;
		Tripulante tripulante = (Tripulante)obj;
		return this.getId().equals(tripulante.getId());//se utiliza equals de la clase String
				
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
			Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo) {
		super();
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.nacionalidad = nacionalidad;
		this.anyoNacimiento = anyoNacimiento;
		this.especialidad = especialidad;
		if (necesidades != null)
			this.necesidades.addAll(necesidades);
		if (incompatibles != null)
			this.incompatibles.addAll(incompatibles);
		if (preferentes != null)
			this.preferentes.addAll(preferentes);
		this.horasVuelo = horasVuelo;
		this.id = prefijoId + numId++;
		
		
	}



}
