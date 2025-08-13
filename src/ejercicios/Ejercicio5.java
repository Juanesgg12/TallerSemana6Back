package ejercicios;

import java.util.Scanner;

public class Ejercicio5 {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena de texto: ");
        String texto = sc.nextLine();

        char[] caracteres = {'a', 'e', 'i'};
        int[] frecuencias = new int[caracteres.length];

        for (int i = 0; i < caracteres.length; i++) {
            for (char c : texto.toCharArray()) {
                if (c == caracteres[i]) {
                    frecuencias[i]++;
                }
            }
        }

        System.out.println("Frecuencias:");
        for (int i = 0; i < caracteres.length; i++) {
            System.out.println(caracteres[i] + ": " + frecuencias[i]);
        }
    }
}
