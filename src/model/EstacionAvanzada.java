package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EstacionAvanzada extends Dispositivo implements Medible, Accionable, Registrable {
    private List<String> historial;
    private boolean activo;
    private String tipoMedicion;
    private double ultimaMedicion;
    private Random random;

    public EstacionAvanzada(String id, String nombre, String fabricante, double consumoElectrico,
                            String ubicacion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.historial = new ArrayList<>();
        this.activo = false;
        this.tipoMedicion = "análisis integral";
        this.random = new Random();
    }

    @Override
    public String medir() {
        double temp = 15.0 + random.nextDouble() * 20.0;
        double humedad = 40.0 + random.nextDouble() * 40.0;
        double luz = 200.0 + random.nextDouble() * 800.0;

        ultimaMedicion = temp;
        String medicion = String.format("T: %.1f°C, H: %.1f%%, Luz: %.0f lux", temp, humedad, luz);
        registrar("Medición: " + medicion);
        return medicion;
    }

    @Override
    public String getTipoMedicion() {
        return tipoMedicion;
    }

    @Override
    public double getUltimaMedicion() {
        return ultimaMedicion;
    }

    @Override
    public String ejecutarAccion() {
        if (!activo) {
            activo = true;
            String accion = "Sistema de control automático activado";
            registrar("Acción: " + accion);
            return accion;
        }
        return "El sistema ya está activo";
    }

    @Override
    public String detenerAccion() {
        if (activo) {
            activo = false;
            registrar("Acción: Sistema detenido");
            return "Sistema de control detenido";
        }
        return "El sistema ya está inactivo";
    }

    @Override
    public boolean estaActivo() {
        return activo;
    }

    @Override
    public void registrar(String dato) {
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
        return "Estación Avanzada de Control";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Estado: %s | Eventos: %d",
                                                activo ? "ACTIVO" : "INACTIVO", historial.size());
    }
}
