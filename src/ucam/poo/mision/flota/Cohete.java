package ucam.poo.mision.flota;

import java.util.Objects;
import ucam.poo.mision.comun.Identificable;

//Cohete de la agencia, guarda su capacidad, plazas y estado y solo permite cambios de estado válidos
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
	
	// Crea un cohete DISPONIBLE con código automático, lanza IllegalArgumentException si algún dato no es válido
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
	
    // Getters y setters
    @Override
	public String getCodigo() {
		return codigo;
	}
	
	public String getModelo() {
		return modelo;
	}

	public boolean setModelo(String modelo) {
        if (validarTexto(modelo)) {
            this.modelo = modelo;
            return true;
        }
        return false;
    }
	
	public double getCapacidadCargaMaxima() {
		return capacidadCargaMaxima;
	}

	public boolean setCapacidadCargaMaxima(double capacidadCargaMaxima) {
        if (validarCapacidad(capacidadCargaMaxima)) {
            this.capacidadCargaMaxima = capacidadCargaMaxima;
            return true;
        }
        return false;
    }
	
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
	
	public boolean isReutilizable() {
		return reutilizable;
	}
	
	public void setReutilizable(boolean reutilizable) {
	    this.reutilizable = reutilizable;
	}
	
	public EstadoCohete getEstado() {
		return estado;
	}

	// Pasa de DISPONIBLE a ASIGNADO
	public boolean asignar() {
        if (estado != EstadoCohete.DISPONIBLE) {
            return false;
        }
        estado = EstadoCohete.ASIGNADO;
        return true;
    }

	// Pasa de ASIGNADO a DISPONIBLE (misión cancelada)
	public boolean liberar() { 
        if (estado != EstadoCohete.ASIGNADO) {
            return false;
        }
        estado = EstadoCohete.DISPONIBLE;
        return true;
    }

	// Cierra la misión: DISPONIBLE si es reutilizable, RETIRADO si no
	public boolean completarMision() {
        if (estado != EstadoCohete.ASIGNADO) {
            return false;
        }
        estado = reutilizable ? EstadoCohete.DISPONIBLE : EstadoCohete.RETIRADO;
        return true;
    }

	// Pasa de DISPONIBLE a MANTENIMIENTO
	public boolean enviarAMantenimiento() {
        if (estado != EstadoCohete.DISPONIBLE) {
            return false;
        }
        estado = EstadoCohete.MANTENIMIENTO;
        return true;
    }

	// Pasa de MANTENIMIENTO a DISPONIBLE
	public boolean terminarMantenimiento() {
        if (estado != EstadoCohete.MANTENIMIENTO) {
            return false;
        }
        estado = EstadoCohete.DISPONIBLE;
        return true;
    }

	// Retira el cohete si no está asignado a una misión
	public boolean retirar() {
        if (estado == EstadoCohete.ASIGNADO || estado == EstadoCohete.RETIRADO) {
            return false;
        }
        estado = EstadoCohete.RETIRADO;
        return true;
    }

	@Override
	// Dos cohetes son iguales si tienen el mismo código
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cohete cohete = (Cohete) o;
        return Objects.equals(codigo, cohete.codigo);
    }

    @Override
    // Código hash a partir del código
    public int hashCode() {
        return Objects.hash(codigo);
    }

	@Override
	// Texto con los datos del cohete
	public String toString() {
		return "Cohete [" + codigo + "-" + modelo + "] Estado: " + estado + ", Capacidad: " + capacidadCargaMaxima + " Kg, Plazas: " + plazas;	
		}
	

}