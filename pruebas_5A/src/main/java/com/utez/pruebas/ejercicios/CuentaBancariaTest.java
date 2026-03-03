package com.utez.pruebas.ejercicios;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {



    @Test
    void constructor_creacionExitosa() {
        CuentaBancaria cuenta = new CuentaBancaria("Juan Pérez", 500.0);

        assertEquals("Juan Pérez", cuenta.getTitular());
        assertEquals(500.0, cuenta.getSaldo(), 0.000001);
        assertTrue(cuenta.isActiva());
    }

    @Test
    void constructor_titularNulo_lanzaIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new CuentaBancaria(null, 100.0);
        });
        assertEquals("El titular no puede estar vacío", ex.getMessage());
    }

    @Test
    void constructor_titularVacio_lanzaIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new CuentaBancaria("", 100.0);
        });
        assertEquals("El titular no puede estar vacío", ex.getMessage());
    }

    @Test
    void constructor_titularConEspacios_lanzaIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new CuentaBancaria("   ", 100.0);
        });
        assertEquals("El titular no puede estar vacío", ex.getMessage());
    }

    @Test
    void constructor_saldoInicialNegativo_lanzaIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new CuentaBancaria("Juan Pérez", -1.0);
        });
        assertEquals("El saldo inicial no puede ser negativo", ex.getMessage());
    }



    @Test
    void depositar_montoValido_actualizaSaldo() {
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100.0);

        cuenta.depositar(50.0);

        assertEquals(150.0, cuenta.getSaldo(), 0.000001);
        assertTrue(cuenta.isActiva());
    }

    @Test
    void depositar_montoCero_lanzaIllegalArgumentException() {
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.depositar(0.0);
        });
        assertEquals("El monto a depositar debe ser mayor a cero", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001); // no cambia
    }

    @Test
    void depositar_montoNegativo_lanzaIllegalArgumentException() {
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.depositar(-10.0);
        });
        assertEquals("El monto a depositar debe ser mayor a cero", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001); // no cambia
    }

    @Test
    void depositar_cuentaInactiva_lanzaIllegalStateException() {
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100.0);
        cuenta.desactivar();

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> {
            cuenta.depositar(50.0);
        });
        assertEquals("La cuenta está inactiva", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001);
        assertFalse(cuenta.isActiva());
    }


    @Test
    void retirar_montoValidoParcial_actualizaSaldo() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);

        cuenta.retirar(50.0);

        assertEquals(50.0, cuenta.getSaldo(), 0.000001);
        assertTrue(cuenta.isActiva());
    }

    @Test
    void retirar_montoValido_dejaSaldoEnCero() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);

        cuenta.retirar(100.0);

        assertEquals(0.0, cuenta.getSaldo(), 0.000001);
        assertTrue(cuenta.isActiva());
    }

    @Test
    void retirar_montoMayorAlSaldo_lanzaIllegalArgumentException() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(150.0);
        });
        assertEquals("Saldo insuficiente", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001); // no cambia
    }

    @Test
    void retirar_montoCero_lanzaIllegalArgumentException() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(0.0);
        });
        assertEquals("El monto a retirar debe ser mayor a cero", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001);
    }

    @Test
    void retirar_montoNegativo_lanzaIllegalArgumentException() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(-1.0);
        });
        assertEquals("El monto a retirar debe ser mayor a cero", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001);
    }

    @Test
    void retirar_cuentaInactiva_lanzaIllegalStateException() {
        CuentaBancaria cuenta = new CuentaBancaria("Luis", 100.0);
        cuenta.desactivar();

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> {
            cuenta.retirar(10.0);
        });
        assertEquals("La cuenta está inactiva", ex.getMessage());
        assertEquals(100.0, cuenta.getSaldo(), 0.000001);
        assertFalse(cuenta.isActiva());
    }



    @Test
    void desactivar_cuentaActiva_pasaAInactiva() {
        CuentaBancaria cuenta = new CuentaBancaria("Marta", 200.0);

        assertTrue(cuenta.isActiva());
        cuenta.desactivar();
        assertFalse(cuenta.isActiva());
    }

    @Test
    void desactivar_cuentaYaInactiva_noLanzaError() {
        CuentaBancaria cuenta = new CuentaBancaria("Marta", 200.0);

        cuenta.desactivar();
        assertFalse(cuenta.isActiva());

        assertDoesNotThrow(cuenta::desactivar);
        assertFalse(cuenta.isActiva());
    }

    @Test
    void operarDespuesDeDesactivar_lanzaIllegalStateException() {
        CuentaBancaria cuenta = new CuentaBancaria("Marta", 200.0);
        cuenta.desactivar();

        IllegalStateException ex1 = assertThrows(IllegalStateException.class, () -> cuenta.depositar(10.0));
        assertEquals("La cuenta está inactiva", ex1.getMessage());

        IllegalStateException ex2 = assertThrows(IllegalStateException.class, () -> cuenta.retirar(10.0));
        assertEquals("La cuenta está inactiva", ex2.getMessage());
    }
}