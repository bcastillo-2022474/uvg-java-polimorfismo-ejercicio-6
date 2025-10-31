package model;

import java.util.List;

/**
 * Interfaz Registrable
 * Define el contrato para dispositivos que pueden registrar y almacenar datos.
 * Ejemplos: cámaras, estaciones con almacenamiento, sensores con histórico.
 */
public interface Registrable {
    /**
     * Registra un nuevo dato o evento
     * @param dato String con la información a registrar
     */
    void registrar(String dato);

    /**
     * Obtiene el historial de registros
     * @return List<String> con los registros almacenados
     */
    List<String> obtenerHistorial();

    /**
     * Limpia el historial de registros
     */
    void limpiarHistorial();

    /**
     * Obtiene la cantidad de registros almacenados
     * @return int con el número de registros
     */
    int getCantidadRegistros();
}
