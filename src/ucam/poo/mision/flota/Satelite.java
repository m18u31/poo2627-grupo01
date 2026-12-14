package ucam.poo.mision.flota;

//Satélite: masa efectiva = masa + combustible de maniobra
public class Satelite extends CargaUtil {
	
	// Atributo
	private double combustibleManiobra;

	// Crea el satélite, lanza IllegalArgumentException si algún dato no es válido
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

    // Getter y setter del combustible
    public double getCombustibleManiobra() {
        return combustibleManiobra;
    }

    public boolean setCombustibleManiobra(double combustibleManiobra) {
        if (validarCombustible(combustibleManiobra)) {
            this.combustibleManiobra = combustibleManiobra;
            return true;
        }
        return false;
    }

    @Override
    // Lo que suma el satélite: el combustible de maniobra
    protected double getMasaAdicional() {
        return combustibleManiobra;
    }

    @Override
    // Texto con los datos del satélite
    public String toString() {
        return super.toString() + " [Satélite - Combustible de maniobra: " + combustibleManiobra + " kg, Masa efectiva: " + getMasaEfectiva() + " kg]";
    }

}