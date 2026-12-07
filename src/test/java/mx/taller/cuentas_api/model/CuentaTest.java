package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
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

    private void assertSaldo(String esperado) {
        assertEquals(
            0,
            cuenta.getSaldo().compareTo(new BigDecimal(esperado))
        );
    }

    @Test
    @DisplayName("La cuenta guarda sus datos iniciales y nace sin id")
    void crearCuenta() {
        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertSaldo("100.00"),
            () -> assertNull(cuenta.getId())
        );
    }

    @Test
    @DisplayName("El titular vacío o nulo es inválido")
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
    @DisplayName("El saldo inicial no puede ser negativo")
    void saldoInicialNegativoEsInvalido() {
        assertThrows(
            MontoInvalidoException.class,
            () -> new Cuenta(
                "1000000000",
                "Ana López",
                new BigDecimal("-1.00")
            )
        );
    }

    @Test
    @DisplayName("Un abono incrementa el saldo")
    void abonarIncrementaElSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));

        assertSaldo("150.00");
    }

    @Test
    @DisplayName("Un abono inválido no modifica el saldo")
    void abonarMontoInvalidoNoModificaElSaldo() {
        assertAll(
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.abonar(BigDecimal.ZERO)
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.abonar(new BigDecimal("-1.00"))
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.abonar(null)
                );
                assertSaldo("100.00");
            }
        );
    }

    @Test
    @DisplayName("Un cargo disminuye el saldo")
    void cargarRestaDelSaldo() {
        cuenta.cargar(new BigDecimal("30.00"));

        assertSaldo("70.00");
    }

    @Test
    @DisplayName("Un cargo inválido no modifica el saldo")
    void cargarMontoInvalidoNoModificaElSaldo() {
        assertAll(
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.cargar(BigDecimal.ZERO)
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.cargar(new BigDecimal("-1.00"))
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.cargar(null)
                );
                assertSaldo("100.00");
            }
        );
    }

    @Test
    @DisplayName("Un cargo superior al saldo es rechazado y no modifica el saldo")
    void cargarMasQueElSaldoInsuficiente() {
        assertAll(
            () -> assertThrowsExactly(
                SaldoInsuficienteException.class,
                () -> cuenta.cargar(new BigDecimal("100.01"))
            ),
            () -> assertSaldo("100.00")
        );
    }

    @Test
    @DisplayName("Toda cuenta nueva nace activa")
    void cuentaNaceActiva() {
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Al bloquear una cuenta su estatus cambia a bloqueada")
    void bloquearCuenta() {
        cuenta.bloquear();

        assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Al desbloquear una cuenta su estatus cambia a activa")
    void desbloquearCuenta() {
        cuenta.bloquear();
        cuenta.desbloquear();

        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Una cuenta bloqueada no acepta abonos y conserva su saldo")
    void cuentaBloqueadaNoAceptaAbonos() {
        cuenta.bloquear();

        assertAll(
            () -> assertThrows(
                CuentaBloqueadaException.class,
                () -> cuenta.abonar(new BigDecimal("50.00"))
            ),
            () -> assertSaldo("100.00")
        );
    }

    @Test
    @DisplayName("Una cuenta bloqueada no acepta cargos y conserva su saldo")
    void cuentaBloqueadaNoAceptaCargos() {
        cuenta.bloquear();

        assertAll(
            () -> assertThrows(
                CuentaBloqueadaException.class,
                () -> cuenta.cargar(new BigDecimal("30.00"))
            ),
            () -> assertSaldo("100.00")
        );
    }
}