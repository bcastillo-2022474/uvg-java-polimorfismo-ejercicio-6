package model;

import java.util.Random;

public class ActuadorRiego extends ActuadorBase implements Medible {
    private String tipoMedicion;
    private double ultimaMedicion;
    private double caudalNominal;
    private Random random;

    public ActuadorRiego(String id, String nombre, String fabricante, double consumoElectrico,
                         String ubicacion, double caudalNominal) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, "riego con medición de flujo");
        this.caudalNominal = caudalNominal;
        this.tipoMedicion = "flujo de agua";
        this.ultimaMedicion = 0.0;
        this.random = new Random();
    }

    @Override
    protected String realizarAccion() {
        return String.format("Actuador activado - Flujo nominal: %.2f L/min", caudalNominal);
    }

    @Override
    public String medir() {
        if (estaActivo()) {
            ultimaMedicion = caudalNominal * (0.9 + random.nextDouble() * 0.2);
        } else {
            ultimaMedicion = 0.0;
        }
        return String.format("Medición de %s: %.2f L/min", tipoMedicion, ultimaMedicion);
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
    public String getTipo() {
        return "Actuador de Riego Inteligente";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Caudal nominal: %.2f L/min", caudalNominal);
    }
}
