import controller.SistemaController;
import view.ConsolaView;
import model.Dispositivo;
import java.util.List;

/**
 * Clase Principal
 * Driver program que ejecuta el sistema de gestión de dispositivos.
 *
 * @author Sistema AgroTech
 * @version 1.0
 */
public class Principal {
    private SistemaController controller;
    private ConsolaView view;
    private boolean ejecutando;

    public Principal() {
        this.controller = new SistemaController();
        this.view = new ConsolaView();
        this.ejecutando = true;
    }

    public void iniciar() {
        view.mostrarBienvenida();
        controller.inicializarSistema();
        view.mostrarExito("Sistema inicializado con " + controller.getCantidadDispositivos() + " dispositivos");
        view.pausar();

        ejecutarMenuPrincipal();

        view.mostrarDespedida();
        view.cerrarScanner();
    }

    private void ejecutarMenuPrincipal() {
        int opcion = -1;

        while (ejecutando) {
            view.limpiarPantalla();
            opcion = view.mostrarMenuPrincipal();

            switch (opcion) {
                case 1:
                    listarTodosLosDispositivos();
                    break;
                case 2:
                    buscarPorId();
                    break;
                case 3:
                    buscarPorNombre();
                    break;
                case 4:
                    ordenarPorConsumo();
                    break;
                case 5:
                    verDetallesCompletos();
                    break;
                case 0:
                    ejecutando = false;
                    break;
                default:
                    view.mostrarError("Opción inválida. Por favor, intente nuevamente.");
                    view.pausar();
            }
        }
    }

    private void listarTodosLosDispositivos() {
        List<Dispositivo> dispositivos = controller.listarTodosLosDispositivos();
        view.mostrarListaDispositivos(dispositivos);
        view.pausar();
    }

    private void buscarPorId() {
        String id = view.leerId();
        Dispositivo dispositivo = controller.buscarDispositivo(id);
        view.mostrarDispositivo(dispositivo);
        view.pausar();
    }

    private void buscarPorNombre() {
        String nombre = view.leerNombre();
        List<Dispositivo> resultados = controller.buscarDispositivosPorNombre(nombre);

        if (resultados.isEmpty()) {
            view.mostrarMensaje("⚠ No se encontraron dispositivos con ese nombre.");
        } else {
            view.mostrarListaDispositivos(resultados);
        }
        view.pausar();
    }

    private void ordenarPorConsumo() {
        List<Dispositivo> dispositivos = controller.obtenerDispositivosOrdenadosPorConsumo();
        view.mostrarMensaje("✓ Catálogo ordenado por consumo eléctrico (ascendente):");
        view.mostrarListaDispositivos(dispositivos);
        view.pausar();
    }

    private void verDetallesCompletos() {
        String id = view.leerId();
        Dispositivo dispositivo = controller.buscarDispositivo(id);

        if (dispositivo == null) {
            view.mostrarError("Dispositivo no encontrado.");
        } else {
            String detalles = controller.obtenerDetalles(dispositivo);
            view.mostrarDetallesCompletos(detalles);
        }
        view.pausar();
    }

    public static void main(String[] args) {
        Principal app = new Principal();
        app.iniciar();
    }
}
