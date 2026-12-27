package ucam.poo.mision.flota;

/** Satélite: masa efectiva = masa + combustible de maniobra */
public class Satelite extends CargaUtil {
	
	// Atributo
	private double combustibleManiobra;

	/**
	 * Crea el satélite. Si algún dato no es válido, da un error.
	 *
	 * @param nombre nombre del satélite, no vacío
	 * @param masa masa en kg, mayor que 0
	 * @param combustibleManiobra combustible de maniobra en kg, no negativo
	 */
    public Satelite(String nombre, double masa, double combustibleManiobra) {
        super(nombre, masa);
        
        if (!validarCombustible(combustibleManiobra)) {
            throw new IllegalArgumentException("Combustible no válido: " + combustibleManiobra);
        }
        
        this.combustibleManiobra = combustibleManiobra;
    }

    // Comprueba que el combustible no es negativo
    private static boolean validarCombustible(double combustible) {
        return combustible >= 0 && Double.isFinite(combustible);
    }

    /**
     * Devuelve el combustible de maniobra.
     *
     * @return el combustible en kg
     */
    public double getCombustibleManiobra() {
        return combustibleManiobra;
    }

    /**
     * Cambia el combustible de maniobra si el nuevo valor es válido.
     *
     * @param combustibleManiobra nuevo combustible en kg, no negativo
     * @return true si se ha cambiado, false si no era válido
     */
    public boolean setCombustibleManiobra(double combustibleManiobra) {
        if (validarCombustible(combustibleManiobra)) {
            this.combustibleManiobra = combustibleManiobra;
            return true;
        }
        return false;
    }

    @Override
    /**
     * Devuelve lo que suma el satélite a su masa: el combustible de maniobra.
     *
     * @return el combustible de maniobra en kg
     */
    protected double getMasaAdicional() {
        return combustibleManiobra;
    }

    @Override
    /**
     * Devuelve un texto con los datos del satélite.
     *
     * @return el texto con los datos de la carga, el combustible y la masa efectiva
     */
    public String toString() {
        return super.toString() + " [Satélite - Combustible de maniobra: " + combustibleManiobra + " kg, Masa efectiva: " + getMasaEfectiva() + " kg]";
    }

}