package ucam.poo.mision.app;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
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
	 * Metodo para imprimir la bitacora de una mision.
	 *
	 * @param mision misión cuya bitácora se muestra
	 */
	public static void imprimirBitacora(Mision mision) {
		System.out.println("Bitacora de la mision " + mision.getCodigo() + ":");
		for (String entrada : mision.getBitacora()) {
			System.out.println(entrada);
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
	        System.out.println("OK: " + mision.getCodigo() + " -> " + mision.getEstado());
	        
	    } catch (ReglaSeguridadException e) {
	        System.out.println("RECHAZADA [" + e.getRegla() + "]: " + e.getMessage());
	    } catch (OperacionNoPermitidaException e) {
	        System.out.println("NO PERMITIDO: " + e.getMessage());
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
	        System.out.println("NO PERMITIDO: " + e.getMessage());
	    } catch (IllegalArgumentException e) {
	        System.out.println("DATOS INVÁLIDOS: " + e.getMessage());
	    }
	}
	
	/**
	 * Metodo para generar Sets de astronautas de prueba.
	 *
	 * @param opcion elección de la tripulación
	 * @return Set con los tripulantes de la opción elegida
	 * @throws ElementoInvalidoException 
	 */
	
	static RegistroTripulantes registroT = new RegistroTripulantes();
	
	public static void crearTripulantes() throws ElementoInvalidoException{
		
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
		Set<Tripulante> tripulantes = Set.of(astronauta1, astronauta2, astronauta3, astronauta4, astronauta5, astronauta6, astronauta7, astronauta8, astronauta9, astronauta10);
		
		for (Tripulante tripulante : tripulantes ) {
			registroT.altaTripulante(tripulante);
		}
		
	}
	
	public static Set<Tripulante> listasAstronautas(int opcion) throws ElementoNoEncontradoException {
		
		Set<Tripulante> tripulantes = new HashSet<>();
		
		
		
		switch (opcion) {
		    case 1: //Astronautas incompatibles
		    	tripulantes.add(registroT.buscar("AST-0"));
		    	tripulantes.add(registroT.buscar("AST-2"));
		    	tripulantes.add(registroT.buscar("AST-4"));
		    	return tripulantes;
		    case 2: //Falta piloto
		    	tripulantes.add(registroT.buscar("AST-0"));
		    	tripulantes.add(registroT.buscar("AST-3"));
		    	tripulantes.add(registroT.buscar("AST-5"));
		    	return tripulantes;
		    case 3: //Falta medico
		    	tripulantes.add(registroT.buscar("AST-0"));
		    	tripulantes.add(registroT.buscar("AST-1"));
		    	tripulantes.add(registroT.buscar("AST-2"));
		    	return tripulantes;
		    case 4: //Demasiados astronautas
		    	tripulantes.add(registroT.buscar("AST-0"));
		    	tripulantes.add(registroT.buscar("AST-1"));
		    	tripulantes.add(registroT.buscar("AST-2"));
		    	tripulantes.add(registroT.buscar("AST-3"));
		    	tripulantes.add(registroT.buscar("AST-5"));
		    	tripulantes.add(registroT.buscar("AST-9"));
		    	return tripulantes;
		    case 5: //Grupo correcto
		    	tripulantes.add(registroT.buscar("AST-7"));
		    	tripulantes.add(registroT.buscar("AST-8"));
		    	tripulantes.add(registroT.buscar("AST-9"));
		    	return tripulantes;
		}
		
		
		//En caso de error en el switch, se devuelve el grupo correcto
		tripulantes.add(registroT.buscar("AST-7"));
    	tripulantes.add(registroT.buscar("AST-8"));
    	tripulantes.add(registroT.buscar("AST-9"));
    	return tripulantes;
	}
	
	
	
	/**
	 * Metodo para generar Sets de cargas de prueba.
	 *
	 * @param opcion elección del lote
	 * @return Set con las cargas de la opción elegida
	 */
	public static Set<CargaUtil> listasCargas(int opcion) {
		Satelite satelite = new Satelite("Satelite", 2623.0, 3469.0);
		Sonda sonda = new Sonda("Sonda", 750.0, 104.0, "Luna");
		ModuloHabitable moduloHabitable = new ModuloHabitable("Modulo Habitable N4", 1400.0, 4);
		Rover rover = new Rover("Rover", 953.3, 71.7);
		
		Set<CargaUtil> cargasUtiles = new HashSet<>();
		
		switch (opcion) {
			case 1: //Nada
				return null;    
			case 2: //Solo satelite
		    	cargasUtiles.add(satelite);
		    	return cargasUtiles;
		    case 3: //Solo sonda
		    	cargasUtiles.add(sonda);
		    	return cargasUtiles;
		    case 4: //Todo sin satelite
		    	cargasUtiles.add(sonda);
		    	cargasUtiles.add(moduloHabitable);
		    	cargasUtiles.add(rover);
		    	return cargasUtiles;
		    case 5: //Todo
		    	cargasUtiles.add(satelite);
		    	cargasUtiles.add(sonda);
		    	cargasUtiles.add(moduloHabitable);
		    	cargasUtiles.add(rover);
		    	return cargasUtiles;
		}
		//En caso de error en el switch, se devuelve el kit completo
		cargasUtiles.add(satelite);
    	cargasUtiles.add(sonda);
    	cargasUtiles.add(moduloHabitable);
    	cargasUtiles.add(rover);
    	return cargasUtiles;
	}
	
	/**
	 * Punto de entrada de la demostración. Ejecuta todos los casos y captura cualquier error inesperado
	 * para que no llegue al usuario sin tratar.
	 *
	 * @param args argumentos propios de main
	 */
	public static void main(String[] args) {
		try {
			ejecutarDemo();
		} catch (Exception e) {
			System.out.println("Error inesperado: " + e.getMessage());
		}
	}
	
	/** Ejecuta todos los casos de la demostración. 
	 * @throws ElementoInvalidoException */
	private static void ejecutarDemo() throws ElementoInvalidoException,ElementoNoEncontradoException {
		
		RegistroMisiones registro = new RegistroMisiones();
		
		Cohete cohete1 = new Cohete("Delta IV", 1500.0, 3, false);
		Cohete cohete2 = new Cohete("Atlas V", 5000.0, 3, false);
		Cohete cohete3 = new Cohete("Starship", 11000.0, 4, true);
		
		crearTripulantes();
		
		
		//MISION 0 con datos invalidos: el objeto no llega a crearse
		//Se prueba al principio para evitar el try/catch en toda la prueba
	    System.out.println("-----MISION 0-----");
	    try {
	        new NoTripulada("", TipoMision.ORBITAL, "2026-10-15", cohete3, null, "Robledo de Chavela");
	    } catch (IllegalArgumentException e) {
	        System.out.println("DATOS INVÁLIDOS: " + e.getMessage());
	    }
	    try {
	        new Tripulada("Rocky VII", TipoMision.ORBITAL, "2026-10-15", null, null, listasAstronautas(5));
	    } catch (IllegalArgumentException e) {
	        System.out.println("DATOS INVÁLIDOS: " + e.getMessage());
	    }
		
		
		//MISION 1:
	    System.out.println("-----MISION 1-----");
	    
	    Tripulada rocky1 = new Tripulada("Rocky I", TipoMision.ORBITAL, "2026-11-15", cohete1, listasCargas(1), listasAstronautas(1));
	    registro.alta(rocky1);
	    System.out.println("Masa total inicial: " + rocky1.getMasaTotal() + " kg");
	    
	    intentar(rocky1, "listar");                  // RECHAZADA: incompatibles
	    reasignar(rocky1, listasAstronautas(4));
	    
	    intentar(rocky1, "listar");                  // RECHAZADA: aforo
	    reasignar(rocky1, listasAstronautas(5));
	    
	    intentar(rocky1, "listar");                  // OK
	    reasignar(rocky1, listasAstronautas(1));     // NO PERMITIDO: ya está lista
	    
	    intentar(rocky1, "cancelar");                // OK
	    
	    imprimirBitacora(rocky1);

	    
	    //MISION 2:
	    System.out.println("-----MISION 2-----");
	    
	    Tripulada rocky2 = new Tripulada("Rocky II", TipoMision.LUNAR, "2026-12-15", cohete1, listasCargas(4), listasAstronautas(2));
	    registro.alta(rocky2);
	    System.out.println("Masa total inicial: " + rocky2.getMasaTotal() + " kg");
	    
	    intentar(rocky2, "listar");                  // RECHAZADA: masa
	    
	    imprimirBitacora(rocky2);

	    
	    //MISION 3:
	    System.out.println("-----MISION 3-----");
	    
	    Tripulada rocky3 = new Tripulada("Rocky III", TipoMision.LUNAR, "2026-12-15", cohete2, listasCargas(4), listasAstronautas(2));
	    registro.alta(rocky3);
	    System.out.println("Masa total inicial: " + rocky3.getMasaTotal() + " kg");
	    
	    intentar(rocky3, "listar");                  // RECHAZADA: falta piloto
	    reasignar(rocky3, listasAstronautas(3));
	    
	    intentar(rocky3, "listar");                  // RECHAZADA: falta médico (variante A)
	    reasignar(rocky3, listasAstronautas(5));
	    
	    intentar(rocky3, "listar");                  // OK
	    intentar(rocky3, "lanzar");                  // OK
	    intentar(rocky3, "completar");               // OK: cohete no reutilizable -> retirado
	    intentar(rocky3, "completar");               // NO PERMITIDO: ya completada
	    
	    imprimirBitacora(rocky3);

	    
	    //MISION 4:
	    System.out.println("-----MISION 4-----");
	    
	    Tripulada rocky4 = new Tripulada("Rocky IV", TipoMision.ESTACION_ESPACIAL, "2027-01-15", cohete2, listasCargas(4), listasAstronautas(5));
	    registro.alta(rocky4);
	    System.out.println("Masa total inicial: " + rocky4.getMasaTotal() + " kg");
	    
	    intentar(rocky4, "listar");                  // RECHAZADA: cohete retirado
	    
	    imprimirBitacora(rocky4);

	    
	    //MISION 5:
	    System.out.println("-----MISION 5-----");
	    
	    NoTripulada rocky5 = new NoTripulada("Rocky V", TipoMision.MARCIANA, "2027-02-15", cohete3, listasCargas(5), "Robledo de Chavela");
	    registro.alta(rocky5);
	    System.out.println("Masa total inicial: " + rocky5.getMasaTotal() + " kg");
	    
	    intentar(rocky5, "lanzar");                  // NO PERMITIDO: aún planificada
	    intentar(rocky5, "listar");
	    intentar(rocky5, "lanzar");
	    intentar(rocky5, "completar");               // cohete reutilizable -> disponible
	    
	    imprimirBitacora(rocky5);

	    
	    //MISION 6:
	    System.out.println("-----MISION 6-----");
	    
	    NoTripulada rocky6 = new NoTripulada("Rocky VI", TipoMision.MARCIANA, "2027-03-15", cohete3, listasCargas(5), "Robledo de Chavela");
	    registro.alta(rocky6);
	    System.out.println("Masa total inicial: " + rocky6.getMasaTotal() + " kg");
	    
	    intentar(rocky6, "listar");
	    intentar(rocky6, "lanzar");
	    intentar(rocky6, "completar");
	    
	    imprimirBitacora(rocky6);
	    
	    
	    //INFORMES
	    System.out.println("-----INFORMES-----");
	    try {
	        GeneradorInformes.informeMisiones("informe_misiones.txt", registro.listar());
	        GeneradorInformes.informeTripulantes("informe_tripulantes.txt", registroT.listadoTripulantes());
	        
	        System.out.println("OK: informes generados");
	    } catch (IOException e) {
	        System.out.println("ERROR AL GENERAR INFORMES: " + e.getMessage());
	    }
	}
}
