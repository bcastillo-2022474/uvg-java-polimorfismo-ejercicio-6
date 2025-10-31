package model;

import java.util.ArrayList;
import java.util.List;

public class Dron extends ActuadorBase implements Registrable {
    private List<String> historial;
    private double autonomiaVuelo;
    private String misionActual;

    public Dron(String id, String nombre, String fabricante, double consumoElectrico,
                String ubicacion, double autonomiaVuelo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "monitoreo y riego aéreo");
        this.autonomiaVuelo = autonomiaVuelo;
        this.historial = new ArrayList<>();
        this.misionActual = "Standby";
    }

    @Override
    protected String realizarAccion() {
        misionActual = "Riego aéreo en curso";
        registrar("Inicio de misión: " + misionActual);
        return "Dron despegado - " + misionActual;
    }

    @Override
    public String detenerAccion() {
        String resultado = super.detenerAccion();
        if (!estaActivo()) {
            registrar("Fin de misión: " + misionActual);
            misionActual = "Standby";
        }
        return resultado;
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
        return "Dron de Riego";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Autonomía: %.1f min | Misiones: %d",
                                                autonomiaVuelo, historial.size());
    }
}
