package model;

public class DronPulverizador extends ActuadorBase {
    private double capacidadTanque;
    private double areaPorCarga;

    public DronPulverizador(String id, String nombre, String fabricante, double consumoElectrico,
                            String ubicacion, double capacidadTanque, double areaPorCarga) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "pulverización aérea");
        this.capacidadTanque = capacidadTanque;
        this.areaPorCarga = areaPorCarga;
    }

    @Override
    protected String realizarAccion() {
        return String.format("Pulverizando área de %.2f ha con tanque de %.2f L", areaPorCarga, capacidadTanque);
    }

    @Override
    public String getTipo() {
        return "Dron Pulverizador";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tanque: %.2f L | Área/carga: %.2f ha",
                                                capacidadTanque, areaPorCarga);
    }
}
