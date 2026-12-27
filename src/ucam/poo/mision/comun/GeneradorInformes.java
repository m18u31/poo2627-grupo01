package ucam.poo.mision.comun;
import ucam.poo.mision.tripulacion.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import ucam.poo.mision.misiones.EstadoMision;
import ucam.poo.mision.misiones.Mision;

public class GeneradorInformes {
	
	//TODO: Escribe el listado de astronautas ordenado por apellidos y nombre (variante A).
	
	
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
	 * @param misiones     todas las misiones de la agencia
	 * @throws IOException si no se puede escribir el fichero
	 */
	public static void informeMisiones(String fichero, List<Mision> misiones) throws IOException {
		List<String> lineas = new ArrayList<>();
		lineas.add("LISTADO DE MISIONES PLANIFICADAS Y LISTAS");
		for (Mision m : misiones) {
			if (m.getEstado() == EstadoMision.PLANIFICADA || m.getEstado() == EstadoMision.LISTA) {
				lineas.add(m.toString());
			}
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
