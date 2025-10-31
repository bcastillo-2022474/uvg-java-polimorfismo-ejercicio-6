package model;

import java.util.ArrayList;
import java.util.List;

public class CamaraMultiespectral extends Dispositivo implements Registrable {
    private List<String> historial;
    private int resolucion;
    private int numeroCanales;

    public CamaraMultiespectral(String id, String nombre, String fabricante, double consumoElectrico,
                                String ubicacion, int resolucion, int numeroCanales) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.resolucion = resolucion;
        this.numeroCanales = numeroCanales;
        this.historial = new ArrayList<>();
    }

    public void capturarImagen(String zona) {
        String imagen = String.format("Imagen %dMP de zona '%s' - %d canales espectrales",
                                     resolucion, zona, numeroCanales);
        registrar(imagen);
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
        return "Cámara Multiespectral";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Resolución: %dMP | Canales: %d | Imágenes: %d",
                                                resolucion, numeroCanales, historial.size());
    }
}
