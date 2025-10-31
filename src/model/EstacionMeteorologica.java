package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EstacionMeteorologica extends SensorBase implements Registrable {
    private List<String> historial;
    private int capacidadAlmacenamiento;
    private Random random;

    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumoElectrico,
                                 String ubicacion, int capacidadAlmacenamiento) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "condiciones meteorológicas", "multi");
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
        this.historial = new ArrayList<>();
        this.random = new Random();
    }

    @Override
    protected double realizarMedicion() {
        double temp = 15.0 + random.nextDouble() * 20.0;
        double humedad = 40.0 + random.nextDouble() * 40.0;
        double presion = 980.0 + random.nextDouble() * 60.0;

        String medicion = String.format("T: %.1f°C, H: %.1f%%, P: %.1f hPa", temp, humedad, presion);
        registrar(medicion);

        return temp;
    }

    @Override
    public void registrar(String dato) {
        if (historial.size() >= capacidadAlmacenamiento) {
            historial.remove(0);
        }
        historial.add(dato);
    }

    @Override
    public List<String> obtenerHistorial() {
        return new ArrayList<>(historial);
    }

    @Override
    public void limpiarHistorial() {
        historial.clear();
    }

    @Override
    public int getCantidadRegistros() {
        return historial.size();
    }

    @Override
    public String getTipo() {
        return "Estación Meteorológica";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Registros: %d/%d", historial.size(), capacidadAlmacenamiento);
    }
}
