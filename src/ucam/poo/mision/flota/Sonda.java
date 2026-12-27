package ucam.poo.mision.flota;

/** Sonda con destino: masa efectiva = masa + combustible de trayectoria */
public class Sonda extends CargaUtil {
	
	// Atributos
	private double combustibleTrayectoria;
    private String destino;

    /**
     * Crea la sonda. Si algún dato no es válido, da un error.
     *
     * @param nombre nombre de la sonda, no vacío
     * @param masa masa en kg, mayor que 0
     * @param combustibleTrayectoria combustible de la trayectoria en kg, no negativo
     * @param destino destino de la sonda (por ejemplo, Marte), no vacío
     */
    public Sonda(String nombre, double masa, double combustibleTrayectoria, String destino) {
        super(nombre, masa);
        
        if (!validarCombustible(combustibleTrayectoria)) {
            throw new IllegalArgumentException("Combustible no válido: " + combustibleTrayectoria);
        }
        if (!validarTexto(destino)) {
            throw new IllegalArgumentException("El destino no puede estar vacío");
        }
        
        this.combustibleTrayectoria = combustibleTrayectoria;
        this.destino = destino;
    }

    // Comprueba que el combustible no es negativo
    private static boolean validarCombustible(double combustible) {
        return combustible >= 0 && Double.isFinite(combustible);
    }

    /**
     * Devuelve el combustible de la trayectoria.
     *
     * @return el combustible en kg
     */
    public double getCombustibleTrayectoria() {
        return combustibleTrayectoria;
    }

    /**
     * Cambia el combustible de la trayectoria si el nuevo valor es válido.
     *
     * @param combustibleTrayectoria nuevo combustible en kg, no negativo
     * @return true si se ha cambiado, false si no era válido
     */
    public boolean setCombustibleTrayectoria(double combustibleTrayectoria) {
        if (validarCombustible(combustibleTrayectoria)) {
            this.combustibleTrayectoria = combustibleTrayectoria;
            return true;
        }
        return false;
    }

    /**
     * Devuelve el destino de la sonda.
     *
     * @return el destino
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Cambia el destino si el nuevo valor es válido.
     *
     * @param destino nuevo destino, no vacío
     * @return true si se ha cambiado, false si no era válido
     */
    public boolean setDestino(String destino) {
        if (validarTexto(destino)) {
            this.destino = destino;
            return true;
        }
        return false;
    }

    @Override
    /**
     * Devuelve lo que suma la sonda a su masa: el combustible de la trayectoria.
     *
     * @return el combustible de la trayectoria en kg
     */
    protected double getMasaAdicional() {
        return combustibleTrayectoria;
    }

    @Override
    /**
     * Devuelve un texto con los datos de la sonda.
     *
     * @return el texto con los datos de la carga, el destino, el combustible y la masa efectiva
     */
    public String toString() {
        return super.toString() + " [Sonda - Destino: " + destino + ", Combustible: " + combustibleTrayectoria + " kg, Efectiva: " + getMasaEfectiva() + " kg]";
    }

}