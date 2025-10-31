package model;

/**
 * Clase abstracta SensorBase
 * Base para todos los sensores que implementan Medible.
 */
public abstract class SensorBase extends Dispositivo implements Medible {
    private String tipoMedicion;
    private double ultimaMedicion;
    private String unidadMedida;

    public SensorBase(String id, String nombre, String fabricante, double consumoElectrico,
                      String ubicacion, String tipoMedicion, String unidadMedida) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.tipoMedicion = tipoMedicion;
        this.unidadMedida = unidadMedida;
        this.ultimaMedicion = 0.0;
    }

    @Override
    public String getTipoMedicion() {
        return tipoMedicion;
    }

    @Override
    public double getUltimaMedicion() {
        return ultimaMedicion;
    }

    protected void setUltimaMedicion(double valor) {
        this.ultimaMedicion = valor;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    @Override
    public String medir() {
        this.ultimaMedicion = realizarMedicion();
        return String.format("Medición de %s: %.2f %s", tipoMedicion, ultimaMedicion, unidadMedida);
    }

    protected abstract double realizarMedicion();
}
