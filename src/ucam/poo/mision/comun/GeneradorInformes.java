package ucam.poo.mision.comun;
import ucam.poo.mision.tripulacion.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import ucam.poo.mision.misiones.Mision;

/**
 * Clase responsable de generar los informes de astronautas ordenados por apellidos y nombres y de las misiones planificadas y listas
 * on su cohete, su tripulación, sus cargas y la masa total de lanzamiento.
 */
public class GeneradorInformes {
	
	/**
	 * En esta clase todos lo métodos son static. Por tanto no hay necesidad de que una clase externa pueda instanciar un objeto
	 * de la clase GeneradorInformes para utilizar sus métodos. Por ese motivo se implementa un constructor privado, para que no esté disponible
	 * el constructor por defecto de Java. Esta clase cumple con los requisitos del patrón de diseño Utility
	 */
	private GeneradorInformes() {
		
	}
	
	/**
	 * Escribe el listado de astronautas.
	 * @param fichero ruta del fichero
	 * @param lista Listado de astronautas ordenados
	 * @throws IOException si no se puede escribir el fichero
	 */	
	public static void informeTripulantes(String fichero, List<Tripulante> lista) throws IOException {
		
		List<String> lineas = new ArrayList<>();
		lineas.add("LISTADO DE ASTRONAUTAS");
		lineas.add("");
		for (Tripulante tripulante : lista) {
			lineas.add("ID: " +tripulante.getCodigo() + "\n" + "Primer Apellido: " + tripulante.getApellido1() + "\n" + "Segundo Apellido: " + tripulante.getApellido2() 
			+"\n" + "Nombre: " + tripulante.getNombre() + "\n" + "Experiencia Computable: " + tripulante.getExperienciaComputable());
			lineas.add("");
		}
		
		
		escribirFichero(fichero,lineas);
		
	}
	
	/**
	 * Escribe el listado de misiones planificadas y listas.
	 *
	 * @param fichero      ruta del fichero
	 * @param misiones     misiones que se incluyen en el informe (filtradas)
	 * @throws IOException si no se puede escribir el fichero
	 */
	public static void informeMisiones(String fichero, List<Mision> misiones) throws IOException {
		List<String> lineas = new ArrayList<>();
		lineas.add("LISTADO DE MISIONES PLANIFICADAS Y LISTAS");
		for (Mision m : misiones) {
			lineas.add(m.toString());
		}
		escribirFichero(fichero, lineas);
	}
	
	/**
	 * Escribe una lista de líneas en un fichero de texto.
	 *
	 * @param fichero      ruta del fichero
	 * @param lineas       líneas que se escriben
	 * @throws IOException si no se puede escribir el fichero
	 */
	private static void escribirFichero(String fichero, List<String> lineas) throws IOException {
		try (PrintWriter salida = new PrintWriter(new FileWriter(fichero))) {
			for (String linea : lineas) {
				salida.println(linea);
			}
		} catch (IOException e) {
			// No se trata aquí, se lanza a quien la ha llamado
			throw new IOException("No se pudo escribir el fichero " + fichero, e);
		}
	}
}
