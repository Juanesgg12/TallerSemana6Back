
package modelos;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contacto> contactos = new ArrayList<>();

    public void agregarContacto(Contacto c) {
        contactos.add(c);
    }

    public Contacto buscarContacto(String nombre) {
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public void eliminarContacto(String nombre) {
        contactos.removeIf(c -> c.getNombre().equalsIgnoreCase(nombre));
    }

    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos.");
        } else {
            contactos.forEach(System.out::println);
        }
    }
}
