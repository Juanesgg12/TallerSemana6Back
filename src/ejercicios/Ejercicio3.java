package ejercicios;

import java.util.Set;
import java.util.TreeSet;
import java.util.Arrays;

public class Ejercicio3 {
    public void ejecutar(){
        int [] arreglo1 = {1, 6, 3, 5, 8};
        int [] arreglo2 = {4, 2, 7, 9, 10};
        System.out.println("Arreglo 1: " + Arrays.toString(arreglo1));
        System.out.println("Arreglo 2: " + Arrays.toString(arreglo2));

        Set<Integer> conjunto= new TreeSet<>();
        for (int num : arreglo1) {
            conjunto.add(num);
        }
        for (int num : arreglo2) {
            conjunto.add(num);
        }
        int[] resultado = conjunto.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("Unión de arreglos: " + Arrays.toString(resultado));
    }
}
