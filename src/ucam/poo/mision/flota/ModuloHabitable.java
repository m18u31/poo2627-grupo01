package ucam.poo.mision.flota;
/** Módulo habitable: masa efectiva = masa + 250 kg de soporte vital por plaza */
public class ModuloHabitable extends CargaUtil {
	
	/**  Kilos de soporte vital por cada plaza */
	public static final double KG_SOPORTE_VITAL_POR_PLAZA = 250.0;
	
	// Atributo
    private int plazas;

    /**
     * Crea el módulo habitable. Si algún dato no es válido, da un error.
     *
     * @param nombre nombre del módulo, no vacío
     * @param masa masa en kg, mayor que 0
     * @param plazas número de plazas, mayor que 0
     */
    public ModuloHabitable(String nombre, double masa, int plazas) {
        super(nombre, masa);
        
        if (!validarPlazas(plazas)) {
            throw new IllegalArgumentException("Plazas no válidas: " + plazas);
        }
        
        this.plazas = plazas;
    }

    // Comprueba que hay al menos una plaza
    private static boolean validarPlazas(int plazas) {
        return plazas > 0;
    }

    /**
     * Devuelve las plazas del módulo.
     *
     * @return el número de plazas
     */
    public int getPlazas() {
        return plazas;
    }

    /**
     * Cambia las plazas si el nuevo valor es válido.
     *
     * @param plazas nuevo número de plazas, mayor que 0
     * @return true si se ha cambiado, false si no era válido
     */
    public boolean setPlazas(int plazas) {
        if (validarPlazas(plazas)) {
            this.plazas = plazas;
            return true;
        }
        return false;
    }

    @Override
    /**
     * Devuelve lo que suma el módulo a su masa: el soporte vital de todas las plazas.
     *
     * @return el soporte vital total en kg
     */
    protected double getMasaAdicional() {
        return plazas * KG_SOPORTE_VITAL_POR_PLAZA;
    }

    @Override
    /**
     * Devuelve un texto con los datos del módulo.
     *
     * @return el texto con los datos de la carga, las plazas y la masa efectiva
     */
    public String toString() {
        return super.toString() + " [Módulo Habitable - Plazas: " + plazas + ", Efectiva: " + getMasaEfectiva() + " kg]";
    }

}