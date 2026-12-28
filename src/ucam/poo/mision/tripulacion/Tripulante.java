package ucam.poo.mision.tripulacion;
import ucam.poo.mision.comun.*;
import java.util.*;
import java.time.LocalDate;

/**
 * Declaramos la clase abstracta de la que heredan AstronautaDeCarrera, AstronautaInvitado, AstronautaFormacion
 * Además implementa la interfáz propia Identificable
 */
public abstract class Tripulante implements Identificable {
	/**
	 * Las especialidades se declaran de tipo Especialidad que declaramos como una enumeración
	 */
	public enum Especialidad {
		/** Comandante */
		COMANDANTE,
		/** Piloto */
		PILOTO,
		/** Ingeniero */
		INGENIERO,
		/** Medico */
		MEDICO,
		/** Cientifico */
		CIENTIFICO
	}
	private String nombre;
	private String apellido1;
	private String apellido2;
	private String nacionalidad;
	private int anyoNacimiento;
	private Especialidad especialidad;
	/**
	 * necesidades, incompatibles y preferentes se declaran como HashSet ya que no permite duplicados
	 * y además el orden no es relevante 
	 */
	private Set<String> necesidades = new HashSet<>();
	private Set<Tripulante> incompatibles = new HashSet<>(); 
	private Set<Tripulante> preferentes = new HashSet<>();
	private int horasVuelo;
	/** 
	 * El ID lo construimos a partir de un prefijo 'prefijoID' y un atributo de clase de tipo entero
	 * que se va incrementando en cada instanciación.
	 */
	private final String prefijoId = "AST-";
	private static int numId=0;
	private final String id;
	
		
	/**
	 * Se implementa el método de la interfaz Identificable.
	 * @return código del tripulante
	 */
	@Override
	public String getCodigo() {
		return this.id;
	}
	/**
	 * Obtiene el nombre del tripulante.
	 * @return el nombre del tripulante
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Asigna un nombre al tripulante.
	 * @param nombre nombre no nulo ni en blanco
	 * @throws ElementoInvalidoException si el valor de nombre es null o cadena en blanco
	 */
	public void setNombre(String nombre)throws ElementoInvalidoException {
		
		if((nombre!=null)&&(!nombre.isBlank()))	
		this.nombre = nombre;
		else {
			throw new ElementoInvalidoException("Los valores introducidos en 'nombre' no son válidos");
		}
	}


	/**
	 * Obtiene el primer apellido.
	 * @return el primer apellido, o una cadena vacía si es null
	 */
	public String getApellido1() {
		if (apellido1 == null) return "";
		else return apellido1;
	}



/**
 * Se asigna apellido1 a un astronauta.
 * @param apellido1 primer apellido no nulo ni en blanco 
 * @throws ElementoInvalidoException si el apellido es null o cadena en blanco.
 */
	public void setApellido1(String apellido1) throws ElementoInvalidoException {
		
		if((apellido1!=null)&&(!apellido1.isBlank()))
		this.apellido1 = apellido1;
		else {
			throw new ElementoInvalidoException("Los valores introducidos en 'apellido1' no son válidos");
		}
	}

	
	/**
	 * Se permite astronautas sin segundo apellido.Se devuelve cadena vacía si el valor es null
	 * @return apellido2
	 */
	public String getApellido2() {
		if (apellido2 == null)return "";
		else 
			return apellido2;
	}



/**
 * setter del apellido2. Se permite el valor null. No se permite cadena de espacios en blanco (ni cadena en blanco).
 * @param apellido2 segundo apellido, o null; no puede estar en blanco
 * @throws ElementoInvalidoException si la cadena está vacía o espacios en blanco.
 */
	public void setApellido2(String apellido2)throws ElementoInvalidoException {
		
		
		if (apellido2 == null || !apellido2.isBlank())			
		this.apellido2 = apellido2;
		else  {
			throw new ElementoInvalidoException ("El valor de 'apellido2' no es válido");
		}
	}
	
	
	/**
	 * Obtiene la nacionalidad del tripulante.
	 * @return la nacionalidad del tripulante
	 */
	public String getNacionalidad() {
		return nacionalidad;
	}
	/**
	 * setter para nacionalidad. No se permiten valores null o cadena en blanco
	 * @param nacionalidad nacionalidad no nula ni en blanco
	 * @throws ElementoInvalidoException si el valor es null o codadena en blanco.
	 */
	public void setNacionalidad(String nacionalidad)throws ElementoInvalidoException {
		
		if((nacionalidad!=null)&&(!nacionalidad.isBlank()))
		this.nacionalidad = nacionalidad;
		else{
			throw new ElementoInvalidoException ("El valor de 'nacionalidad' no es válido");
		}
		
	}




	/**
	 * Obtiene el año de nacimiento.
	 * @return el año de nacimiento
	 */
	public int getAnyoNacimiento() {
		return anyoNacimiento;
	}



	/**
	 * setter para el año de nacimiento. Solo se aceptan astronautas nacidos al menos 18 años antes del año actual
	 * y como máximo 120 años antes que el año actual. No garantiza que todos los astronautas tengan más que 18 años
	 * ya que no existe el atributo edad. Usamos la clase LocalDate de la API de Java para ello
	 * @param anyoNacimiento año de nacimiento dentro del rango admitido
	 * @throws ElementoInvalidoException si el año de nacimiento está fuera de rango
	 */
	public void setAnyoNacimiento(int anyoNacimiento)throws ElementoInvalidoException {
		
		LocalDate fechaHoy = LocalDate.now();
		int anyoHoy = fechaHoy.getYear();
		
		
		if((anyoNacimiento < (anyoHoy-18))&&(anyoNacimiento > (anyoHoy-120)))
		this.anyoNacimiento = anyoNacimiento;
		else {
			throw new ElementoInvalidoException ("El valor de 'anyoNacimineto' está fuera de rango. Debe ser menor que " +(anyoHoy-18)+ " y mayor que "+(anyoHoy-120));
		}
	}
	
	/**
	 * Obtiene la especialidad del tripulante.
	 * @return la especialidad del tripulante
	 */
	public Especialidad getEspecialidad() {
		return especialidad;
	}
	/**
	 * setter para especialidad 
	 * @param especialidad especialidad no nula
	 * @throws ElementoInvalidoException si el valor que se intenta escribir es null
	 */
	public void setEspecialidad(Especialidad especialidad) throws ElementoInvalidoException {
		if (especialidad!=null) {
		this.especialidad = especialidad;
		}
		else throw new ElementoInvalidoException ("No se permiten valores null para 'especialidad'");
	}

	/**
	 * Getter de necesidades.
	 * @return Devolvemos una copia de la colección necesitades para respetar la encpasulación
	 */
	public Set<String> getNecesidades(){
		
		 return Set.copyOf(necesidades);
	}
	

	/**
	 * Getter de incompatibles
	 * @return Devolvemos una copia de la colección incompatibles para respetar la encapsulación
	 */
	public Set<Tripulante> getIncompatibles(){
		
		return Set.copyOf(incompatibles);
		
		
	}
	/**
	 * Getter de preferentes
	 * @return Devolvemos una copia de la colección preferentes para respetar la encpasulación
	 */
	public Set<Tripulante> getPreferentes(){
		
		return Set.copyOf(preferentes);
	}
	/**
	 * Añade un tripulante a la lista de incompatibles
	 * @param tripulante tripulante que se desea añadir como incompatible
	 * @return true si la operación se ha ejecutado con éxito.
	 * @throws ElementoInvalidoException si el tripulante es null, si se intenta añadir como incompatible al tripulante que llama al método 
	 * o si se intentan añadir a un tripulante que ha sido declarado previamente como preferente
	 */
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
	/**
	 * Elimina a un tripulante de la lista de incompatibles.
	 * @param tripulante tripulante que se desea eliminar de la lista de incompatibles
	 * @return True si la operación se ha llevado a cabo con éxito
	 */
	public boolean eliminarIncompatible(Tripulante tripulante) {
		if (tripulante instanceof Tripulante) {
		return incompatibles.remove(tripulante);
		} return false;
	}
	/**
	 * Añade un tripulante a la lista de preferentes
	 * @param tripulante tripulante que se desea añadir como preferente
	 * @return si la operación se ha ejecutado con éxito.
	 * @throws ElementoInvalidoException si el tripulante es null, si se intenta añadir como preferente al tripulante que llama al método 
	 * o si se intentan añadir a un tripulante que ha sido declarado previamente como incompatible
	 */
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
	/**
	 * Elimina a un tripulante de la lista de preferentes.
	 * @param tripulante tripulante que se elimina de preferentes
	 * @return True si la operación se ha llevado a cabo con éxito
	 */
	public boolean eliminarPreferentes(Tripulante tripulante) {
		
		if (tripulante instanceof Tripulante) {
		return preferentes.remove(tripulante);
		} return false;
	}
	/**
	 * Añade una necesidad a la lista de necesidades
	 * @param necesidad necesidad no nula ni en blanco
	 * @return true si se añadió la necesidad
	 * @throws ElementoInvalidoException si el valor es null o cadena en blanco.
	 */
	public boolean anadirNecesidad(String necesidad)throws ElementoInvalidoException {
		
		if (necesidad == null || necesidad.isBlank()) {
			throw new ElementoInvalidoException("La necesidad no puede ser nula, estar en blanco ni contener únicamente espacios en blanco");
		}
		return this.necesidades.add(necesidad);
		
	}
	/**
	 * Elimina una necesidad de la lista de necesidades
	 * @param necesidad necesidad que se elimina
	 * @return True si la operación se ha ejecutado con éxito.
	 */
	public boolean eliminarNecesidad(String necesidad) {
		
		return this.necesidades.remove(necesidad);
	}



	/**
	 * Obtiene las horas de vuelo del tripulante.
	 * @return las horas de vuelo
	 */
	public int getHorasVuelo() {
		return horasVuelo;
	}



	/**
	 * Setter para horasVuelo
	 * @param horasVuelo horas de vuelo no negativas
	 * @throws ElementoInvalidoException si el valor es negativo
	 */
	public void setHorasVuelo(int horasVuelo)throws ElementoInvalidoException {
		if (horasVuelo >= 0)
		this.horasVuelo = horasVuelo;
		else {
			throw new ElementoInvalidoException ("No se admiten valores negativos para 'horasVuelo'");
		}
	}



	/**
	 * Método abstracto para que implementen las clases hijas
	 * @return experiencia computable según el tipo de tripulante
	 */
	public abstract int getExperienciaComputable();




	
	/**
	 * Obtiene el contador compartido de identificadores.
	 * @return el valor actual del contador
	 */
	public int getnumId() {
		return numId;
	}



	/**
	 * Obtiene el prefijo del identificador.
	 * @return el prefijo del identificador
	 */
	public String getPrefijoId() {
		return prefijoId;
	}

	/**
	 * Se sobrescribe el método equals() para comparar tripulantes por su código
	 * @param obj objeto con el que se compara
	 * @return true si los códigos coinciden
	 */
	@Override
	
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Tripulante))return false;
		Tripulante tripulante = (Tripulante)obj;
		return this.getCodigo().equals(tripulante.getCodigo());//se utiliza equals de la clase String
				
	}
	/**
	 * Se sobrescribe el método hashCode()
	 * @return código hash del identificador
	 */
	@Override
	public int hashCode() {
		return id.hashCode();
		
	}
	/**
	 * Se sobrescribe el método toString()
	 */
	@Override
	
	public String toString() {
		
		
		return id + "-" + nombre + " " + apellido1 + " " + apellido2 + " (" + especialidad + ")"; 
		
		
			
	}


	/**
	 * Inicializa un tripulante y genera su identificador.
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
	 * @throws ElementoInvalidoException si un dato o relación no es válido
	 */
	public Tripulante(String nombre, String apellido1, String apellido2, String nacionalidad, int anyoNacimiento, Especialidad especialidad, Set<String> necesidades,
			Set<Tripulante> incompatibles, Set<Tripulante> preferentes, int horasVuelo) throws ElementoInvalidoException {
		super();
		/**
		 * El atributo id debe inicializarse al principio del constructor ya que la inicialización de incompatibles y preferentes dependen del mismo a través de equals.
		 * De otro modo se inicializarán los preferentes e incompatibles violando la restricción equals ya que el ID no existiría todavía.
		 */
		this.id = prefijoId + numId++; 
		this.setNombre(nombre);
		this.setApellido1(apellido1);
		this.setApellido2(apellido2);
		this.setNacionalidad(nacionalidad);
		this.setAnyoNacimiento(anyoNacimiento);
		this.setEspecialidad(especialidad);
		/**
		 * Se controla que necesidades, incompatibles y preferentes sean distindos de null
		 */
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
