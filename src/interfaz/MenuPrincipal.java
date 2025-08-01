package interfaz;

import aplicaciones.GestorColaBanco;
import aplicaciones.GestorHistorialWeb;

import java.util.Scanner;

public class MenuPrincipal {

    private static final GestorHistorialWeb navegador = new GestorHistorialWeb();

    public static void menuNavegador() {
        final Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=== SIMULADOR DE HISTORIAL DE NAVEGADOR ===");
            System.out.println("1. Visitar nueva página");
            System.out.println("2. Regresar a la página anterior");
            System.out.println("3. Ver historial de navegación");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la URL: ");
                    String url = sc.nextLine();
                    System.out.print("Ingrese el título de la página: ");
                    String titulo = sc.nextLine();
                    navegador.visitarPagina(url, titulo);
                    break;
                case 2:
                    navegador.regresarPagina();
                    break;
                case 3:
                    navegador.mostrarHistorial();
                    break;
                case 0:
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    public static void menuBanco() {
        final GestorColaBanco banco = new GestorColaBanco();
        final Scanner sc = new Scanner(System.in);
        int opcion, id = 1;
        do {
            System.out.println("\n=== SIMULADOR DE BANCO ===");
            System.out.println("1. Agregar cliente a la cola");
            System.out.println("2. Atender al siguiente cliente");
            System.out.println("3. Ver cliente en atención");
            System.out.println("4. Ver clientes en espera");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del cliente: ");
                    String nombre = sc.nextLine();
                    banco.agregarCliente(id++, nombre);
                    break;
                case 2:
                    banco.atenderSiguienteCliente();
                    break;
                case 3:
                    banco.mostrarClienteActual();
                    break;
                case 4:
                    banco.mostrarColaClientes();
                    break;
                case 0:
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

}
