package model;

import java.util.Random;

public class SensorHumedad extends SensorBase {
    private String tipoCultivar;
    private Random random;

    public SensorHumedad(String id, String nombre, String fabricante, double consumoElectrico,
                         String ubicacion, String tipoCultivar) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "humedad del suelo", "%");
        this.tipoCultivar = tipoCultivar;
        this.random = new Random();
    }

    @Override
    protected double realizarMedicion() {
        return 20.0 + random.nextDouble() * 60.0;
    }

    @Override
    public String getTipo() {
        return "Sensor de Humedad";
    }

    public String getTipoCultivar() {
        return tipoCultivar;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cultivar: " + tipoCultivar;
    }
}
