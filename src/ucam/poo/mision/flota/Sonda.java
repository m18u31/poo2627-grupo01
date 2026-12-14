package ucam.poo.mision.flota;

//Sonda con destino: masa efectiva = masa + combustible de trayectoria
public class Sonda extends CargaUtil {
	
	// Atributos
	private double combustibleTrayectoria;
    private String destino;

    // Crea la sonda; lanza IllegalArgumentException si algún dato no es válido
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

    // Getters y setters
    public double getCombustibleTrayectoria() {
        return combustibleTrayectoria;
    }

    public boolean setCombustibleTrayectoria(double combustibleTrayectoria) {
        if (validarCombustible(combustibleTrayectoria)) {
            this.combustibleTrayectoria = combustibleTrayectoria;
            return true;
        }
        return false;
    }

    public String getDestino() {
        return destino;
    }

    public boolean setDestino(String destino) {
        if (validarTexto(destino)) {
            this.destino = destino;
            return true;
        }
        return false;
    }

    @Override
    // Lo que suma la sonda: el combustible de trayectoria
    protected double getMasaAdicional() {
        return combustibleTrayectoria;
    }

    @Override
    // Texto con los datos de la sonda
    public String toString() {
        return super.toString() + " [Sonda - Destino: " + destino + ", Combustible: " + combustibleTrayectoria + " kg, Efectiva: " + getMasaEfectiva() + " kg]";
    }

}