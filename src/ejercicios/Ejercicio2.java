package ejercicios;

import modelos.Buscador;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio2 {

    public void ejecutar() {
        // 1. Generar la matriz usando Ejercicio 1
        Ejercicio1 generador = new Ejercicio1();
        int[][] matriz = generador.ejecutar();

        // 2. Pedir valor a buscar
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese valor a buscar: ");
        int objetivo = sc.nextInt();

        // 3. Usar el Buscador para encontrar posiciones
        String[] posiciones = Buscador.buscarElemento(matriz, objetivo);

        // 4. Mostrar resultados
        if (posiciones.length == 0) {
            System.out.println("No se encontró el valor.");
        } else {
            System.out.println("Valor encontrado en: " + Arrays.toString(posiciones));
        }
    }
}


