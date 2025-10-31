# Sistema de Gestión de Dispositivos Agro-Tecnológicos

Sistema de gestión de dispositivos para una cooperativa agro-tecnológica que maneja sensores, actuadores, drones y estaciones de monitoreo.

## Estructura del Proyecto

```
poo-exercise-6/
├── src/
│   ├── model/              # Capa de modelo (datos)
│   │   ├── Dispositivo.java              # Clase abstracta base
│   │   ├── Medible.java                  # Interfaz para dispositivos que miden
│   │   ├── Accionable.java               # Interfaz para dispositivos que actúan
│   │   ├── Registrable.java              # Interfaz para dispositivos que registran
│   │   ├── SensorBase.java               # Clase abstracta para sensores
│   │   ├── ActuadorBase.java             # Clase abstracta para actuadores
│   │   ├── SensorSuelo.java              # Sensor de pH del suelo
│   │   ├── SensorHumedad.java            # Sensor de humedad
│   │   ├── SensorTemperatura.java        # Sensor de temperatura
│   │   ├── ValvulaRiego.java             # Válvula de riego
│   │   ├── DronPulverizador.java         # Dron para pulverización
│   │   ├── EstacionMeteorologica.java    # Estación meteorológica
│   │   ├── Dron.java                     # Dron de riego
│   │   ├── CamaraMultiespectral.java     # Cámara multiespectral
│   │   ├── ActuadorRiego.java            # Actuador inteligente de riego
│   │   ├── EstacionAvanzada.java         # Estación con todas las capacidades
│   │   └── CatalogoDispositivos.java     # Gestión del catálogo
│   ├── controller/         # Capa de control (lógica)
│   │   └── SistemaController.java        # Controlador principal
│   ├── view/               # Capa de vista (interfaz)
│   │   └── ConsolaView.java              # Vista de consola
│   └── Principal.java      # Clase principal (driver)
└── bin/                    # Archivos .class compilados
```

## Características Implementadas

### Patrón de Diseño
- **MVC (Model-View-Controller)**: Separación clara de responsabilidades
- **Herencia**: Jerarquía de clases con Dispositivo como base
- **Interfaces**: Tres contratos (Medible, Accionable, Registrable)
- **Polimorfismo**: Una sola lista polimórfica para todos los dispositivos
- **Comparable**: Implementado para ordenar por consumo eléctrico

### Dispositivos Implementados (12 total)
1. **SensorSuelo**: Mide pH del suelo (Medible)
2. **SensorHumedad**: Mide humedad del suelo (Medible)
3. **SensorTemperatura**: Mide temperatura (Medible)
4. **ValvulaRiego**: Controla válvulas de riego (Accionable)
5. **DronPulverizador**: Pulveriza cultivos (Accionable)
6. **EstacionMeteorologica**: Mide y registra datos meteorológicos (Medible + Registrable)
7. **Dron**: Realiza riego aéreo y registra misiones (Accionable + Registrable)
8. **CamaraMultiespectral**: Captura imágenes multiespectrales (Registrable)
9. **ActuadorRiego**: Actúa y mide flujo de agua (Accionable + Medible)
10. **EstacionAvanzada**: Sistema completo de control (Medible + Accionable + Registrable)
11. **SensorSuelo #2**: Segundo sensor de suelo
12. **SensorTemperatura #2**: Segundo sensor de temperatura

### Funcionalidades del Sistema
1. Listar todos los dispositivos con sus características
2. Buscar dispositivo por ID
3. Buscar dispositivo por nombre (búsqueda parcial)
4. Ordenar catálogo por consumo eléctrico
5. Ver detalles completos de un dispositivo con sus capacidades

## Compilación y Ejecución

### Compilar
```bash
javac -d bin src/model/*.java src/controller/*.java src/view/*.java src/Principal.java
```

### Ejecutar (Modo Interactivo)
```bash
java -cp bin Principal
```

### Ejecutar (Modo Automático con Input de Prueba)
```bash
java -cp bin Principal < test_input.txt
```

El archivo `test_input.txt` contiene una secuencia de comandos de prueba:
- Opción 1: Lista todos los dispositivos
- Opción 2: Busca dispositivo por ID (SS001)
- Opción 3: Busca dispositivos por nombre (Dron)
- Opción 4: Ordena por consumo eléctrico
- Opción 5: Muestra detalles completos (EA010)
- Opción 0: Salir

## Principios de Diseño Aplicados

1. **Encapsulación**: Atributos privados con getters/setters
2. **Abstracción**: Clases abstractas y métodos abstractos
3. **Herencia**: Jerarquía de clases bien estructurada
4. **Polimorfismo**: Uso de interfaces y lista polimórfica
5. **Separación de Responsabilidades**: Patrón MVC
6. **Override**: toString(), equals(), compareTo()
7. **Single Responsibility**: Cada clase tiene una responsabilidad clara

## Notas Importantes

- **Sin `while(true)` con `break`**: Se usa un flag booleano para el loop principal
- **System.out.println solo en View y Principal**: Toda la salida está en la capa de presentación
- **Interfaz amigable**: Menú claro con símbolos Unicode para mejor visualización
- **Gestión de errores**: Validación de entrada y manejo de casos especiales
- **Código limpio**: Sin comentarios excesivos, nombres descriptivos
