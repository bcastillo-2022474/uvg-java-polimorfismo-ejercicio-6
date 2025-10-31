package model;

/**
 * Clase abstracta Dispositivo
 * Representa la base de todos los dispositivos del sistema.
 * Implementa Comparable para permitir ordenamiento por consumo eléctrico.
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {
    private String id;
    private String nombre;
    private String fabricante;
    private double consumoElectrico;
    private String ubicacion;

    public Dispositivo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public double getConsumoElectrico() {
        return consumoElectrico;
    }

    public void setConsumoElectrico(double consumoElectrico) {
        this.consumoElectrico = consumoElectrico;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public abstract String getTipo();

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Tipo: %s | Fabricante: %s | Consumo: %.2f W | Ubicación: %s",
                id, nombre, getTipo(), fabricante, consumoElectrico, ubicacion);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivo that = (Dispositivo) obj;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
