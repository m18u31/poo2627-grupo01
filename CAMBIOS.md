## Flota

Estos son los cambios que he hecho en mi módulo respecto a la E1 y el por qué:

**Los datos ya se validan al crear los objetos.** En la E1 se podía crear un cohete con capacidad negativa o una carga sin nombre, porque los constructores no comprobaban nada. Ahora Cohete, CargaUtil y sus subclases lanzan una IllegalArgumentException si algún dato no es válido, así que no puede existir un objeto inválido. 

**Cohete ya no tiene setEstado().** Con ese método público cualquiera podía pasar un cohete de "en mantenimiento" a "asignado" y saltarse las reglas de seguridad. Lo he cambiado por métodos con significado (asignar, liberar, completarMision, enviarAMantenimiento, terminarMantenimiento y retirar), que solo dejan hacer los cambios de estado que tienen sentido y devuelven si lo han conseguido. La decisión de si un cohete queda disponible o retirado al terminar la misión ahora la toma el propio cohete, según sea reutilizable o no.

**Método plantilla en CargaUtil.** Antes cada tipo de carga calculaba por su cuenta la masa efectiva, repitiendo la suma de la masa. Ahora getMasaEfectiva() está en CargaUtil, es final y suma la masa más lo que añade cada carga (getMasaAdicional()), que es lo único que escribe cada subclase: el combustible en el satélite y la sonda, las baterías en el rover y el soporte vital en el módulo habitable. Así la fórmula está escrita una sola vez y nadie puede cambiarla sin querer. 

**Interfaz Identificable.** Es una interfaz sencilla con un método, getCodigo(), para todo lo que se localiza por un código. Está en un paquete aparte, comun, para que la puedan usar los tres módulos. En Flota la implementan Cohete y CargaUtil (por eso getIdentificador() ahora se llama getCodigo()).

**Excepciones propias.** He creado dos, las dos comprobadas porque son situaciones que pueden pasar aunque el código esté bien escrito: ElementoNoEncontradoException, cuando se busca un código que no existe, y CoheteNoDisponibleException, cuando un cohete no está disponible para lo que se pide, por ejemplo al darlo de baja si está asignado a una misión.

**RegistroFlota.** Es la clase que gestiona los cohetes y las cargas: altas, bajas, búsquedas y listados. Los guarda en Map<String, ...> con el código como clave, en lugar de arrays, porque así se localizan directamente por su código. Los listados devuelven una copia, para que desde fuera no se pueda modificar lo que hay guardado. La AgenciaEspacial lo tiene como atributo y lo crea ella misma, y ofrece el alta, la baja, la búsqueda y el listado de cohetes y cargas.

**Javadoc.** Las clases públicas del módulo están documentadas.
