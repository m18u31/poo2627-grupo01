package ucam.poo.mision.app;

import java.util.HashSet;
import java.util.Set;

import ucam.poo.mision.flota.*;
import ucam.poo.mision.misiones.*;
import ucam.poo.mision.tripulacion.*;

public class DemoConsola {
	
	//Metodo para imprimir la bitacora de una mision
	public static void imprimirBitacora(Mision mision) {
		System.out.println("Bitacora de la mision " + mision.getCodigo() + ":");
		for (String entrada : mision.getBitacora()) {
			System.out.println(entrada);
		}
	}
	
	//Metodo para generar listas de astronautas
	public static Set<Tripulante> listasAstronautas(int opcion) {
		AstronautaDeCarrera astronauta1 = new AstronautaDeCarrera("Pedro","Duque","Duque", "España", 1990,Tripulante.Especialidad.COMANDANTE,new String[] {"Insulina"},null,null,250,2);
		AstronautaDeCarrera astronauta2 = new AstronautaDeCarrera("Paco","Fernandez","Orihuela","México",1997,Tripulante.Especialidad.PILOTO,null,null,null,320,3);
		AstronautaInvitado astronauta3 = new AstronautaInvitado("Isabel","García","Sánchez","Colombia",1990,Tripulante.Especialidad.PILOTO,new String[] {"Gafas","Vitamina D"},null,null,420, "ESA");
		AstronautaFormacion astronauta4 = new AstronautaFormacion("Ana","Pascual","Riquelme","Argentina", 2002,Tripulante.Especialidad.INGENIERO,null,null,null,250,2);
		AstronautaDeCarrera astronauta5 = new AstronautaDeCarrera("Omar","Santana","Fuentes","España",1997,Tripulante.Especialidad.MEDICO,null,Set.of(astronauta3),Set.of(astronauta2),320,4);
		AstronautaDeCarrera astronauta6 = new AstronautaDeCarrera("Lucía", "Navarro", "Soler", "Ecuador", 1992,Tripulante.Especialidad.INGENIERO, new String[] {"Alergia al polen"}, null, Set.of(astronauta4), 480, 5);
		AstronautaInvitado astronauta7 = new AstronautaInvitado("Jorge", "Molina", "Rey","Estados Unidos",  1988,Tripulante.Especialidad.CIENTIFICO, null, Set.of(astronauta5), null, 390, "NASA");
		AstronautaFormacion astronauta8 = new AstronautaFormacion("Carla", "Vega", "Núñez","España", 2001, Tripulante.Especialidad.PILOTO, new String[] {"Gafas"}, Set.of(astronauta2), Set.of(astronauta1), 180, 3);
		AstronautaDeCarrera astronauta9 = new AstronautaDeCarrera("Daniel", "Serrano", "Gil","España", 1985,Tripulante.Especialidad.COMANDANTE,null, Set.of(astronauta3), Set.of(astronauta6),720, 8);
		AstronautaInvitado astronauta10 = new AstronautaInvitado("Nerea", "Campos", "León","España", 1995, Tripulante.Especialidad.MEDICO, new String[] {"Vitamina D"}, null, Set.of(astronauta5),310, "ESA");
		
		Set<Tripulante> tripulantes = new HashSet<>();
		
		switch (opcion) {
		    case 1: //Astronautas incompatibles
		    	tripulantes.add(astronauta1);
		    	tripulantes.add(astronauta3);
		    	tripulantes.add(astronauta5);
		    	return tripulantes;
		    case 2: //Falta piloto
		    	tripulantes.add(astronauta1);
		    	tripulantes.add(astronauta4);
		    	tripulantes.add(astronauta6);
		    	return tripulantes;
		    case 3: //Falta medico
		    	tripulantes.add(astronauta1);
		    	tripulantes.add(astronauta2);
		    	tripulantes.add(astronauta3);
		    	return tripulantes;
		    case 4: //Demasiados astronautas
		    	tripulantes.add(astronauta1);
		    	tripulantes.add(astronauta2);
		    	tripulantes.add(astronauta3);
		    	tripulantes.add(astronauta4);
		    	tripulantes.add(astronauta6);
		    	tripulantes.add(astronauta10);
		    	return tripulantes;
		    case 5: //Grupo correcto
		    	tripulantes.add(astronauta8);
		    	tripulantes.add(astronauta9);
		    	tripulantes.add(astronauta10);
		    	return tripulantes;
		}
		//En caso de error en el switch, se devuelve el grupo correcto
		tripulantes.add(astronauta8);
    	tripulantes.add(astronauta9);
    	tripulantes.add(astronauta10);
    	return tripulantes;
	}
	
	//Metodo para generar listas de cargas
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
	
	public static void main(String[] args) {
		
		Cohete cohete1 = new Cohete("Delta IV", 1500.0, 3, false);
		Cohete cohete2 = new Cohete("Atlas V", 5000.0, 3, false);
		Cohete cohete3 = new Cohete("Starship", 11000.0, 4, true);
		
		//MISION 1
		System.out.println("-----MISION 1-----");
		
		Tripulada rocky1 = new Tripulada ("Rocky I", TipoMision.ORBITAL, "2026-11-15", cohete1, listasCargas(1), listasAstronautas(1));
		
		System.out.println("1) Aceptando mision " + rocky1.getCodigo() + ": " + rocky1.misionLista());
		System.out.println("Reasignando tripulacion a " + rocky1.getCodigo() + ": " + rocky1.asignarTripulacion(listasAstronautas(4)));
		System.out.println("2) Aceptando mision " + rocky1.getCodigo() + ": " + rocky1.misionLista());
		System.out.println("Reasignando tripulacion a " + rocky1.getCodigo() + ": " + rocky1.asignarTripulacion(listasAstronautas(5)));
		System.out.println("3) Aceptando mision " + rocky1.getCodigo() + ": " + rocky1.misionLista());
		System.out.println("4) Cancelando mision " + rocky1.getCodigo() + ": " + rocky1.misionCancelada());
		
		imprimirBitacora(rocky1);
		
		//MISION 2
		System.out.println("-----MISION 2-----");
		
		Tripulada rocky2 = new Tripulada ("Rocky II", TipoMision.LUNAR, "2026-12-15", cohete1, listasCargas(4), listasAstronautas(2));
		
		System.out.println("1) Aceptando mision " + rocky2.getCodigo() + ": " + rocky2.misionLista());
		
		imprimirBitacora(rocky2);
		
		//MISION 3
		System.out.println("-----MISION 3-----");
		
		Tripulada rocky3 = new Tripulada ("Rocky III", TipoMision.LUNAR, "2026-12-15", cohete2, listasCargas(4), listasAstronautas(2));
		
		System.out.println("1) Aceptando mision " + rocky3.getCodigo() + ": " + rocky3.misionLista());
		System.out.println("Reasignando tripulacion a " + rocky3.getCodigo() + ": " + rocky3.asignarTripulacion(listasAstronautas(3)));
		System.out.println("2) Aceptando mision " + rocky3.getCodigo() + ": " + rocky3.misionLista());
		System.out.println("Reasignando tripulacion a " + rocky3.getCodigo() + ": " + rocky3.asignarTripulacion(listasAstronautas(5)));
		System.out.println("3) Aceptando mision " + rocky3.getCodigo() + ": " + rocky3.misionLista());
		System.out.println("4) Lanzando mision " + rocky3.getCodigo() + ": " + rocky3.misionLanzada());
		System.out.println("4) Completando mision " + rocky3.getCodigo() + ": " + rocky3.misionCompletada());
		
		imprimirBitacora(rocky3);
		
		//MISION 4
		System.out.println("-----MISION 4-----");
		
		Tripulada rocky4 = new Tripulada ("Rocky IV", TipoMision.ESTACION_ESPACIAL, "2027-01-15", cohete2, listasCargas(4), listasAstronautas(5));
		
		System.out.println("1) Aceptando mision " + rocky4.getCodigo() + ": " + rocky4.misionLista());
		
		imprimirBitacora(rocky4);
		
		//MISION 5
		System.out.println("-----MISION 5-----");
		
		NoTripulada rocky5 = new NoTripulada ("Rocky V", TipoMision.MARCIANA, "2027-02-15", cohete3, listasCargas(5), "Robledo de Chavela");
		
		System.out.println("1) Aceptando mision " + rocky5.getCodigo() + ": " + rocky5.misionLista());
		System.out.println("2) Lanzando mision " + rocky5.getCodigo() + ": " + rocky5.misionLanzada());
		System.out.println("3) Completando mision " + rocky5.getCodigo() + ": " + rocky5.misionCompletada());
		
		imprimirBitacora(rocky5);
		
		//MISION 6
		System.out.println("-----MISION 6-----");
		
		NoTripulada rocky6 = new NoTripulada ("Rocky VI", TipoMision.MARCIANA, "2027-03-15", cohete3, listasCargas(5), "Robledo de Chavela");
		
		System.out.println("1) Aceptando mision " + rocky6.getCodigo() + ": " + rocky6.misionLista());
		System.out.println("2) Lanzando mision " + rocky6.getCodigo() + ": " + rocky6.misionLanzada());
		System.out.println("3) Completando mision " + rocky6.getCodigo() + ": " + rocky6.misionCompletada());
		
		imprimirBitacora(rocky6);
	}
}
