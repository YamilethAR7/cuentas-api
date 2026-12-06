package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class CuentaMontoTest {

    @Test
    void abonarIncrementaElSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        cuenta.abonar(new BigDecimal("25.00"));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("125.00")));
    }

    @Test
    void cargarRestaDelSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        cuenta.cargar(new BigDecimal("25.00"));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("75.00")));
    }
}