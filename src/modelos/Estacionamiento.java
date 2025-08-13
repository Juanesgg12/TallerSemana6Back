package modelos;

public class Estacionamiento {
    private Vehiculo[] plazas;
    private int capacidad;

    public Estacionamiento(int capacidad) {
        this.capacidad = capacidad;
        this.plazas = new Vehiculo[capacidad];
    }

    public boolean parquearVehiculo(Vehiculo vehiculo) {
        for (int i = 0; i < capacidad; i++) {
            if (plazas[i] == null) {
                plazas[i] = vehiculo;
                System.out.println("Vehículo parqueado en plaza " + (i + 1));
                return true;
            }
        }
        System.out.println("No hay plazas disponibles.");
        return false;
    }

    public boolean retirarVehiculo(String matricula) {
        for (int i = 0; i < capacidad; i++) {
            if (plazas[i] != null && plazas[i].getMatricula().equalsIgnoreCase(matricula)) {
                plazas[i] = null;
                System.out.println("Vehículo con matrícula " + matricula + " retirado.");
                return true;
            }
        }
        System.out.println("Vehículo no encontrado.");
        return false;
    }

    public int getPlazasDisponibles() {
        int libres = 0;
        for (Vehiculo v : plazas) {
            if (v == null) libres++;
        }
        return libres;
    }

    public void mostrarVehiculos() {
        System.out.println("Vehículos estacionados:");
        boolean hayVehiculos = false;
        for (int i = 0; i < capacidad; i++) {
            if (plazas[i] != null) {
                System.out.println("Plaza " + (i + 1) + ": " + plazas[i]);
                hayVehiculos = true;
            }
        }
        if (!hayVehiculos) {
            System.out.println("No hay vehículos estacionados.");
        }
    }
}


