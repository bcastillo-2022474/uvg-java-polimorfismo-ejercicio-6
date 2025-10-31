package model;

import java.util.Random;

public class SensorSuelo extends SensorBase {
    private double profundidad;
    private Random random;

    public SensorSuelo(String id, String nombre, String fabricante, double consumoElectrico,
                       String ubicacion, double profundidad) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "pH del suelo", "pH");
        this.profundidad = profundidad;
        this.random = new Random();
    }

    @Override
    protected double realizarMedicion() {
        return 5.5 + random.nextDouble() * 3.0;
    }

    @Override
    public String getTipo() {
        return "Sensor de Suelo";
    }

    public double getProfundidad() {
        return profundidad;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Profundidad: %.1f cm", profundidad);
    }
}
