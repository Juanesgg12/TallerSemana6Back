package modelos;

public class Rectangulo {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    public double CalcularArea() {
        return ancho * alto;
    }
    public double CalcularPerimetro() {
        return 2 * (ancho + alto);
    }
    public boolean EsCuadrado() {
        return ancho == alto;
    }
}
