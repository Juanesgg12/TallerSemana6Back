package modelos;

public class Vehiculo {
    private String matricula;
    private String tipo; // carro, moto, etc.

    public Vehiculo(String matricula, String tipo) {
        this.matricula = matricula;
        this.tipo = tipo;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return tipo + " - Matrícula: " + matricula;
    }
}
