package model;

/**
 * Clase abstracta ActuadorBase
 * Base para todos los actuadores que implementan Accionable.
 */
public abstract class ActuadorBase extends Dispositivo implements Accionable {
    private boolean activo;
    private String tipoAccion;

    public ActuadorBase(String id, String nombre, String fabricante, double consumoElectrico,
                        String ubicacion, String tipoAccion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.tipoAccion = tipoAccion;
        this.activo = false;
    }

    @Override
    public boolean estaActivo() {
        return activo;
    }

    protected void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getTipoAccion() {
        return tipoAccion;
    }

    @Override
    public String ejecutarAccion() {
        if (!activo) {
            activo = true;
            return realizarAccion();
        }
        return "El dispositivo ya está activo";
    }

    @Override
    public String detenerAccion() {
        if (activo) {
            activo = false;
            return "Acción detenida: " + tipoAccion;
        }
        return "El dispositivo ya está inactivo";
    }

    protected abstract String realizarAccion();
}
