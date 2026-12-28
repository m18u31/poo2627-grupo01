package ucam.poo.mision.misiones;

/**
 * Reglas de seguridad que una misión debe cumplir para pasar a lista y para lanzarse.
 */
public enum ReglaSeguridad {
	/** Exceso de peso */
	MASA,
	/** Exceso de aforo */
	AFORO,
	/** Falta comandante o piloto */
	COMANDANTE_PILOTO,
	/** Astronautas incompatibles */
	INCOMPATIBLES,
	/** Disponibilidad cohete */
	COHETE,
	/** Falta medico */
	MEDICO // Regla adicional de la variante A
}