package ucam.poo.mision.app;

import java.io.IOException;
import java.util.Set;

import ucam.poo.mision.comun.*;
import ucam.poo.mision.flota.*;
import ucam.poo.mision.misiones.*;
import ucam.poo.mision.tripulacion.*;

/**
 * Programa de demostración del Centro de Control de Misiones.
 * <p>
 * Crea cohetes, cargas y astronautas de ejemplo y recorre los casos válidos y los que deben fallar.
 * <p>
 * Después de cada misión muestra su bitácora.
 * <p>
 * Ninguna excepción llega al usuario sin tratar.
 */
public class DemoConsola {
	
	/**
	 * En esta clase todos lo métodos son static. Por tanto no hay necesidad de que una clase externa pueda instanciar un objeto
	 * de la clase DemoConsola para utilizar sus métodos. Por ese motivo se implementa un constructor privado, para que no esté disponible
	 * el constructor por defecto de Java.
	 */
	private DemoConsola() {
		
	}
	
	/**
	 * Metodo para imprimir la bitacora de una mision.
	 *
	 * @param mision misión cuya bitácora se muestra
	 */
	private static void imprimirBitacora(Mision mision) {
		System.out.println("Bitacora de la mision " + mision.getCodigo() + " (" + mision.getNombre() + "):");
		for (String entrada : mision.getBitacora()) {
			System.out.println(" " + entrada);
		}
	}
	
	/**
	 * Metodo que intenta cambiar el estado de una misión e imprime el resultado.
	 * <p>
	 * Si la operación se rechaza, muestra la regla incumplida o el motivo.
	 *
	 * @param mision    misión sobre la que se actúa
	 * @param operacion operación que se intenta ("listar", "lanzar", "completar" o "cancelar")
	 */
	private static void intentar(Mision mision, String operacion) {
	    try {
	        switch (operacion) {
	            case "listar":
	            	mision.misionLista();
	            	break;
	            case "lanzar":
	            	mision.misionLanzada();
	            	break;
	            case "completar":
	            	mision.misionCompletada();
	            	break;
	            case "cancelar":
	            	mision.misionCancelada();
	            	break;
	            default:
	                System.out.println("Operación desconocida: " + operacion);
	                return;
	        }
	        System.out.println("OK (" + operacion + "): " + mision.getCodigo() + " -> " + mision.getEstado());
	        
	    } catch (ReglaSeguridadException e) {
	        System.out.println("RECHAZADA (" + operacion + ") [" + e.getRegla() + "]: " + e.getMessage());
	    } catch (OperacionNoPermitidaException e) {
	        System.out.println("NO PERMITIDO (" + operacion + "): " + e.getMessage());
	    }
	}
	
	/**
	 * Metodo que intenta reasignar la tripulación de una misión tripulada e imprime el resultado con la nueva masa total.
	 *
	 * @param mision      misión tripulada
	 * @param tripulacion nueva tripulación
	 */
	private static void reasignar(Tripulada mision, Set<Tripulante> tripulacion) {
	    try {
	        mision.asignarTripulacion(tripulacion);
	        System.out.println("OK: tripulación reasignada en " + mision.getCodigo() + " (masa total: " + mision.getMasaTotal() + " kg)");
	    } catch (OperacionNoPermitidaException e) {
	        System.out.println("NO PERMITIDO (reasignar): " + e.getMessage());
	    } catch (IllegalArgumentException e) {
	        System.out.println("DATOS INVÁLIDOS (reasignar): " + e.getMessage());
	    }
	}
	
	/**
	 * Punto de entrada de la demostración.
	 * <p>
	 * Ejecuta todos los casos dentro de un try/catch general para que ningún error inesperado llegue al usuario sin tratar.
	 *
	 * @param args argumentos propios de main
	 */
	public static void main(String[] args) {
		try {
			ejecutarDemo();
		} catch (ElementoInvalidoException e) {
			System.out.println("ERROR AL CARGAR LOS DATOS DE EJEMPLO: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("ERROR INESPERADO: " + e.getMessage());
		}
	}
	
	/** Ejecuta todos los casos de la demostración.
	 * 
	 * @throws ElementoInvalidoException si alguno de los astronautas de ejemplo tiene datos no válidos
	 */
	private static void ejecutarDemo() throws ElementoInvalidoException {
		
		// 1. DATOS DE EJEMPLO
		
		// AgenciaEspacial
		AgenciaEspacial agencia = new AgenciaEspacial("Agencia Espacial UCAM", "Murcia");

		// Cohetes
		Cohete delta = new Cohete("Delta IV", 1500.0, 3, false);
		Cohete atlas = new Cohete("Atlas V", 5000.0, 3, false);
		Cohete starship = new Cohete("Starship", 11000.0, 4, true);
		
		agencia.altaCohete(delta);
		agencia.altaCohete(atlas);
		agencia.altaCohete(starship);

		// Cargas útiles
		Satelite satelite = new Satelite("Satelite", 2623.0, 3469.0);
		Sonda sonda = new Sonda("Sonda", 750.0, 104.0, "Luna");
		ModuloHabitable modulo = new ModuloHabitable("Modulo Habitable N4", 1400.0, 4);
		Rover rover = new Rover("Rover", 953.3, 71.7);
		
		agencia.altaCarga(satelite);
		agencia.altaCarga(sonda);
		agencia.altaCarga(modulo);
		agencia.altaCarga(rover);

		// Astronautas
		AstronautaDeCarrera astronauta1 = new AstronautaDeCarrera("Pedro","Duque","Duque", "España", 1990,Tripulante.Especialidad.COMANDANTE, Set.of("Insulina"),null,null,250,2);
		AstronautaDeCarrera astronauta2 = new AstronautaDeCarrera("Paco","Fernandez","Orihuela","México",1997,Tripulante.Especialidad.PILOTO,null,null,null,320,3);
		AstronautaInvitado astronauta3 = new AstronautaInvitado("Isabel","García","Sánchez","Colombia",1990,Tripulante.Especialidad.PILOTO,Set.of("Gafas","Vitamina D"),null,null,420, "ESA");
		AstronautaFormacion astronauta4 = new AstronautaFormacion("Ana","Pascual","Riquelme","Argentina", 2002,Tripulante.Especialidad.INGENIERO,null,null,null,250,2);
		AstronautaDeCarrera astronauta5 = new AstronautaDeCarrera("Omar","Santana","Fuentes","España",1997,Tripulante.Especialidad.MEDICO,null,Set.of(astronauta3),Set.of(astronauta2),320,4);
		AstronautaDeCarrera astronauta6 = new AstronautaDeCarrera("Lucía", "Navarro", "Soler", "Ecuador", 1992,Tripulante.Especialidad.INGENIERO, Set.of("Alergia al polen"), null, Set.of(astronauta4), 480, 5);
		AstronautaInvitado astronauta7 = new AstronautaInvitado("Jorge", "Molina", "Rey","Estados Unidos",  1988,Tripulante.Especialidad.CIENTIFICO, null, Set.of(astronauta5), null, 390, "NASA");
		AstronautaFormacion astronauta8 = new AstronautaFormacion("Carla", "Vega", "Núñez","España", 2001, Tripulante.Especialidad.PILOTO, Set.of("Gafas"), Set.of(astronauta2), Set.of(astronauta1), 180, 3);
		AstronautaDeCarrera astronauta9 = new AstronautaDeCarrera("Daniel", "Serrano", "Gil","España", 1985,Tripulante.Especialidad.COMANDANTE,null, Set.of(astronauta3), Set.of(astronauta6),720, 8);
		AstronautaInvitado astronauta10 = new AstronautaInvitado("Nerea", "Campos", "León","España", 1995, Tripulante.Especialidad.MEDICO, Set.of("Vitamina D"), null, Set.of(astronauta5),310, "ESA");
		
		agencia.altaTripulante(astronauta1);
		agencia.altaTripulante(astronauta2);
		agencia.altaTripulante(astronauta3);
		agencia.altaTripulante(astronauta4);
		agencia.altaTripulante(astronauta5);
		agencia.altaTripulante(astronauta6);
		agencia.altaTripulante(astronauta7);
		agencia.altaTripulante(astronauta8);
		agencia.altaTripulante(astronauta9);
		agencia.altaTripulante(astronauta10);
		
		// Tripulaciones de prueba
		Set<Tripulante> conIncompatibles = Set.of(astronauta1, astronauta3, astronauta5); // Astronautas incompatibles (3 y 5)
		Set<Tripulante> sinPiloto = Set.of(astronauta1, astronauta4, astronauta6); // Falta piloto
		Set<Tripulante> sinMedico = Set.of(astronauta1, astronauta2, astronauta3); // Falta médico
		Set<Tripulante> demasiados = Set.of(astronauta1, astronauta2, astronauta3, astronauta4, astronauta6, astronauta10); // Demasiados astronautas
		Set<Tripulante> correcta = Set.of(astronauta8, astronauta9, astronauta10); // Grupo correcto

		// Lotes de cargas de prueba
		Set<CargaUtil> solosatelite = Set.of(satelite); // Solo satelite
		Set<CargaUtil> solosonda = Set.of(sonda); // Solo sonda
		Set<CargaUtil> sinsatelite = Set.of(sonda, modulo, rover); // Todo sin satelite
		Set<CargaUtil> todas = Set.of(satelite, sonda, modulo, rover); // Todo
		
		// Imprimir datos de la agencia
		System.out.println("===== DATOS AGENCIA ESPACIAL =====");
		System.out.println(agencia);
		
		
		// 2. MISIONES
		
		// Datos no válidos: los objetos no llegan a crearse
		System.out.println();
		System.out.println("===== DATOS NO VÁLIDOS =====");
		try {
			new NoTripulada("", TipoMision.ORBITAL, "2026-10-15", starship, null, "Robledo de Chavela");
		} catch (IllegalArgumentException e) {
			System.out.println("DATOS NO VÁLIDOS: " + e.getMessage());
		}
		try {
			new Tripulada("Rocky VII", TipoMision.ORBITAL, "2026-10-15", null, null, correcta);
		} catch (IllegalArgumentException e) {
			System.out.println("DATOS NO VÁLIDOS: " + e.getMessage());
		}
		try {
			new AstronautaInvitado("", "Sin", "Nombre", "España", 1990, Tripulante.Especialidad.PILOTO, null, null, null, 100, "ESA");
		} catch (ElementoInvalidoException e) {
			System.out.println("DATOS NO VÁLIDOS: " + e.getMessage());
		}
		
		// Rocky I
		System.out.println();
		System.out.println("===== MISIÓN ROCKY I =====");
		
		Tripulada rocky1 = new Tripulada("Rocky I", TipoMision.ORBITAL, "2026-11-15", delta, null, conIncompatibles);
		agencia.altaMision(rocky1);
		System.out.println("Masa total inicial: " + rocky1.getMasaTotal() + " kg");
		
		intentar(rocky1, "listar"); // RECHAZADA: incompatibles
		reasignar(rocky1, demasiados);
		
		intentar(rocky1, "listar"); // RECHAZADA: aforo
		reasignar(rocky1, correcta);
		
		intentar(rocky1, "listar"); // OK
		reasignar(rocky1, conIncompatibles); // NO PERMITIDO: la misión ya está lista
		
		intentar(rocky1, "cancelar"); // OK: el cohete vuelve a estar disponible
		
		imprimirBitacora(rocky1);
		
		// Rocky II
		System.out.println();
		System.out.println("===== MISIÓN ROCKY II =====");
		
		Tripulada rocky2 = new Tripulada("Rocky II", TipoMision.LUNAR, "2026-12-15", delta, sinsatelite, correcta);
		agencia.altaMision(rocky2);
		System.out.println("Masa total inicial: " + rocky2.getMasaTotal() + " kg");
		
		intentar(rocky2, "listar"); // RECHAZADA: masa (4639 kg para 1500 kg)
		
		imprimirBitacora(rocky2);
		
		// Rocky III
		System.out.println();
		System.out.println("===== MISIÓN ROCKY III =====");
		
		Tripulada rocky3 = new Tripulada("Rocky III", TipoMision.LUNAR, "2026-12-15", atlas, sinsatelite, sinPiloto);
		agencia.altaMision(rocky3);
		System.out.println("Masa total inicial: " + rocky3.getMasaTotal() + " kg");
		
		intentar(rocky3, "listar"); // RECHAZADA: falta piloto
		reasignar(rocky3, sinMedico);
		
		intentar(rocky3, "listar"); // RECHAZADA: falta médico
		reasignar(rocky3, correcta);
		
		intentar(rocky3, "listar"); // OK
		intentar(rocky3, "lanzar"); // OK
		intentar(rocky3, "completar"); // OK: cohete no reutilizable -> retirado
		intentar(rocky3, "completar"); // NO PERMITIDO: ya está completada
		
		imprimirBitacora(rocky3);
	    
		// Rocky IV
		System.out.println();
		System.out.println("===== MISIÓN ROCKY IV =====");
		
		Tripulada rocky4 = new Tripulada("Rocky IV", TipoMision.ESTACION_ESPACIAL, "2027-01-15", atlas, sinsatelite, correcta);
		agencia.altaMision(rocky4);
		System.out.println("Masa total inicial: " + rocky4.getMasaTotal() + " kg");
		
		intentar(rocky4, "listar"); // RECHAZADA: el cohete está retirado
	    
		imprimirBitacora(rocky4);
	    
		// Rocky V
		System.out.println();
		System.out.println("===== MISIÓN ROCKY V =====");
		
		NoTripulada rocky5 = new NoTripulada("Rocky V", TipoMision.MARCIANA, "2027-02-15", starship, todas, "Robledo de Chavela");
		agencia.altaMision(rocky5);
		System.out.println("Masa total inicial: " + rocky5.getMasaTotal() + " kg");
		
		intentar(rocky5, "lanzar"); // NO PERMITIDO: todavía está planificada
		intentar(rocky5, "listar"); // OK
		intentar(rocky5, "lanzar"); // OK
		intentar(rocky5, "completar"); // OK: cohete reutilizable -> disponible
	    
		imprimirBitacora(rocky5);
	    
		// Rocky VI
		System.out.println();
		System.out.println("===== MISIÓN ROCKY VI =====");
		
		NoTripulada rocky6 = new NoTripulada("Rocky VI", TipoMision.ORBITAL, "2027-03-15", starship, solosatelite, "Robledo de Chavela");
		agencia.altaMision(rocky6);
		System.out.println("Masa total inicial: " + rocky6.getMasaTotal() + " kg");
		
		intentar(rocky6, "listar"); // OK
	    
		imprimirBitacora(rocky6);

	    
		// 3. GESTIÓN DESDE LA AGENCIA
		
		System.out.println();
		System.out.println("===== GESTIÓN DESDE LA AGENCIA =====");

		// Buscar una misión existente y otra que no existe
		try {
			Mision encontrada = agencia.buscarMision(rocky3.getCodigo());
			System.out.println("OK: encontrada " + encontrada.getCodigo() + " (" + encontrada.getNombre() + ")");
			Mision noencontrada = agencia.buscarMision("MIS-99");
			System.out.println("OK: encontrada " + noencontrada.getCodigo() + " (" + noencontrada.getNombre() + ")");
		} catch (ElementoNoEncontradoException e) {
			System.out.println("NO ENCONTRADO: " + e.getMessage());
		}

		// Dar de baja una misión lista no se permite porque tiene el cohete asignado
		try {
			agencia.bajaMision(rocky6.getCodigo());
			System.out.println("OK: misión " + rocky6.getCodigo() + " dada de baja");
		} catch (ElementoNoEncontradoException e) {
			System.out.println("NO ENCONTRADO: " + e.getMessage());
		} catch (OperacionNoPermitidaException e) {
			System.out.println("NO PERMITIDO: " + e.getMessage());
		}

		// Dar de baja un cohete asignado a una misión no se permite
		try {
			agencia.bajaCohete(starship.getCodigo());
			System.out.println("OK: cohete " + starship.getCodigo() + " dado de baja");
		} catch (ElementoNoEncontradoException e) {
			System.out.println("NO ENCONTRADO: " + e.getMessage());
		} catch (CoheteNoDisponibleException e) {
			System.out.println("NO PERMITIDO: " + e.getMessage());
		}

		// Dar de baja una misión cancelada sí se permite
		try {
			agencia.bajaMision(rocky1.getCodigo());
			System.out.println("OK: misión " + rocky1.getCodigo() + " dada de baja");
		} catch (ElementoNoEncontradoException e) {
			System.out.println("NO ENCONTRADO: " + e.getMessage());
		} catch (OperacionNoPermitidaException e) {
			System.out.println("NO PERMITIDO: " + e.getMessage());
		}
		
		System.out.println();
		System.out.println("===== TODOS LOS DATOS AGENCIA ESPACIAL =====");
		System.out.println(agencia);
		System.out.println("===== Elementos de la Agencia Espacial =====");
		for (Identificable elemento : agencia.listarTodos()) {
			System.out.println(elemento.getCodigo() + " -> " + elemento.getClass().getSimpleName());
		}
		
		
		// 4. INFORMES
		
		System.out.println();
		System.out.println("===== INFORMES =====");
		try {
			agencia.generarInformeMisiones("informe_misiones.txt");
			System.out.println("OK: generado informe_misiones.txt");
			agencia.generarInformeTripulantes("informe_astronautas.txt");
			System.out.println("OK: generado informe_astronautas.txt");
		} catch (IOException e) {
			System.out.println("ERROR AL GENERAR LOS INFORMES: " + e.getMessage());
		}
	}
}
