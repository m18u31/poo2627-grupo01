package ucam.poo.mision.flota;

import java.util.Objects;
import ucam.poo.mision.comun.Identificable;

/**
 * Cohete de la agencia. Guarda su capacidad, sus plazas y su estado, y solo deja hacer cambios de estado que tengan sentido.
 */
public class Cohete implements Identificable {
	
	// Contador para generar los códigos
	private static int numCodigo = 0;
	
	// Atributos
	private final String codigo;
	private String modelo;
	private double capacidadCargaMaxima;
	private int plazas;
	private boolean reutilizable;
	private EstadoCohete estado;
	
	/**
	 * Crea un cohete disponible con un código automático. Si algún dato no es válido, da un error.
	 *
	 * @param modelo modelo del cohete, no vacío
	 * @param capacidadCargaMaxima capacidad máxima de carga en kg, mayor que 0
	 * @param plazas plazas para la tripulación (0 si no es tripulado)
	 * @param reutilizable true si se puede volver a usar después de una misión
	 */
	public Cohete(String modelo, double capacidadCargaMaxima, int plazas, boolean reutilizable) {
        
		if (!validarTexto(modelo)) {
		    throw new IllegalArgumentException("El modelo no puede estar vacío");
		}
		if (!validarCapacidad(capacidadCargaMaxima)) {
		    throw new IllegalArgumentException("Capacidad no válida: " + capacidadCargaMaxima);
		}
		if (!validarPlazas(plazas)) {
		    throw new IllegalArgumentException("Plazas no válidas: " + plazas);
		}
		
		numCodigo++;
        this.codigo = "COH-" + numCodigo;
        
        this.modelo = modelo;
        this.capacidadCargaMaxima = capacidadCargaMaxima;
        this.plazas = plazas;
        this.reutilizable = reutilizable;
        this.estado = EstadoCohete.DISPONIBLE;	
	}
	

	// Comprobaciones de los datos
	private static boolean validarTexto(String texto) {
        return texto != null && !texto.isBlank();
    }

	private static boolean validarCapacidad(double capacidad) {
        return capacidad > 0 && !Double.isNaN(capacidad) && !Double.isInfinite(capacidad);
    }
	
    private static boolean validarPlazas(int plazas) {
        return plazas >= 0;
    } 
	
    /**
     * Devuelve el código del cohete.
     *
     * @return el código del cohete
     */
    @Override
	public String getCodigo() {
		return codigo;
	}
	
    /**
     * Devuelve el modelo del cohete.
     *
     * @return el modelo del cohete
     */
	public String getModelo() {
		return modelo;
	}

	/**
	 * Cambia el modelo si el nuevo valor es válido.
	 *
	 * @param modelo nuevo modelo, no vacío
	 * @return true si se ha cambiado, false si no era válido
	 */
	public boolean setModelo(String modelo) {
        if (validarTexto(modelo)) {
            this.modelo = modelo;
            return true;
        }
        return false;
    }
	
	/**
	 * Devuelve la capacidad máxima de carga.
	 *
	 * @return la capacidad máxima en kg
	 */
	public double getCapacidadCargaMaxima() {
		return capacidadCargaMaxima;
	}

	/**
	 * Cambia la capacidad máxima de carga si el nuevo valor es válido.
	 *
	 * @param capacidadCargaMaxima nueva capacidad en kg, mayor que 0
	 * @return true si se ha cambiado, false si no era válida
	 */
	public boolean setCapacidadCargaMaxima(double capacidadCargaMaxima) {
        if (validarCapacidad(capacidadCargaMaxima)) {
            this.capacidadCargaMaxima = capacidadCargaMaxima;
            return true;
        }
        return false;
    }

	/**
	 * Devuelve las plazas para la tripulación
	 *
	 * @return las plazas (0 si no es tripulado)
	 */
	public int getPlazas() {
		return plazas;
	}

	/**
	 * Cambia las plazas si el nuevo valor es válido.
	 *
	 * @param plazas nuevo número de plazas, no negativo
	 * @return true si se ha cambiado, false si no era válido
	 */
	public boolean setPlazas(int plazas) {
        if (validarPlazas(plazas)) {
            this.plazas = plazas;
            return true;
        }
        return false;
    }

	/**
	 * Indica si el cohete es reutilizable.
	 *
	 * @return true si es reutilizable
	 */
	public boolean isReutilizable() {
		return reutilizable;
	}
	
	/**
	 * Cambia si el cohete es reutilizable o no.
	 *
	 * @param reutilizable true si pasa a ser reutilizable
	 */
	public void setReutilizable(boolean reutilizable) {
	    this.reutilizable = reutilizable;
	}
	
	/**
	 * Devuelve el estado del cohete.
	 *
	 * @return el estado actual
	 */
	public EstadoCohete getEstado() {
		return estado;
	}

	/**
	 * Pasa el cohete de DISPONIBLE a ASIGNADO
	 *
	 * @return true si se ha asignado, false si no estaba disponible
	 */
	public boolean asignar() {
        if (estado != EstadoCohete.DISPONIBLE) {
            return false;
        }
        estado = EstadoCohete.ASIGNADO;
        return true;
    }

	/**
	 * Pasa el cohete de ASIGNADO a DISPONIBLE (por ejemplo, si se cancela la misión).
	 *
	 * @return true si se ha liberado, false si no estaba asignado
	 */
	public boolean liberar() { 
        if (estado != EstadoCohete.ASIGNADO) {
            return false;
        }
        estado = EstadoCohete.DISPONIBLE;
        return true;
    }

	/**
	 * Cierra la misión del cohete. Si es reutilizable queda DISPONIBLE y si no,
	 * RETIRADO.
	 *
	 * @return true si se ha cerrado, false si no estaba asignado
	 */
	public boolean completarMision() {
        if (estado != EstadoCohete.ASIGNADO) {
            return false;
        }
        estado = reutilizable ? EstadoCohete.DISPONIBLE : EstadoCohete.RETIRADO;
        return true;
    }

	/**
	 * Pasa el cohete de DISPONIBLE a MANTENIMIENTO.
	 *
	 * @return true si se ha enviado, false si no estaba disponible
	 */
	public boolean enviarAMantenimiento() {
        if (estado != EstadoCohete.DISPONIBLE) {
            return false;
        }
        estado = EstadoCohete.MANTENIMIENTO;
        return true;
    }

	/**
	 * Pasa el cohete de MANTENIMIENTO a DISPONIBLE.
	 *
	 * @return true si ha terminado el mantenimiento, false si no estaba en mantenimiento
	 */
	public boolean terminarMantenimiento() {
        if (estado != EstadoCohete.MANTENIMIENTO) {
            return false;
        }
        estado = EstadoCohete.DISPONIBLE;
        return true;
    }

	/**
	 * Retira el cohete, siempre que no esté asignado a una misión.
	 *
	 * @return true si se ha retirado, false si estaba asignado o ya estaba retirado
	 */
	public boolean retirar() {
        if (estado == EstadoCohete.ASIGNADO || estado == EstadoCohete.RETIRADO) {
            return false;
        }
        estado = EstadoCohete.RETIRADO;
        return true;
    }

	@Override
	/**
	 * Dos cohetes son iguales si tienen el mismo código.
	 *
	 * @param o objeto con el que se compara
	 * @return true si son el mismo cohete
	 */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cohete cohete = (Cohete) o;
        return Objects.equals(codigo, cohete.codigo);
    }

    @Override
    /**
     * Calcula un número a partir del código del cohete.
     *
     * @return el número calculado
     */
    public int hashCode() {
        return Objects.hash(codigo);
    }

	@Override
	/**
	 * Devuelve un texto con los datos del cohete.
	 *
	 * @return el texto con el código, modelo, estado, capacidad y plazas
	 */
	public String toString() {
		return "Cohete [" + codigo + "-" + modelo + "] Estado: " + estado + ", Capacidad: " + capacidadCargaMaxima + " Kg, Plazas: " + plazas;	
		}
	

}