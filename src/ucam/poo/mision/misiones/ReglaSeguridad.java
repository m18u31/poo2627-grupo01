package ucam.poo.mision.misiones;

/**
 * Reglas de seguridad que una misión debe cumplir para pasar a lista y para lanzarse.
 */
public enum ReglaSeguridad {
	MASA,
	AFORO,
	COMANDANTE_PILOTO,
	INCOMPATIBLES,
	COHETE,
	MEDICO // Regla adicional de la variante A
}