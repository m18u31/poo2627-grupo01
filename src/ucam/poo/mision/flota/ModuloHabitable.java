package ucam.poo.mision.flota;
// Módulo habitable: masa efectiva = masa + 250 kg de soporte vital por plaza
public class ModuloHabitable extends CargaUtil {
	
	// Kilos de soporte vital por cada plaza
	public static final double KG_SOPORTE_VITAL_POR_PLAZA = 250.0;
	
	// Atributo
    private int plazas;

    // Crea el módulo, lanza IllegalArgumentException si algún dato no es válido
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

    // Getter y setter de las plazas
    public int getPlazas() {
        return plazas;
    }

    public boolean setPlazas(int plazas) {
        if (validarPlazas(plazas)) {
            this.plazas = plazas;
            return true;
        }
        return false;
    }

    @Override
    // Lo que suma el módulo: el soporte vital de todas las plazas
    protected double getMasaAdicional() {
        return plazas * KG_SOPORTE_VITAL_POR_PLAZA;
    }

    @Override
    // Texto con los datos del módulo
    public String toString() {
        return super.toString() + " [Módulo Habitable - Plazas: " + plazas + ", Efectiva: " + getMasaEfectiva() + " kg]";
    }

}