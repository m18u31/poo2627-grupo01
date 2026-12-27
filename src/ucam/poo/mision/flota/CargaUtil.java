package ucam.poo.mision.flota;

import java.util.Objects;
import ucam.poo.mision.comun.Identificable;

/**
 * Carga que viaja en una misión. Cada tipo de carga calcula su masa efectiva
 * sumando a la masa lo que le corresponde.
 */
public abstract class CargaUtil implements Identificable {
	
	// Contador para generar los identificadores
	private static int numIdentificador = 0;
	
	// Atributos
	private final String identificador;
    private String nombre;
    private double masa;

    /**
     * Crea una carga con un identificador automático. Si el nombre o la masa no son válidos, da un error.
     *
     * @param nombre nombre de la carga, no vacío
     * @param masa masa en kg, mayor que 0
     */
    protected CargaUtil(String nombre, double masa) {
    	
    	if (!validarTexto(nombre)) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (!validarMasa(masa)) {
            throw new IllegalArgumentException("La masa debe ser positiva: " + masa);
        }
        
    	numIdentificador++;
        this.identificador = "CAR-" + numIdentificador;

        this.nombre = nombre;
        this.masa = masa;
    }


    /**
     * Comprueba que un texto no es null ni está vacío.
     *
     * @param texto texto que se comprueba
     * @return true si el texto es válido
     */
    protected static boolean validarTexto(String texto) {
        return texto != null && !texto.isBlank();
    }

    /**
     * Comprueba que una masa es mayor que 0 y es un número normal.
     *
     * @param masa masa que se comprueba
     * @return true si la masa es válida
     */
    protected static boolean validarMasa(double masa) {
        return masa > 0 && Double.isFinite(masa);
    }
    
    /**
     * Devuelve el código de la carga.
     *
     * @return el código de la carga
     */
    @Override
    public String getCodigo() {
        return identificador;
    }

    /**
     * Devuelve el nombre de la carga.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Cambia el nombre si el nuevo valor es válido.
     *
     * @param nombre nuevo nombre, no vacío
     * @return true si se ha cambiado, false si no era válido
     */
    public boolean setNombre(String nombre) {
        if (validarTexto(nombre)) {
            this.nombre = nombre;
            return true;
        }
        return false;
    }

    /**
     * Devuelve la masa de la carga, sin añadidos.
     *
     * @return la masa en kg
     */
    public double getMasa() {
        return masa;
    }

    /**
     * Cambia la masa si el nuevo valor es válido.
     *
     * @param masa nueva masa en kg, mayor que 0
     * @return true si se ha cambiado, false si no era válida
     */
    public boolean setMasa(double masa) {
        if (validarMasa(masa)) {
            this.masa = masa;
            return true;
        }
        return false;
    }

    /**
     * Calcula la masa efectiva: la masa más lo que añade cada tipo de carga.
     *
     * @return la masa efectiva en kg
     */
    public final double getMasaEfectiva() {
    	return masa + getMasaAdicional();
    }
    
    /**
     * Devuelve lo que cada tipo de carga suma a su masa (combustible, baterías...).
     *
     * @return la masa que se suma, en kg
     */
    protected abstract double getMasaAdicional();

    @Override
    /**
     * Dos cargas son iguales si tienen el mismo identificador.
     *
     * @param o objeto con el que se compara
     * @return true si son la misma carga
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargaUtil cargaUtil = (CargaUtil) o;
        return Objects.equals(identificador, cargaUtil.identificador);
    }

    @Override
    /**
     * Calcula un número a partir del identificador de la carga.
     *
     * @return el número calculado
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    /**
     * Devuelve un texto con los datos de la carga.
     *
     * @return el texto con el identificador, el nombre y la masa
     */
    public String toString() {
        return "Carga [" + identificador + "] " + nombre + " - Masa: " + masa + " kg";
    }

}