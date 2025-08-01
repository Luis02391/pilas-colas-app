import interfaz.MenuPrincipal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("MENU PRINCIPAL");
            System.out.println("1. Simular Historial de Navegador");
            System.out.println("2. Simular Cola de Bancos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    MenuPrincipal.menuNavegador();
                    break;
                case 2:
                    MenuPrincipal.menuBanco();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
