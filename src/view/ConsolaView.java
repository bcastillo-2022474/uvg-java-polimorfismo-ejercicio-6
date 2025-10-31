package view;

import model.*;
import java.util.List;
import java.util.Scanner;

/**
 * ConsolaView - View
 * Gestiona toda la interacción con el usuario a través de la consola.
 */
public class ConsolaView {
    private Scanner scanner;

    public ConsolaView() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║        SISTEMA DE GESTIÓN DE DISPOSITIVOS AGRO-TECNOLÓGICOS      ║");
        System.out.println("║                    Cooperativa AgroTech 2025                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public int mostrarMenuPrincipal() {
        System.out.println("\n┌───────────────────────────────────────────────────────────────────┐");
        System.out.println("│                         MENÚ PRINCIPAL                            │");
        System.out.println("└───────────────────────────────────────────────────────────────────┘");
        System.out.println("  1. Listar todos los dispositivos");
        System.out.println("  2. Buscar dispositivo por ID");
        System.out.println("  3. Buscar dispositivo por nombre");
        System.out.println("  4. Ordenar catálogo por consumo eléctrico");
        System.out.println("  5. Ver detalles completos de un dispositivo");
        System.out.println("  0. Salir");
        System.out.println("─────────────────────────────────────────────────────────────────────");
        System.out.print("Seleccione una opción: ");

        int opcion = leerEntero();
        return opcion;
    }

    public void mostrarListaDispositivos(List<Dispositivo> dispositivos) {
        if (dispositivos == null || dispositivos.isEmpty()) {
            System.out.println("\n⚠ No hay dispositivos en el catálogo.");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    CATÁLOGO DE DISPOSITIVOS                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de dispositivos: " + dispositivos.size());
        System.out.println("─────────────────────────────────────────────────────────────────────");

        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.println((i + 1) + ". " + dispositivos.get(i).toString());
        }
        System.out.println("─────────────────────────────────────────────────────────────────────");
    }

    public String leerId() {
        System.out.print("\nIngrese el ID del dispositivo: ");
        return scanner.nextLine().trim();
    }

    public String leerNombre() {
        System.out.print("\nIngrese el nombre (o parte del nombre) del dispositivo: ");
        return scanner.nextLine().trim();
    }

    public void mostrarDispositivo(Dispositivo dispositivo) {
        if (dispositivo == null) {
            System.out.println("\n⚠ Dispositivo no encontrado.");
            return;
        }
        System.out.println("\n✓ Dispositivo encontrado:");
        System.out.println("  " + dispositivo.toString());
    }

    public void mostrarDetallesCompletos(String detalles) {
        System.out.println(detalles);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("\n" + mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("\n✗ ERROR: " + error);
    }

    public void mostrarExito(String mensaje) {
        System.out.println("\n✓ " + mensaje);
    }

    public void pausar() {
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }

    public void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private int leerEntero() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void cerrarScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }

    public void mostrarDespedida() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║           Gracias por usar el Sistema AgroTech 2025              ║");
        System.out.println("║                    ¡Hasta pronto!                                 ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝\n");
    }
}
