package ejercicios;
import java.util.Scanner;
import modelos.Rectangulo;

public class Ejercicio4 {
    public void ejecutar(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el ancho del rectángulo: ");
        double ancho = sc.nextDouble();
        System.out.print("Ingrese el alto del rectángulo: ");
        double alto = sc.nextDouble();

        Rectangulo rectangulo = new Rectangulo(ancho, alto);

        System.out.println("Área del rectángulo: " + rectangulo.CalcularArea());
        System.out.println("Perímetro del rectángulo: " + rectangulo.CalcularPerimetro());
        System.out.println("¿Es un cuadrado? " + (rectangulo.EsCuadrado() ? "Sí" : "No"));
    }
}
