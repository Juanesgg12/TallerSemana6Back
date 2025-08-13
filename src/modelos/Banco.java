package modelos;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<CuentaBancaria> cuentas = new ArrayList<>();

    public void abrirCuenta(CuentaBancaria c) {
        cuentas.add(c);
    }

    public void cerrarCuenta(String numeroDeCuenta) {
        cuentas.removeIf(c -> c.getNumeroDeCuenta().equals(numeroDeCuenta));
    }

    public double obtenerSaldo(String numeroDeCuenta) {
        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroDeCuenta().equals(numeroDeCuenta)) {
                return c.getSaldo();
            }
        }
        return -1;
    }
    public CuentaBancaria buscarCuenta(String numeroDeCuenta) {
        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroDeCuenta().equals(numeroDeCuenta)) {
                return c;
            }
        }
        return null;
    }
}


