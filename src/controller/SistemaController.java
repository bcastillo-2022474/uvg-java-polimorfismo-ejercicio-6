package controller;

import model.*;
import java.util.List;

/**
 * SistemaController - Controller
 * Coordina las operaciones entre el modelo y la vista.
 */
public class SistemaController {
    private CatalogoDispositivos catalogo;

    public SistemaController() {
        this.catalogo = new CatalogoDispositivos();
    }

    public void inicializarSistema() {
        catalogo.init();
    }

    public List<Dispositivo> listarTodosLosDispositivos() {
        return catalogo.getDispositivos();
    }

    public Dispositivo buscarDispositivo(String id) {
        return catalogo.buscarPorId(id);
    }

    public List<Dispositivo> buscarDispositivosPorNombre(String nombre) {
        return catalogo.buscarPorNombre(nombre);
    }

    public List<Dispositivo> obtenerDispositivosOrdenadosPorConsumo() {
        catalogo.ordenarPorConsumoElectrico();
        return catalogo.getDispositivos();
    }

    public String obtenerDetalles(Dispositivo dispositivo) {
        if (dispositivo == null) {
            return "Dispositivo no encontrado";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n").append("=".repeat(70)).append("\n");
        sb.append("INFORMACIÓN DETALLADA DEL DISPOSITIVO\n");
        sb.append("=".repeat(70)).append("\n");
        sb.append(dispositivo.toString()).append("\n");
        sb.append("-".repeat(70)).append("\n");

        sb.append(obtenerCapacidades(dispositivo));

        sb.append("=".repeat(70)).append("\n");

        return sb.toString();
    }

    public String obtenerCapacidades(Dispositivo dispositivo) {
        StringBuilder sb = new StringBuilder();
        sb.append("Capacidades:\n");

        boolean tieneCapacidad = false;

        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            sb.append("  ✓ MEDIBLE - Tipo: ").append(medible.getTipoMedicion()).append("\n");
            tieneCapacidad = true;
        }

        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            sb.append("  ✓ ACCIONABLE - Estado: ")
              .append(accionable.estaActivo() ? "ACTIVO" : "INACTIVO").append("\n");
            tieneCapacidad = true;
        }

        if (dispositivo instanceof Registrable) {
            Registrable registrable = (Registrable) dispositivo;
            sb.append("  ✓ REGISTRABLE - Registros almacenados: ")
              .append(registrable.getCantidadRegistros()).append("\n");
            tieneCapacidad = true;
        }

        if (!tieneCapacidad) {
            sb.append("  No hay capacidades especiales disponibles\n");
        }

        return sb.toString();
    }

    public String ejecutarMedicion(Dispositivo dispositivo) {
        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            return medible.medir();
        }
        return "Este dispositivo no puede realizar mediciones";
    }

    public String ejecutarAccion(Dispositivo dispositivo) {
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            return accionable.ejecutarAccion();
        }
        return "Este dispositivo no puede ejecutar acciones";
    }

    public String detenerAccion(Dispositivo dispositivo) {
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            return accionable.detenerAccion();
        }
        return "Este dispositivo no tiene acciones para detener";
    }

    public List<String> obtenerHistorial(Dispositivo dispositivo) {
        if (dispositivo instanceof Registrable) {
            Registrable registrable = (Registrable) dispositivo;
            return registrable.obtenerHistorial();
        }
        return null;
    }

    public int getCantidadDispositivos() {
        return catalogo.getCantidadDispositivos();
    }
}
