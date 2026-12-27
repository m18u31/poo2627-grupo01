package ucam.poo.mision.flota;

/** Rover (variante A): masa efectiva = masa + baterías */
public class Rover extends CargaUtil {
	// Atributo
	private double baterias;

	/**
	 * Crea el rover. Si algún dato no es válido, da un error.
	 *
	 * @param nombre nombre del rover, no vacío
	 * @param masa masa en kg, mayor que 0
	 * @param baterias masa de las baterías en kg, no negativa
	 */
    public Rover(String nombre, double masa, double baterias) {
        super(nombre, masa);
        
        if (!validarBaterias(baterias)) {
            throw new IllegalArgumentException("Baterías no válidas: " + baterias);
        }

        this.baterias = baterias;
    }

    // Comprueba que las baterías no son negativas
    private static boolean validarBaterias(double baterias) {
        return baterias >= 0 && Double.isFinite(baterias);
    }

    /**
     * Devuelve la masa de las baterías.
     *
     * @return las baterías en kg
     */
    public double getBaterias() {
        return baterias;
    }

    /**
     * Cambia la masa de las baterías si el nuevo valor es válido.
     *
     * @param baterias nueva masa de las baterías en kg, no negativa
     * @return true si se ha cambiado, false si no era válida
     */
    public boolean setBaterias(double baterias) {
        if (validarBaterias(baterias)) {
            this.baterias = baterias;
            return true;
        }
        return false;
    }

    @Override
    /**
     * Devuelve lo que suma el rover a su masa: las baterías.
     *
     * @return las baterías en kg
     */
    protected double getMasaAdicional() {
        return baterias;
    }

    @Override
    /**
     * Devuelve un texto con los datos del rover.
     *
     * @return el texto con los datos de la carga, las baterías y la masa efectiva
     */
    public String toString() {
        return super.toString() + " [Rover - Baterías: " + baterias + " kg, Efectiva: " + getMasaEfectiva() + " kg]";
    }
}