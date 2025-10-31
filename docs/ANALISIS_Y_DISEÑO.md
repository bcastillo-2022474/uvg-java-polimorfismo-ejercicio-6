# Análisis y Diseño del Sistema de Gestión de Dispositivos Agro-Tecnológicos

## Requisitos Funcionales

1. **Catálogo Unificado**: El sistema debe mantener una lista polimórfica única que almacene todos los dispositivos sin importar su tipo o capacidades
2. **Inicialización Automática**: Debe cargar al inicio un catálogo con al menos 10 dispositivos de naturaleza diversa
3. **Consulta de Dispositivos**: Debe permitir listar todos los dispositivos registrados con sus características principales
4. **Búsqueda por ID**: Debe localizar dispositivos específicos mediante identificador único
5. **Búsqueda por Nombre**: Debe realizar búsquedas flexibles por nombre (coincidencia parcial)
6. **Ordenamiento**: Debe ordenar el catálogo por consumo eléctrico para planificación energética
7. **Visualización Detallada**: Debe mostrar información completa de dispositivos incluyendo sus capacidades
8. **Contratos Estandarizados**: Debe implementar tres interfaces (Medible, Accionable, Registrable) para estandarizar operaciones
9. **Extensibilidad**: Debe permitir agregar nuevos dispositivos sin modificar código de orquestación
10. **Adaptabilidad**: El sistema debe funcionar correctamente incluso si un dispositivo no soporta ciertas capacidades

## Clases Identificadas

### Interfaz Medible
**Propósito**: Define el contrato para dispositivos que pueden realizar mediciones y reportar datos.

**Métodos**:\
- `medir()`: Realiza una medición y retorna descripción del resultado\
- `getTipoMedicion()`: Obtiene el tipo de medición que realiza el dispositivo\
- `getUltimaMedicion()`: Retorna el valor numérico de la última medición

**Implementadores**: SensorBase y todas sus subclases, ActuadorRiego, EstacionAvanzada

### Interfaz Accionable
**Propósito**: Define el contrato para dispositivos que pueden ejecutar acciones físicas.

**Métodos**:\
- `ejecutarAccion()`: Activa la acción principal del dispositivo\
- `detenerAccion()`: Detiene la acción en curso\
- `estaActivo()`: Verifica si el dispositivo está ejecutando una acción

**Implementadores**: ActuadorBase y todas sus subclases, EstacionAvanzada

### Interfaz Registrable
**Propósito**: Define el contrato para dispositivos que pueden almacenar históricos de datos.

**Métodos**:\
- `registrar()`: Almacena un nuevo dato o evento en el historial\
- `obtenerHistorial()`: Retorna lista completa de registros almacenados\
- `limpiarHistorial()`: Elimina todos los registros del historial\
- `getCantidadRegistros()`: Obtiene el número total de registros almacenados

**Implementadores**: EstacionMeteorologica, Dron, CamaraMultiespectral, EstacionAvanzada

### Clase Abstracta Dispositivo (Modelo)
**Propósito**: Clase base que representa cualquier dispositivo del sistema y define atributos comunes.

**Atributos**:\
- `id`: Identificador único del dispositivo en el sistema\
- `nombre`: Nombre comercial o descriptivo del dispositivo\
- `fabricante`: Compañía fabricante del equipo\
- `consumoElectrico`: Consumo eléctrico en watts para planificación energética\
- `ubicacion`: Ubicación física del dispositivo en la cooperativa

**Métodos**:\
- Constructor: Inicializar dispositivo con todos los atributos básicos\
- `getters/setters`: Proporcionar acceso controlado a todos los atributos\
- `getTipo()`: Método abstracto que retorna el tipo específico de dispositivo\
- `compareTo()`: Implementa comparación por consumo eléctrico para ordenamiento\
- `toString()`: Genera representación textual con información principal\
- `equals()`: Compara dispositivos por ID para evitar duplicados\
- `hashCode()`: Genera código hash basado en ID para colecciones

**Implementa**: Comparable<Dispositivo>

### Clase Abstracta SensorBase (Modelo)
**Propósito**: Clase base para todos los sensores que realizan mediciones.

**Atributos**:\
- `tipoMedicion`: Descripción del tipo de medición realizada\
- `ultimaMedicion`: Valor numérico de la última medición realizada\
- `unidadMedida`: Unidad de medida utilizada (°C, pH, %, etc.)

**Métodos**:\
- Constructor: Inicializar sensor con tipo de medición y unidad\
- `medir()`: Ejecuta medición, actualiza valor y retorna descripción\
- `realizarMedicion()`: Método abstracto que implementa lógica específica de medición\
- `getTipoMedicion()`: Retorna el tipo de medición del sensor\
- `getUltimaMedicion()`: Retorna valor numérico de última medición

**Hereda de**: Dispositivo
**Implementa**: Medible

### Clase Abstracta ActuadorBase (Modelo)
**Propósito**: Clase base para todos los actuadores que ejecutan acciones físicas.

**Atributos**:\
- `activo`: Estado booleano que indica si está ejecutando acción\
- `tipoAccion`: Descripción del tipo de acción que realiza

**Métodos**:\
- Constructor: Inicializar actuador con tipo de acción e estado inactivo\
- `ejecutarAccion()`: Activa el dispositivo y ejecuta su acción principal\
- `detenerAccion()`: Detiene la acción en curso y marca como inactivo\
- `estaActivo()`: Retorna estado actual del actuador\
- `realizarAccion()`: Método abstracto que implementa lógica específica de acción

**Hereda de**: Dispositivo
**Implementa**: Accionable

### Clase SensorSuelo (Modelo)
**Propósito**: Sensor especializado en medición de pH del suelo.

**Atributos adicionales**:\
- `profundidad`: Profundidad en centímetros a la que toma la muestra

**Métodos**:\
- Constructor: Inicializar con profundidad específica de medición\
- `realizarMedicion()`: Simula medición de pH en rango 5.5-8.5\
- `getTipo()`: Retorna "Sensor de Suelo"

**Hereda de**: SensorBase

### Clase SensorHumedad (Modelo)
**Propósito**: Sensor especializado en medición de humedad del suelo.

**Atributos adicionales**:\
- `tipoCultivar`: Tipo de cultivo asociado al sensor

**Métodos**:\
- Constructor: Inicializar con tipo de cultivar monitoreado\
- `realizarMedicion()`: Simula medición de humedad en rango 20-80%\
- `getTipo()`: Retorna "Sensor de Humedad"

**Hereda de**: SensorBase

### Clase SensorTemperatura (Modelo)
**Propósito**: Sensor especializado en medición de temperatura ambiental.

**Atributos adicionales**:\
- `rangoMin`: Temperatura mínima del rango de operación\
- `rangoMax`: Temperatura máxima del rango de operación

**Métodos**:\
- Constructor: Inicializar con rango operativo específico\
- `realizarMedicion()`: Simula medición en el rango configurado\
- `getTipo()`: Retorna "Sensor de Temperatura"

**Hereda de**: SensorBase

### Clase ValvulaRiego (Modelo)
**Propósito**: Actuador que controla válvulas para riego por zonas.

**Atributos adicionales**:\
- `caudal`: Caudal de agua en litros por minuto\
- `zonaRiego`: Identificador de la zona que riega

**Métodos**:\
- Constructor: Inicializar con caudal y zona específicos\
- `realizarAccion()`: Abre válvula e inicia flujo de agua\
- `getTipo()`: Retorna "Válvula de Riego"

**Hereda de**: ActuadorBase

### Clase DronPulverizador (Modelo)
**Propósito**: Actuador aéreo especializado en pulverización de cultivos.

**Atributos adicionales**:\
- `capacidadTanque`: Capacidad del tanque en litros\
- `areaPorCarga`: Área que puede cubrir con una carga en hectáreas

**Métodos**:\
- Constructor: Inicializar con capacidad y área de cobertura\
- `realizarAccion()`: Inicia vuelo y pulverización aérea\
- `getTipo()`: Retorna "Dron Pulverizador"

**Hereda de**: ActuadorBase

### Clase EstacionMeteorologica (Modelo)
**Propósito**: Sensor avanzado que mide múltiples variables meteorológicas y registra histórico.

**Atributos adicionales**:\
- `historial`: Lista de registros meteorológicos almacenados\
- `capacidadAlmacenamiento`: Número máximo de registros que puede almacenar

**Métodos**:\
- Constructor: Inicializar con capacidad de almacenamiento\
- `realizarMedicion()`: Mide temperatura, humedad y presión simultáneamente\
- `registrar()`: Almacena medición en historial respetando capacidad máxima\
- `obtenerHistorial()`: Retorna copia del historial completo\
- `limpiarHistorial()`: Elimina todos los registros almacenados\
- `getCantidadRegistros()`: Retorna número de registros actuales\
- `getTipo()`: Retorna "Estación Meteorológica"

**Hereda de**: SensorBase
**Implementa**: Registrable (además de Medible heredada)

### Clase Dron (Modelo)
**Propósito**: Actuador aéreo multifuncional para riego y monitoreo con registro de misiones.

**Atributos adicionales**:\
- `historial`: Lista de misiones y eventos registrados\
- `autonomiaVuelo`: Tiempo de vuelo en minutos antes de recargar\
- `misionActual`: Descripción de la misión en curso

**Métodos**:\
- Constructor: Inicializar con autonomía específica\
- `realizarAccion()`: Inicia vuelo, registra inicio de misión\
- `detenerAccion()`: Aterriza dron, registra fin de misión\
- `registrar()`: Almacena evento en historial de misiones\
- `obtenerHistorial()`: Retorna copia del historial de misiones\
- `limpiarHistorial()`: Elimina todos los registros de misiones\
- `getCantidadRegistros()`: Retorna número de misiones registradas\
- `getTipo()`: Retorna "Dron de Riego"

**Hereda de**: ActuadorBase
**Implementa**: Registrable (además de Accionable heredada)

### Clase CamaraMultiespectral (Modelo)
**Propósito**: Dispositivo de captura de imágenes multiespectrales con almacenamiento.

**Atributos**:\
- `historial`: Lista de imágenes capturadas\
- `resolucion`: Resolución de imagen en megapixeles\
- `numeroCanales`: Número de bandas espectrales que captura

**Métodos**:\
- Constructor: Inicializar con resolución y número de canales\
- `capturarImagen()`: Captura imagen de zona específica\
- `registrar()`: Almacena descripción de imagen capturada\
- `obtenerHistorial()`: Retorna lista de imágenes capturadas\
- `limpiarHistorial()`: Elimina registro de imágenes\
- `getCantidadRegistros()`: Retorna número de imágenes almacenadas\
- `getTipo()`: Retorna "Cámara Multiespectral"

**Hereda de**: Dispositivo
**Implementa**: Registrable

### Clase ActuadorRiego (Modelo)
**Propósito**: Actuador inteligente que riega y mide flujo simultáneamente.

**Atributos adicionales**:\
- `tipoMedicion`: Tipo de medición ("flujo de agua")\
- `ultimaMedicion`: Valor del flujo medido\
- `caudalNominal`: Caudal esperado en operación normal

**Métodos**:\
- Constructor: Inicializar con caudal nominal\
- `realizarAccion()`: Activa riego con caudal especificado\
- `medir()`: Mide flujo real de agua durante riego activo\
- `getTipoMedicion()`: Retorna tipo de medición realizada\
- `getUltimaMedicion()`: Retorna última medición de flujo\
- `getTipo()`: Retorna "Actuador de Riego Inteligente"

**Hereda de**: ActuadorBase
**Implementa**: Medible (además de Accionable heredada)

### Clase EstacionAvanzada (Modelo)
**Propósito**: Sistema completo que integra las tres capacidades: medir, actuar y registrar.

**Atributos adicionales**:\
- `historial`: Lista de eventos y mediciones registradas\
- `activo`: Estado del sistema de control automático\
- `tipoMedicion`: Tipo de análisis realizado\
- `ultimaMedicion`: Valor de última medición realizada

**Métodos**:\
- Constructor: Inicializar sistema completo\
- `medir()`: Realiza análisis integral (temperatura, humedad, luz)\
- `ejecutarAccion()`: Activa sistema de control automático\
- `detenerAccion()`: Desactiva sistema de control\
- `estaActivo()`: Retorna estado del sistema\
- `registrar()`: Almacena evento o medición en historial\
- `obtenerHistorial()`: Retorna historial completo\
- `limpiarHistorial()`: Elimina todos los registros\
- `getCantidadRegistros()`: Retorna número de eventos registrados\
- `getTipo()`: Retorna "Estación Avanzada de Control"

**Hereda de**: Dispositivo
**Implementa**: Medible, Accionable, Registrable (las tres interfaces)

### Clase CatalogoDispositivos (Modelo)
**Propósito**: Gestiona la lista polimórfica única de todos los dispositivos del sistema.

**Atributos**:\
- `dispositivos`: Lista polimórfica ArrayList<Dispositivo> que almacena todos los equipos

**Métodos**:\
- Constructor: Inicializar lista vacía de dispositivos\
- `init()`: Carga inicial con 12 dispositivos predefinidos de tipos diversos\
- `agregarDispositivo()`: Añade nuevo dispositivo a la lista polimórfica\
- `getDispositivos()`: Retorna copia de la lista completa para consultas\
- `buscarPorId()`: Localiza dispositivo específico mediante identificador único\
- `buscarPorNombre()`: Busca dispositivos por coincidencia parcial de nombre\
- `ordenarPorConsumoElectrico()`: Ordena lista usando Comparable (ascendente)\
- `getCantidadDispositivos()`: Retorna número total de dispositivos registrados

### Clase SistemaController (Controlador)
**Propósito**: Coordina operaciones entre el modelo y la vista, implementa lógica de negocio.

**Atributos**:\
- `catalogo`: Instancia de CatalogoDispositivos para gestionar los equipos

**Métodos**:\
- Constructor: Crea instancia del catálogo\
- `inicializarSistema()`: Ejecuta carga inicial del catálogo con dispositivos\
- `listarTodosLosDispositivos()`: Obtiene lista completa para visualización\
- `buscarDispositivo()`: Localiza dispositivo por ID usando el catálogo\
- `buscarDispositivosPorNombre()`: Realiza búsqueda flexible por nombre\
- `obtenerDispositivosOrdenadosPorConsumo()`: Ordena y retorna lista por consumo\
- `obtenerDetalles()`: Genera descripción completa con capacidades del dispositivo\
- `obtenerCapacidades()`: Analiza interfaces implementadas y genera reporte de capacidades\
- `ejecutarMedicion()`: Ejecuta medición si dispositivo implementa Medible\
- `ejecutarAccion()`: Ejecuta acción si dispositivo implementa Accionable\
- `detenerAccion()`: Detiene acción si dispositivo implementa Accionable\
- `obtenerHistorial()`: Obtiene historial si dispositivo implementa Registrable\
- `getCantidadDispositivos()`: Obtiene cantidad total de dispositivos

### Clase ConsolaView (Vista)
**Propósito**: Proporciona interfaz de línea de comandos para interactuar con el sistema.

**Atributos**:\
- `scanner`: Objeto Scanner para captura de entrada del usuario

**Métodos**:\
- Constructor: Inicializa scanner para lectura de entrada\
- `mostrarBienvenida()`: Presenta pantalla inicial del sistema\
- `mostrarMenuPrincipal()`: Despliega opciones del menú y captura selección\
- `mostrarListaDispositivos()`: Formatea y muestra lista de dispositivos\
- `leerId()`: Solicita y captura ID de dispositivo del usuario\
- `leerNombre()`: Solicita y captura nombre o parte de nombre\
- `mostrarDispositivo()`: Muestra información de un dispositivo específico\
- `mostrarDetallesCompletos()`: Presenta información detallada formateada\
- `mostrarMensaje()`: Muestra mensaje informativo general\
- `mostrarError()`: Muestra mensaje de error con formato especial\
- `mostrarExito()`: Muestra mensaje de éxito con formato especial\
- `pausar()`: Espera entrada del usuario para continuar\
- `limpiarPantalla()`: Limpia pantalla de consola\
- `cerrarScanner()`: Libera recursos del scanner al finalizar\
- `mostrarDespedida()`: Muestra mensaje de cierre del sistema

### Clase Principal (Vista - Driver Program)
**Propósito**: Programa principal que orquesta el sistema usando patrón MVC.

**Atributos**:\
- `controller`: Instancia del controlador para lógica de negocio\
- `view`: Instancia de la vista para interacción con usuario\
- `ejecutando`: Bandera booleana para control del bucle principal

**Métodos**:\
- `main()`: Punto de entrada del programa, crea instancia e inicia\
- Constructor: Inicializa controlador, vista y bandera de ejecución\
- `iniciar()`: Muestra bienvenida, inicializa sistema y ejecuta menú principal\
- `ejecutarMenuPrincipal()`: Bucle principal con bandera booleana (sin while true)\
- `listarTodosLosDispositivos()`: Obtiene lista del controlador y la muestra\
- `buscarPorId()`: Captura ID, busca y muestra resultado\
- `buscarPorNombre()`: Captura nombre, busca y muestra resultados\
- `ordenarPorConsumo()`: Ordena catálogo y muestra lista ordenada\
- `verDetallesCompletos()`: Captura ID y muestra detalles completos con capacidades

## Patrón MVC Aplicado
\
- **Modelo**: Clases Dispositivo (abstracta), SensorBase, ActuadorBase, y todas las clases concretas de dispositivos (SensorSuelo, ValvulaRiego, Dron, etc.), más CatalogoDispositivos. Interfaces Medible, Accionable, Registrable\
- **Vista**: Clase ConsolaView (interacción con usuario, único lugar con System.out.println)\
- **Controlador**: Clase SistemaController (lógica de negocio, coordinación entre modelo y vista)\
- **Driver**: Clase Principal (orquesta el sistema, también puede mostrar mensajes al usuario)

## Uso de Polimorfismo

El sistema implementa polimorfismo en múltiples niveles:

### Polimorfismo por Herencia\
- **Lista polimórfica única**: `ArrayList<Dispositivo>` almacena todos los tipos de dispositivos\
	- **Llamadas polimórficas**: Métodos como `getTipo()`, `toString()` se comportan según la clase concreta\
- **Comparable**: `compareTo()` permite ordenamiento uniforme de dispositivos heterogéneos

### Polimorfismo por Interfaces\
- **Capacidades opcionales**: Dispositivos implementan interfaces según sus capacidades\
- **Casting seguro**: Uso de `instanceof` para verificar capacidades antes de casting\
- **Flexibilidad**: Un dispositivo puede implementar 0, 1, 2 o las 3 interfaces

Ejemplo de uso polimórfico en el controlador:
```java
// Polimorfismo por herencia - lista única
List<Dispositivo> dispositivos = catalogo.getDispositivos();

// Polimorfismo por interfaz - casting según capacidad
if (dispositivo instanceof Medible) {
    Medible medible = (Medible) dispositivo;
    return medible.medir();
}
```

## Uso de Herencia

El sistema utiliza herencia multinivel para maximizar reutilización:

### Jerarquía de Tres Niveles
1. **Nivel 1**: `Dispositivo` (clase abstracta base con atributos comunes)
2. **Nivel 2**: `SensorBase` y `ActuadorBase` (clases abstractas especializadas)
3. **Nivel 3**: Clases concretas (SensorSuelo, ValvulaRiego, etc.)

### Ventajas de la Jerarquía\
- **Reutilización**: Atributos comunes definidos una sola vez en Dispositivo\
- **Especialización**: SensorBase agrupa lógica común de sensores\
- **Extensibilidad**: Agregar nuevo sensor solo requiere extender SensorBase\
- **Mantenimiento**: Cambios en clase base se propagan automáticamente

## Uso de Interfaces

El sistema define tres interfaces que representan capacidades opcionales:

### Segregación de Interfaces\
- **Medible**: Solo para dispositivos que miden\
- **Accionable**: Solo para dispositivos que actúan\
- **Registrable**: Solo para dispositivos que almacenan datos

### Flexibilidad
Un dispositivo puede implementar:\
- **Ninguna interfaz**: CamaraMultiespectral (solo Registrable en realidad)\
- **Una interfaz**: SensorSuelo (solo Medible)\
- **Dos interfaces**: EstacionMeteorologica (Medible + Registrable)\
- **Tres interfaces**: EstacionAvanzada (Medible + Accionable + Registrable)

## Implementación de Comparable

La clase `Dispositivo` implementa `Comparable<Dispositivo>` para permitir ordenamiento:

```java
@Override
public int compareTo(Dispositivo otro) {
    return Double.compare(this.consumoElectrico, otro.consumoElectrico);
}
```

Esto permite usar `Collections.sort()` para ordenar la lista polimórfica por consumo eléctrico.

## Características Técnicas
\
- **Lenguaje**: Java con programación orientada a objetos\
- **Estructuras de datos**: ArrayList para lista polimórfica única\
- **Patrón de diseño**: MVC estricto con separación de responsabilidades\
- **Herencia**: Jerarquía de tres niveles con clases abstractas\
- **Interfaces**: Tres contratos para capacidades opcionales\
- **Polimorfismo**: Por herencia y por interfaces\
- **Comparable**: Ordenamiento natural por consumo eléctrico\
- **Override**: toString, equals, hashCode, compareTo en clases apropiadas\
- **Encapsulación**: Atributos privados con getters/setters\
- **Validaciones**: Verificación de capacidades mediante instanceof\
- **Extensibilidad**: Agregar dispositivos sin modificar código existente\
- **Sin while(true)**: Control de flujo con bandera booleana\
- **System.out solo en View/Principal**: Separación estricta de presentación

## Diagrama UML (PlantUML)

## Justificación del Diseño

### Decisiones Clave

1. **Lista Polimórfica Única**: Se usa `ArrayList<Dispositivo>` en lugar de listas separadas para aprovechar el polimorfismo y simplificar gestión

2. **Jerarquía de Tres Niveles**: Permite máxima reutilización sin complejidad excesiva. SensorBase y ActuadorBase evitan duplicación de código

3. **Interfaces Opcionales**: Dispositivos implementan solo capacidades que realmente tienen, siguiendo principio de segregación de interfaces

4. **Clases Abstractas Intermedias**: SensorBase y ActuadorBase proporcionan implementación parcial para sensores y actuadores, reduciendo código duplicado

5. **Comparable en Dispositivo**: Todos los dispositivos son comparables por consumo, requisito explícito para planificación energética

6. **MVC Estricto**: Separación clara permite cambiar interfaz (consola a GUI) sin tocar lógica de negocio

7. **Sin while(true)**: Se usa bandera booleana `ejecutando` para evitar penalización de puntos

8. **System.out solo en View**: Toda salida en ConsolaView y Principal (driver) para cumplir requisitos

### Extensibilidad

Para agregar nuevo dispositivo:
1. Extender Dispositivo, SensorBase o ActuadorBase
2. Implementar interfaces necesarias (Medible, Accionable, Registrable)
3. Implementar métodos abstractos requeridos
4. Agregar al método `init()` de CatalogoDispositivos

**No se requiere modificar código existente del controlador ni vista**.

