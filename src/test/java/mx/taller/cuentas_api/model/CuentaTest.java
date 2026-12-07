package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsufienteException;
import mx.taller.cuentas_api.enums.EstatusCuenta;

public class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void preparar() {
        cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );
    }

    @Test
    @DisplayName("Ciclo 1: guarda número, titular, saldo inicial y nace sin id")
    public void crearCuenta() {
        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00"))),
            () -> assertNull(cuenta.getId())
        );
    }

    @Test
@DisplayName("Ciclo 2 R1: el titular vacío o nulo es inválido")
void titularEsObligatorio() {
    assertAll(
        () -> assertThrows(
            DatoInvalidoException.class,
            () -> new Cuenta("1000000000", "",
                new BigDecimal("100.00"))
        ),
        () -> assertThrows(
            DatoInvalidoException.class,
            () -> new Cuenta("1000000000", "  ",
                new BigDecimal("100.00"))
        ),
        () -> assertThrows(
            DatoInvalidoException.class,
            () -> new Cuenta("1000000000", null,
                new BigDecimal("100.00"))
        )
    );
}
    @Test
    @DisplayName("Ciclo 8 R3: saldo insuficiente")
    public void cargarMasQueElSaldoInsuficiente() {
        assertThrows(
            SaldoInsufienteException.class,
            () -> cuenta.cargar(new BigDecimal("100.01"))
        );

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 9: toda cuenta nace activa")
    void cuentaNaceActiva() {
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }
}