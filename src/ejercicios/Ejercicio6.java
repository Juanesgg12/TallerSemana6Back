package ejercicios;

import java.util.Scanner;

    public class Ejercicio6 {

        public void ejecutar() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Ingrese la cantidad de elementos del arreglo: ");
            int n = sc.nextInt();

            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese el elemento " + (i + 1) + ": ");
                nums[i] = sc.nextInt();
            }

            int maxSuma = nums[0];
            int sumaActual = 0;
            int inicio = 0, tempInicio = 0, fin = 0;

            for (int i = 0; i < nums.length; i++) {
                if (sumaActual <= 0) {
                    sumaActual = nums[i];
                    tempInicio = i;
                } else {
                    sumaActual += nums[i];
                }

                if (sumaActual > maxSuma) {
                    maxSuma = sumaActual;
                    inicio = tempInicio;
                    fin = i;
                }
            }
            System.out.println("Máxima suma: " + maxSuma);
            System.out.print("Subarreglo: [");
            for (int i = inicio; i <= fin; i++) {
                System.out.print(nums[i] + (i < fin ? ", " : ""));
            }
            System.out.println("]");
        }
    }


