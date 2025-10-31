package model;

/**
 * Interfaz Accionable
 * Define el contrato para dispositivos que pueden ejecutar acciones.
 * Ejemplos: válvulas de riego, drones, actuadores.
 */
public interface Accionable {
    /**
     * Ejecuta la acción principal del dispositivo
     * @return String con la descripción de la acción ejecutada
     */
    String ejecutarAccion();

    /**
     * Detiene la acción en curso
     * @return String con la confirmación de la detención
     */
    String detenerAccion();

    /**
     * Verifica si el dispositivo está actualmente ejecutando una acción
     * @return boolean indicando si está en acción
     */
    boolean estaActivo();
}
