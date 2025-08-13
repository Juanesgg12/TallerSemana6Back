package ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio1 {

    public int[][] ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número de filas: ");
        int filas = sc.nextInt();
        System.out.print("Ingrese número de columnas: ");
        int columnas = sc.nextInt();

        int[][] matriz = new int[filas][columnas];
        Random rand = new Random();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = rand.nextInt(100) + 1;
            }
        }
        System.out.println("Matriz generada:");
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        return matriz;
    }

}
