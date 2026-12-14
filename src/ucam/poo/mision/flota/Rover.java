package ucam.poo.mision.flota;

//Rover (variante A): masa efectiva = masa + baterías
public class Rover extends CargaUtil {
	// Atributo
	private double baterias;

	// Crea el rover, lanza IllegalArgumentException si algún dato no es válido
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

    // Getter y setter de las baterías
    public double getBaterias() {
        return baterias;
    }

    public boolean setBaterias(double baterias) {
        if (validarBaterias(baterias)) {
            this.baterias = baterias;
            return true;
        }
        return false;
    }

    @Override
    // Lo que suma el rover: las baterías
    protected double getMasaAdicional() {
        return baterias;
    }

    @Override
    // Texto con los datos del rover
    public String toString() {
        return super.toString() + " [Rover - Baterías: " + baterias + " kg, Efectiva: " + getMasaEfectiva() + " kg]";
    }
}