package ucam.poo.mision.misiones;

import java.time.LocalDate; //Para las fechas
import java.util.ArrayList;
import java.util.List;

/**
 * Registro cronológico de los cambios relevantes de una misión.
 * <p>
 * Cada entrada guarda la fecha en que se creó y un texto descriptivo.
 * <p>
 * La bitácora la crea la propia Mision al construirse y no se comparte con ningún otro objeto (relación de composición).
 * <p>
 * Desde fuera solo se puede consultar una copia de las entradas.
 */
public class Bitacora {
	/** Entradas de la bitácora en orden de creación. */
	private final List<String> entradas;

	/** Crea una bitácora vacía. */
    public Bitacora() {
    	this.entradas = new ArrayList<>();
    }

    /**
     * Añade una entrada a la bitácora con la fecha actual delante del texto (con el formato AAAA-MM-DD: texto).
     *
     * @param linea texto de la entrada
     * @return devuelve true si se ha añadido la entrada o false si el texto es null o está vacío
     */
    public boolean anadir(String linea) {
		if(linea == null || linea.isBlank()) {
			return false;
		}
		
		entradas.add(LocalDate.now() + ": " + linea); //Escribe la entrada
		return true;
	}
    
    /**
     * Devuelve las entradas de la bitácora en el orden en que se anotaron.
     * <p>
     * La lista devuelta es una copia y modificarla no cambia la bitácora.
     *
     * @return copia de la lista de entradas. Cada una con su fecha y su texto
     */
    public List<String> getEntradas() {
    	List<String> copia = new ArrayList<>(entradas);
    	return copia;
    }
    
    /**
     * Devuelve todas las entradas de la bitácora (una por línea).
     *
     * @return texto con todas las entradas separadas por saltos de línea
     */
    @Override
    public String toString() {
        String texto = "";
        for (String entrada : entradas) {
            texto = texto + entrada + "\n";
        }
        return texto;
    }
}
