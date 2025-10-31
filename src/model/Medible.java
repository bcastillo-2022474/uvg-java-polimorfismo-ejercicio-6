package model;

/**
 * Interfaz Medible
 * Define el contrato para dispositivos que pueden medir y reportar datos.
 * Ejemplos: sensores de suelo, estaciones meteorológicas, medidores de humedad.
 */
public interface Medible {
    /**
     * Realiza una medición y retorna el valor obtenido
     * @return String con la descripción de la medición
     */
    String medir();

    /**
     * Obtiene el tipo de medición que realiza el dispositivo
     * @return String con el tipo de medición (temperatura, humedad, etc.)
     */
    String getTipoMedicion();

    /**
     * Obtiene la última medición registrada
     * @return double con el valor de la última medición
     */
    double getUltimaMedicion();
}
