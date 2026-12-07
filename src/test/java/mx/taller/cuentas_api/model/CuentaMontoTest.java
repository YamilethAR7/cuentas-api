package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.MontoInvalidoException;

class CuentaMontoTest {

    @Test
    void abonarIncrementaElSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        cuenta.abonar(new BigDecimal("50.00"));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("150.00")));
    }

    @Test
    void abonarMontoInvalidoNoModificaElSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        assertAll(
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(new BigDecimal("-1.00"))),
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(null)),
            () -> assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")))
        );
    }

    @Test
    void cargarRestaDelSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        cuenta.cargar(new BigDecimal("30.00"));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("70.00")));
    }

    @Test
    void cargarMontoInvalidoNoModificaElSaldo() {
        Cuenta cuenta = new Cuenta("1000000", "Rocio Juarez", new BigDecimal("100.00"));

        assertAll(
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(new BigDecimal("-1.00"))),
            () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(null)),
            () -> assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")))
        );
    }
}