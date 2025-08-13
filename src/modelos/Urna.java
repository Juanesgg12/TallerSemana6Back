package modelos;

import java.util.ArrayList;
import java.util.List;

public class Urna {
    private List<Candidato> candidatos;

    public Urna() {
        this.candidatos = new ArrayList<>();
    }

    public void agregarCandidato(Candidato candidato) {
        candidatos.add(candidato);
    }

    public List<Candidato> getCandidatos() {
        return candidatos;
    }

    public boolean votarPor(String nombre) {
        for (Candidato c : candidatos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                c.incrementarVotos();
                return true;
            }
        }
        return false;
    }

    public void mostrarResultados() {
        System.out.println("\n=== Resultados de la votación ===");
        for (Candidato c : candidatos) {
            System.out.println(c.getNombre() + ": " + c.getVotos() + " votos");
        }
    }
}
