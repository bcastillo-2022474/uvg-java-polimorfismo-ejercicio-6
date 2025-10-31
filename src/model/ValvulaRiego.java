package model;

public class ValvulaRiego extends ActuadorBase {
    private double caudal;
    private String zonaRiego;

    public ValvulaRiego(String id, String nombre, String fabricante, double consumoElectrico,
                        String ubicacion, double caudal, String zonaRiego) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "apertura de válvula");
        this.caudal = caudal;
        this.zonaRiego = zonaRiego;
    }

    @Override
    protected String realizarAccion() {
        return String.format("Válvula abierta - Regando zona '%s' a %.2f L/min", zonaRiego, caudal);
    }

    @Override
    public String getTipo() {
        return "Válvula de Riego";
    }

    public double getCaudal() {
        return caudal;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Caudal: %.2f L/min | Zona: %s", caudal, zonaRiego);
    }
}
