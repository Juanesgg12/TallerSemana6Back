package ejercicios;

import modelos.Banco;
import modelos.CuentaBancaria;
import java.util.Scanner;

public class Ejercicio9 {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        int opcion;

        do {
            System.out.println("\n=== BANCO ===");
            System.out.println("1. Abrir cuenta");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Cerrar cuenta");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese número de cuenta: ");
                    String numeroCuenta = sc.nextLine();

                    if (banco.buscarCuenta(numeroCuenta) != null) {
                        System.out.println("Ya existe una cuenta con ese número.");
                        break;
                    }

                    System.out.print("Ingrese nombre del titular: ");
                    String titular = sc.nextLine();

                    CuentaBancaria nuevaCuenta = new CuentaBancaria(numeroCuenta, titular, 0);
                    banco.abrirCuenta(nuevaCuenta);
                    System.out.println("Cuenta creada exitosamente.");
                }
                case 2 -> {
                    System.out.print("Ingrese número de cuenta: ");
                    String num = sc.nextLine();
                    System.out.print("Monto a depositar: ");
                    double monto = sc.nextDouble();
                    CuentaBancaria cuenta = banco.buscarCuenta(num);
                    if (cuenta != null) {
                        cuenta.depositar(monto);
                        System.out.println("Depósito exitoso.");
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                }
                case 3 -> {
                    System.out.print("Ingrese número de cuenta: ");
                    String num = sc.nextLine();
                    System.out.print("Monto a retirar: ");
                    double monto = sc.nextDouble();
                    CuentaBancaria cuenta = banco.buscarCuenta(num);
                    if (cuenta != null) {
                        cuenta.retirar(monto);
                        System.out.println("Retiro exitoso.");
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                }
                case 4 -> {
                    System.out.print("Ingrese número de cuenta: ");
                    String num = sc.nextLine();
                    double saldo = banco.obtenerSaldo(num);
                    if (saldo >= 0) {
                        System.out.println("Saldo: $" + saldo);
                    }
                }
                case 5 -> {
                    System.out.print("Ingrese número de cuenta: ");
                    String num = sc.nextLine();
                    banco.cerrarCuenta(num);
                    System.out.println("Cuenta cerrada si existía.");
                }
                case 0 -> System.out.println("Saliendo del banco...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}

