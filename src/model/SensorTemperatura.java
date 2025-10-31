package model;

import java.util.Random;

public class SensorTemperatura extends SensorBase {
    private double rangoMin;
    private double rangoMax;
    private Random random;

    public SensorTemperatura(String id, String nombre, String fabricante, double consumoElectrico,
                             String ubicacion, double rangoMin, double rangoMax) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "temperatura", "°C");
        this.rangoMin = rangoMin;
        this.rangoMax = rangoMax;
        this.random = new Random();
    }

    @Override
    protected double realizarMedicion() {
        return rangoMin + random.nextDouble() * (rangoMax - rangoMin);
    }

    @Override
    public String getTipo() {
        return "Sensor de Temperatura";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Rango: %.1f - %.1f °C", rangoMin, rangoMax);
    }
}
