package modelos;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro.getTitulo());
    }

    public void buscarLibrosPorAutor(String autor) {
        boolean encontrado = false;
        System.out.println("Libros de " + autor + ":");
        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                System.out.println("- " + libro);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("❌ No se encontraron libros de este autor.");
        }
    }

    public void buscarLibrosPorAnio(int anio) {
        boolean encontrado = false;
        System.out.println("Libros publicados en " + anio + ":");
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                System.out.println("- " + libro);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron libros de este año.");
        }
    }
}
