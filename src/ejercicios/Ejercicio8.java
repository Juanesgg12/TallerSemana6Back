package ejercicios;

import modelos.Agenda;
import modelos.Contacto;
import java.util.Scanner;

public class Ejercicio8 {

    public void ejecutar() {
        Agenda agenda = new Agenda();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Mostrar contactos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    agenda.agregarContacto(new Contacto(nombre, telefono, email));
                }
                case 2 -> {
                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine();
                    Contacto c = agenda.buscarContacto(buscar);
                    if (c != null) {
                        System.out.println("Encontrado: " + c);
                    } else {
                        System.out.println("No encontrado.");
                    }
                }
                case 3 -> {
                    System.out.print("Nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    agenda.eliminarContacto(eliminar);
                }
                case 4 ->{
                    System.out.println("Contactos en la agenda:");
                    agenda.mostrarContactos();
                }
                case 0 -> System.out.println("Saliendo de agenda...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}
