package ejercicios;

import modelos.Biblioteca;
import modelos.Libro;
import java.util.Scanner;

public class Ejercicio11 {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion;

        do {
            System.out.println("\n=== MENÚ BIBLIOTECA ===");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar por autor");
            System.out.println("3. Buscar por año");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Año de publicación: ");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    biblioteca.agregarLibro(new Libro(titulo, autor, anio));
                }
                case 2 -> {
                    System.out.print("Ingrese autor: ");
                    String autor = sc.nextLine();
                    biblioteca.buscarLibrosPorAutor(autor);
                }
                case 3 -> {
                    System.out.print("Ingrese año: ");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    biblioteca.buscarLibrosPorAnio(anio);
                }
                case 0 -> System.out.println("Saliendo de la biblioteca...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
