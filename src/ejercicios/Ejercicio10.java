package ejercicios;

import modelos.Candidato;
import modelos.Urna;
import java.util.Scanner;

public class Ejercicio10 {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Urna urna = new Urna();

        // Agregar candidatos a la urna
        urna.agregarCandidato(new Candidato("Juan"));
        urna.agregarCandidato(new Candidato("Ana"));
        urna.agregarCandidato(new Candidato("Luis"));

        // Mostrar candidatos
        System.out.println("=== Sistema de Votación ===");
        System.out.println("Candidatos disponibles:");
        for (Candidato c : urna.getCandidatos()) {
            System.out.println("- " + c.getNombre());
        }

        // Pedir número de votos
        System.out.print("¿Cuántos votos quiere registrar? ");
        int totalVotos = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Registrar votos
        for (int i = 0; i < totalVotos; i++) {
            System.out.print("Ingrese el nombre del candidato para el voto #" + (i + 1) + ": ");
            String nombreCandidato = sc.nextLine();
            if (!urna.votarPor(nombreCandidato)) {
                System.out.println("❌ Candidato no encontrado, voto no registrado.");
            }
        }

        // Mostrar resultados
        urna.mostrarResultados();
    }
}

