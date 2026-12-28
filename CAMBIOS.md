## Flota

Estos son los cambios que he hecho en mi módulo respecto a la E1 y el por qué:

**Los datos ya se validan al crear los objetos.** En la E1 se podía crear un cohete con capacidad negativa o una carga sin nombre, porque los constructores no comprobaban nada. Ahora Cohete, CargaUtil y sus subclases lanzan una IllegalArgumentException si algún dato no es válido, así que no puede existir un objeto inválido. 

**Cohete ya no tiene setEstado().** Con ese método público cualquiera podía pasar un cohete de "en mantenimiento" a "asignado" y saltarse las reglas de seguridad. Lo he cambiado por métodos con significado (asignar, liberar, completarMision, enviarAMantenimiento, terminarMantenimiento y retirar), que solo dejan hacer los cambios de estado que tienen sentido y devuelven si lo han conseguido. La decisión de si un cohete queda disponible o retirado al terminar la misión ahora la toma el propio cohete, según sea reutilizable o no.

**Método plantilla en CargaUtil.** Antes cada tipo de carga calculaba por su cuenta la masa efectiva, repitiendo la suma de la masa. Ahora getMasaEfectiva() está en CargaUtil, es final y suma la masa más lo que añade cada carga (getMasaAdicional()), que es lo único que escribe cada subclase: el combustible en el satélite y la sonda, las baterías en el rover y el soporte vital en el módulo habitable. Así la fórmula está escrita una sola vez y nadie puede cambiarla sin querer. 

**Interfaz Identificable.** Es una interfaz sencilla con un método, getCodigo(), para todo lo que se localiza por un código. Está en un paquete aparte, comun, para que la puedan usar los tres módulos. En Flota la implementan Cohete y CargaUtil (por eso getIdentificador() ahora se llama getCodigo()).

**Excepciones propias.** He creado dos, las dos comprobadas porque son situaciones que pueden pasar aunque el código esté bien escrito: ElementoNoEncontradoException, cuando se busca un código que no existe, y CoheteNoDisponibleException, cuando un cohete no está disponible para lo que se pide, por ejemplo al darlo de baja si está asignado a una misión.

**RegistroFlota.** Es la clase que gestiona los cohetes y las cargas: altas, bajas, búsquedas y listados. Los guarda en Map<String, ...> con el código como clave, en lugar de arrays, porque así se localizan directamente por su código. Los listados devuelven una copia, para que desde fuera no se pueda modificar lo que hay guardado. La AgenciaEspacial lo tiene como atributo y lo crea ella misma, y ofrece el alta, la baja, la búsqueda y el listado de cohetes y cargas.

**Javadoc.** Las clases públicas del módulo están documentadas.


## Tripulación


Estos son los cambios que he hecho en mi módulo respecto a la E1 y el por qué:

**Colecciones en lugar de Arrays.** En la primera entrega los atributos de Tripulante: necesidades, incompatibles y preferentes estaban implementados como arrays. En esta entrega están implementados como HashSet. Se eligió HashSet porque añade flexibilidad respecto a arrays y además, comparado con otras soluciones, HashSet no admite elementos repetidos por lo que es una solución óptima.

**Encapsulación** En la entrega 1 se devolvían los objetos array directamente, lo cual violaba las reglas de encapsulación ya que un usuario podría cambiar el contenido del array sin pasar por el setter. Ahora se devuelve una copia con Set.copyOf()

**Validación a la hora de instanciar un Astronauta** En entrega 1 se asignaban los valores por parámetro directamente. En la entrega 2 se implementan métodos de validación y se asignan valores a traves del setter.

**Excepciones propias** Se implementó la excepción comprobada ElementoInvalidoException para manejar situaciones en las que los valores introducidos en los métodos están fuera de rango o no son válidos.

**Interfaz Identificable** He sustituido el método que devolvía el ID de un astronauta por el uso del método getCodigo() de la interfaz común Identificable.

**Registro de Tripulantes** Se creó una clase adicional RegistroTripulantes para satisfacer los requsitos del enunciado en cuanto a la posibilidad de buscar, dar de alta o baja a un tripulante. Además el hecho de encapsular esas operaciones dentro de un objeto de tipo RegistroTripulantes responde a las características del **patrón de diseño Repository**. La principal ventaja sería que AgenciaEspacial es ajena a como se implementan los métodos en RegistroTripulantes. Aporta flexibilidad ya que si en un futuro se decide cambiar LinkedHashMap por HashMap, AgenciaEspacial no se ve afectada por los cambios.

**Comparador tripulante** Se crea la clase ComparadorTripulantes que implementa la interfaz Comparator para satisfacer los requisitos del enunciado en cuanto al mecanismo utilizado para la ordenación de astronautas.Se sobrescribe el método Compare para ajustarnos al requisito de ordenación por apellidos y nombre.

**Refuerzo de casos límite** Por ejemplo me aseguré que un astronauta no se añadiera a sí mismo como incompatible o preferente. O que un preferente fuera añadido como incompatible. 

**Corrección de profesor** Añado los métodos toString() equals() y hashCode() que tenían que haberse implementado en la primera entrega. Se añade nacionalidad en tripulante y entidad en AstronautaInvitado.Además se corrige la implementación del método getExperienciaComputable(). Se Eliminan los comentarios TODO generados por el IDE.


## Común

**Agencia Espacial** Se crea la clase AgenciaEspacial para satisfacer los requisitos del enunciado para la segunda entrega. Además, con esta clase implementamos el **patrón de diseño Façade** por el cual interponemos una clase cuya instanciación de un objeto se puedan utilizar las clases del programa.

**Generador de Informes** Se crea la clase de utilidad GeneradorInformes siguiendo el principio SOLID de responsabilidad única. Esta clase se utiliza unicamente para generar y escribir informes de misiones y astronautas en ficheros. **Patrón de diseño Utility**

**Interfaz Identificable** Es una interfaz sencilla con un método, getCodigo(), para todo lo que se localiza por un código. Está en un paquete aparte, comun, para que la puedan usar los tres módulos


**Excepciones** Se crean dos excepciones propias: ElementoInvalidoException y ElementoNoEncontradoException. Ambas son comporbadas y sirven para controlar eventos en los que un valor intorducido no entra en los criterios de validación (ElementoInvalidoException) y para manejar los diferentes estados en los que no se encuentra una elemento en un método (ElementoNoEncontradoException)

**Demo Consola** Se hicieron cambios en la manera en la que se creaban y utilizaban los astronautas. En la primera entrega, cada vez que se llamaba a listadoAstronautas() se volvían a instanciar los astronautas. En esta entrega se hace uso del RegistroTripulantes para dar de alta a los tripulantes creados para formar las distintas tripulaciones de prueba se reutilizan las referencias a los objetos ya creados con Set.of() evitando la duplicación de instancias.. También se adaptó DemoConsola para que interactuara directamente con AgenciaEspacial. De este modo se implementa el **patrón de diseño Façade**. E



 
  