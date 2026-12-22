package ucam.poo.mision.flota;

import java.util.Objects;
import ucam.poo.mision.comun.Identificable;

//Carga útil que viaja en una misión, cada tipo calcula su masa efectiva
public abstract class CargaUtil implements Identificable {
	
	// Contador para generar los identificadores
	private static int numIdentificador = 0;
	
	// Atributos
	private final String identificador;
    private String nombre;
    private double masa;

    // Crea una carga con identificador automático, lanza IllegalArgumentException si el nombre o la masa no son válidos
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


    // Comprueba que el texto no es null ni está vacío
    protected static boolean validarTexto(String texto) {
        return texto != null && !texto.isBlank();
    }

    // Comprueba que la masa es positiva y finita
    protected static boolean validarMasa(double masa) {
        return masa > 0 && Double.isFinite(masa);
    }
    
    // Devuelve el codigo de la carga
    @Override
    public String getCodigo() {
        return identificador;
    }

    // Devuelve el nombre
    public String getNombre() {
        return nombre;
    }
    
    // Cambia el nombre si es válido
    public boolean setNombre(String nombre) {
        if (validarTexto(nombre)) {
            this.nombre = nombre;
            return true;
        }
        return false;
    }

    // Devuelve la masa sin añadidos
    public double getMasa() {
        return masa;
    }

    // Cambia la masa si es válida
    public boolean setMasa(double masa) {
        if (validarMasa(masa)) {
            this.masa = masa;
            return true;
        }
        return false;
    }

    // Calcula la masa efectiva: la masa más lo que añade cada tipo de carga
    public final double getMasaEfectiva() {
    	return masa + getMasaAdicional();
    }
    
    // Devuelve lo que cada tipo de carga suma a su masa (combustible, baterías...)
    protected abstract double getMasaAdicional();

    @Override
    // Dos cargas son iguales si tienen el mismo identificador
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargaUtil cargaUtil = (CargaUtil) o;
        return Objects.equals(identificador, cargaUtil.identificador);
    }

    @Override
    // Código hash a partir del identificador
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    // Texto con los datos de la carga
    public String toString() {
        return "Carga [" + identificador + "] " + nombre + " - Masa: " + masa + " kg";
    }

}