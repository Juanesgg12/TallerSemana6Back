package ejercicios;

import modelos.Estacionamiento;
import modelos.Vehiculo;
import java.util.Scanner;

public class Ejercicio12 {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese capacidad del estacionamiento: ");
        int capacidad = sc.nextInt();
        sc.nextLine();

        Estacionamiento estacionamiento = new Estacionamiento(capacidad);

        int opcion;
        do {
            System.out.println("\n=== MENÚ ESTACIONAMIENTO ===");
            System.out.println("1. Parquear vehículo");
            System.out.println("2. Retirar vehículo");
            System.out.println("3. Ver plazas disponibles");
            System.out.println("4. Ver vehículos estacionados");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese matrícula: ");
                    String matricula = sc.nextLine();
                    System.out.print("Ingrese tipo de vehículo (carro/moto/etc.): ");
                    String tipo = sc.nextLine();
                    estacionamiento.parquearVehiculo(new Vehiculo(matricula, tipo));
                }
                case 2 -> {
                    System.out.print("Ingrese matrícula del vehículo a retirar: ");
                    String matricula = sc.nextLine();
                    estacionamiento.retirarVehiculo(matricula);
                }
                case 3 -> {
                    System.out.println("Plazas disponibles: " + estacionamiento.getPlazasDisponibles());
                }
                case 4 -> {
                    estacionamiento.mostrarVehiculos();
                }
                case 0 -> System.out.println("Saliendo del sistema de estacionamiento...");
                default -> System.out.println("⚠ Opción inválida.");
            }
        } while (opcion != 0);
    }
}

