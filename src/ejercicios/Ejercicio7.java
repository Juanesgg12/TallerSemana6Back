package ejercicios;
import java.util.Scanner;
import java.util.Arrays;
public class Ejercicio7 {
    public void ejecutar(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();
        int[] numeros = new int[n];
        System.out.println("Ingrese los elementos del arreglo: ");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("Arreglo original: " + Arrays.toString(numeros));
        Arrays.sort(numeros);

        System.out.println("ingrese el número de posiciones a rotar a la derecha: ");
        int nPosiciones = sc.nextInt();

   int[] resultado = rotarDerecha(numeros, nPosiciones);
   System.out.println("Arreglo rotado a la derecha: " + Arrays.toString(resultado));
   }

   private int[] rotarDerecha(int[] arr, int n) {
       int len = arr.length;
       int[] nuevo = new int[len];
       for (int i = 0; i < len; i++) {
           nuevo[(i + n) % len] = arr[i];
       }
       return nuevo;
   }
    }

