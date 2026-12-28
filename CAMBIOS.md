## Flota

Estos son los cambios que he hecho en mi módulo respecto a la E1 y el por qué:

**Los datos ya se validan al crear los objetos.** En la E1 se podía crear un cohete con capacidad negativa o una carga sin nombre, porque los constructores no comprobaban nada. Ahora Cohete, CargaUtil y sus subclases lanzan una IllegalArgumentException si algún dato no es válido, así que no puede existir un objeto inválido. 

**Cohete ya no tiene setEstado().** Con ese método público cualquiera podía pasar un cohete de "en mantenimiento" a "asignado" y saltarse las reglas de seguridad. Lo he cambiado por métodos con significado (asignar, liberar, completarMision, enviarAMantenimiento, terminarMantenimiento y retirar), que solo dejan hacer los cambios de estado que tienen sentido y devuelven si lo han conseguido. La decisión de si un cohete queda disponible o retirado al terminar la misión ahora la toma el propio cohete, según sea reutilizable o no.

**Método plantilla en CargaUtil.** Antes cada tipo de carga calculaba por su cuenta la masa efectiva, repitiendo la suma de la masa. Ahora getMasaEfectiva() está en CargaUtil, es final y suma la masa más lo que añade cada carga (getMasaAdicional()), que es lo único que escribe cada subclase: el combustible en el satélite y la sonda, las baterías en el rover y el soporte vital en el módulo habitable. Así la fórmula está escrita una sola vez y nadie puede cambiarla sin querer. 

**Interfaz Identificable.** Es una interfaz sencilla con un método, getCodigo(), para todo lo que se localiza por un código. Está en un paquete aparte, comun, para que la puedan usar los tres módulos. En Flota la implementan Cohete y CargaUtil (por eso getIdentificador() ahora se llama getCodigo()).

**Excepciones propias.** He creado dos, las dos comprobadas porque son situaciones que pueden pasar aunque el código esté bien escrito: ElementoNoEncontradoException, cuando se busca un código que no existe, y CoheteNoDisponibleException, cuando un cohete no está disponible para lo que se pide, por ejemplo al darlo de baja si está asignado a una misión.

**RegistroFlota.** Es la clase que gestiona los cohetes y las cargas: altas, bajas, búsquedas y listados. Los guarda en Map<String, ...> con el código como clave, en lugar de arrays, porque así se localizan directamente por su código. Los listados devuelven una copia, para que desde fuera no se pueda modificar lo que hay guardado. La AgenciaEspacial lo tiene como atributo y lo crea ella misma, y ofrece el alta, la baja, la búsqueda y el listado de cohetes y cargas. Al igual que RegistroFlota y RegistroTripulantes, sigue el patrón Repository.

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

**Javadoc.** Las clases públicas del módulo están documentadas.


## Misiones

Estos son los cambios que he hecho en mi módulo respecto a la E1 y el por qué:

**La masa total usa la masa efectiva y se calcula en el momento.** En la E1 la masa total sumaba la masa de las cargas en lugar de su masa efectiva, se calculaba una sola vez al crear la misión y se guardaba en un atributo. De esta manera, no se actualizaba al cambiar la tripulación o las cargas. Ahora, calcularMasaTotal() suma getMasaEfectiva() de cada carga (más 120 kg por astronauta en Tripulada) y getMasaTotal() la calcula cada vez que se consulta. He eliminado el atributo masaTotal y el método setMasaTotal() que además permitía poner una masa cualquiera desde fuera y saltarse la regla 1.

**Nadie puede saltarse las reglas desde fuera.** En la E1 setEstado() era público y misionLista() recibía un boolean, de esta forma se podía poner una misión en lista o lanzada sin comprobar nada. Ahora el estado solo cambia dentro de los métodos misionLista, misionLanzada, misionCompletada y misionCancelada. Y misionLista() comprueba las reglas por sí misma. Las reglas se comprueban también antes del lanzamiento, por si algo ha cambiado entre medias. El código de la misión es final y ya no tiene setter.

**Los datos solo se modifican durante la planificación.** Todos los setters y asignarTripulacion() llaman a comprobarPlanificada(). Si la misión ya está lista, lanzada, completada o cancelada, lanzan una OperacionNoPermitidaException. Así no se puede cambiar la tripulación o el cohete de una misión que ya ha pasado las reglas.

**Los constructores validan los datos.** En la E1 se podía crear una misión sin nombre o sin cohete. Ahora el constructor usa los setters y, si algún dato no es válido, lanza una IllegalArgumentException, por lo tanto no puede existir una misión inválida. El código se asigna al final para no gastar un número si la creación falla.

**Colecciones en lugar de arrays.** Las cargas son un Set<CargaUtil> y la tripulación un Set<Tripulante> porque una misión no puede llevar dos veces la misma carga ni al mismo astronauta, y el Set lo impide usando el equals() y el hashCode() por código de esas clases. Los getters devuelven una copia, para que nadie pueda modificar la misión desde fuera sin pasar por sus métodos. Así se corrige que los getters de la E1 devolvieran los arrays internos.

**Bitácora como clase propia (composición).** La bitácora es ahora la clase Bitacora, que guarda sus entradas en una List<String>. La crea la misión al construirse, es final y no se comparte con ningún otro objeto, por lo que es una composición. Cada entrada se guarda con su fecha automáticamente y desde fuera solo se puede obtener una copia. Al ser una lista ya no tiene un tamaño fijo, así que desaparece el problema del límite de 100 entradas del array de la E1.

**Excepciones propias.** He creado dos:
- ReglaSeguridadException es comprobada porque incumplir una regla es una situación normal aunque el programa esté bien escrito y quien llama debe tratarla. Indica qué regla se ha incumplido mediante el enum ReglaSeguridad y explica el motivo en el mensaje.
- OperacionNoPermitidaException no es comprobada porque indica un uso incorrecto que se puede evitar consultando antes el estado. Por ejemplo, lanzar una misión que no está lista o modificar una que ya no está planificada.

**Reglas de seguridad no devuelven boolean.** Las reglas de seguridad ya no devuelven boolean, cada una lanza la excepción con su motivo. Antes de relanzarla, misionLista() y misionLanzada() anotan el rechazo en la bitácora.

**Reglas de seguridad no accesibles desde fuera.** En la E1 los métodos de las reglas (seguridadMasas(), seguridadAforo(), seguridadTotal()...) eran públicos. Ahora los de cada regla son privados y seguridadTotal() es protegido para que las reglas solo se ejecuten desde misionLista() y misionLanzada() (sonn las que deciden qué hacer si se incumplen).

**Regla 5: cuándo se reserva el cohete.** Durante la planificación el cohete es solo una propuesta y queda reservado al pasar la misión a lista. Así, varias misiones pueden planificarse con el mismo cohete, pero solo una puede llegar a lista y la regla 5 se comprueba en ese momento y antes del lanzamiento. Para cambiar el estado del cohete, Mision usa los métodos asignar(), liberar() y completarMision() de Cohete en lugar del antiguo setEstado(). Al cancelar una misión lista, el cohete se libera.

**equals, hashCode y toString.** Se redefinen en Mision. Dos misiones son iguales si son de la misma clase y tienen el mismo código. Tripulada y NoTripulada amplían el toString() de Mision con su tripulación y su centro de control.

**Interfaz Identificable.** Mision implementa la interfaz común Identificable para que la agencia pueda tratarla igual que a cohetes, cargas y astronautas.

**RegistroMisiones.** Es la clase que gestiona las misiones (alta, baja, búsqueda por código y listados). Las guarda en un LinkedHashMap<String, Mision> con el código como clave porque así se localizan directamente y además se conserva el orden de alta. No se puede dar de baja una misión lista (tiene el cohete reservado y primero hay que cancelarla) ni una lanzada. listarPorEstados() devuelve las misiones planificadas y listas para el informe. Al igual que RegistroFlota y RegistroTripulantes, sigue el patrón Repository.

**Consulta de la tripulación.** He añadido getTripulacion() en Tripulada (que devuelve una copia) porque el informe necesita la tripulación.

**Javadoc.** Las clases públicas del módulo están documentadas.


## Común

**Agencia Espacial** Se crea la clase AgenciaEspacial para satisfacer los requisitos del enunciado para la segunda entrega. Además, con esta clase implementamos el **patrón de diseño Facade** por el cual interponemos una clase cuya instanciación de un objeto se puedan utilizar las clases del programa.

**Generador de Informes** Se crea la clase de utilidad GeneradorInformes siguiendo el principio SOLID de responsabilidad única. Esta clase se utiliza unicamente para generar y escribir informes de misiones y astronautas en ficheros. **Patrón de diseño Utility**

**Interfaz Identificable** Es una interfaz sencilla con un método, getCodigo(), para todo lo que se localiza por un código. Está en el paquete comun para que la puedan usar los tres módulos. Además, se usa como tipo en AgenciaEspacial.listarTodos() ya que devuelve una List<Identificable> con todos los elementos de la agencia. DemoConsola los recorre con el mismo código sin saber de qué clase es cada uno.

**Excepciones** Se crean dos excepciones propias: ElementoInvalidoException y ElementoNoEncontradoException. Ambas son comporbadas y sirven para controlar eventos en los que un valor intorducido no entra en los criterios de validación (ElementoInvalidoException) y para manejar los diferentes estados en los que no se encuentra una elemento en un método (ElementoNoEncontradoException)

**Demo Consola** Se hicieron cambios en la manera en la que se creaban y utilizaban los astronautas. En la primera entrega, cada vez que se llamaba a listadoAstronautas() se volvían a instanciar los astronautas. En esta entrega, cada cohete, carga y astronauta se crea una sola vez y se da de alta en la agencia. Para formar las distintas tripulaciones y lotes de cargas de prueba, se reutilizan las referencias a los objetos ya creados con Set.of(), evitando la duplicación de instancias. También se adaptó DemoConsola para que interactuara directamente con AgenciaEspacial. De este modo se implementa el **patrón de diseño Facade**.

**Colecciones.** En la aplicación se usan las tres colecciones por distintos motivos.

**Generador de Informes.** Se crea la clase GeneradorInformes para generar y escribir en ficheros los dos informes del enunciado (informe_astronautas.txt e informe_misiones.txt).

**Patrones de diseño.** Se aplican cuatro patrones:
- Facade, en AgenciaEspacial.
- Template, en CargaUtil.
- Repository, en RegistroFlota, RegistroTripulantes y RegistroMisiones.
- Utility, en GeneradorInformes.

**Javadoc.** Las clases públicas de comun y app están documentadas.
