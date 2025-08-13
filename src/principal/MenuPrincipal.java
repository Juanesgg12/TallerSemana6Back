package principal;

import java.util.Scanner;
import ejercicios.*;

public class MenuPrincipal {

    public void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENÚ EJERCICIOS =====");
            System.out.println("1. Matrices Dinámicas");
            System.out.println("2. Búsqueda en Arreglo");
            System.out.println("3. Unión de Arreglos");
            System.out.println("4. Clase Rectángulo");
            System.out.println("5. Frecuencia de Caracteres");
            System.out.println("6. Subarreglos de Suma Máxima");
            System.out.println("7. Rotación de Arreglo");
            System.out.println("8. Clase Agenda");
            System.out.println("9. Clase Banco y Cuenta");
            System.out.println("10. Sistema de Votación");
            System.out.println("11. Clase Biblioteca");
            System.out.println("12. Control de Estacionamiento");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1 -> new Ejercicio1().ejecutar();
                case 2 -> new Ejercicio2().ejecutar();
                case 3 -> new Ejercicio3().ejecutar();
                case 4 -> new Ejercicio4().ejecutar();
                case 5 -> new Ejercicio5().ejecutar();
                case 6 -> new Ejercicio6().ejecutar();
                case 7 -> new Ejercicio7().ejecutar();
                case 8 -> new Ejercicio8().ejecutar();
                case 9 -> new Ejercicio9().ejecutar();
                case 10 -> new Ejercicio10().ejecutar();
                case 11 -> new Ejercicio11().ejecutar();
                case 12 -> new Ejercicio12().ejecutar();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }
}

