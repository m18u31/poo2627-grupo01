package ucam.poo.mision.misiones;

import java.time.LocalDate; //Para las fechas
import java.util.ArrayList;
import java.util.List;

public class Bitacora {
	private final List<String> entradas;

    public Bitacora() {
    	this.entradas = new ArrayList<>();
    }

    public boolean anadir(String linea) {
		if(linea == null || linea.isBlank()) {
			return false;
		}
		
		entradas.add(LocalDate.now() + ": " + linea); //Escribe la entrada
		return true;
	}
    
    public List<String> getEntradas() {
    	List<String> copia = new ArrayList<>(entradas);
    	return copia;
    }
    
    @Override
    public String toString() {
        String texto = "";
        for (String entrada : entradas) {
            texto = texto + entrada + "\n";
        }
        return texto;
    }
    
}
