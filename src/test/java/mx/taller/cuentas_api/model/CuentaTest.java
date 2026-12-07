package mx.taller.cuentas_api.model;


import java.math.BigDecimal;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;


import static org.junit.jupiter.api.Assertions.*;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
public class CuentaTest {


    @Test
    @DisplayName("Ciclo 1: crear cuenta")
    void crearCuenta() {
        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("1000.00")
        );


        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Rocio Juarez", cuenta.getTitular()),
            () -> assertEquals(new BigDecimal("1000.00"), cuenta.getSaldo()),
            () -> assertNull(cuenta.getId())
        );
    }


    @Test
    @DisplayName("Ciclo 2: titular vacio")
    void titularVacio() {
        assertThrows(
            DatoInvalidoException.class,
            () -> new Cuenta(
                "1000000000",
                "  ",
                new BigDecimal("1000.00")
            )
        );
    }


    @Test
    @DisplayName("Ciclo 2: titular nulo")
    void titularNulo() {
        assertThrows(
            DatoInvalidoException.class,
            () -> new Cuenta(
                "1000000000",
                null,
                new BigDecimal("1000.00")
            )
        );
    }
    @Test
@DisplayName("Ciclo 3: saldo inicial negativo")
void saldoInicialNegativo() {
    assertThrows(
        MontoInvalidoException.class,
        () -> new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("-100.00")
        )
    );
}
@Test
@DisplayName("Ciclo 4: abonar incrementa el saldo")
void abonarIncrementaSaldo() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.abonar(new BigDecimal("50.00"));


    assertEquals(
        new BigDecimal("150.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 5: abonar cero no esta permitido")
void abonarCero() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        MontoInvalidoException.class,
        () -> cuenta.abonar(BigDecimal.ZERO)
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}


@Test
@DisplayName("Ciclo 5: abonar monto negativo")
void abonarNegativo() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        MontoInvalidoException.class,
        () -> cuenta.abonar(new BigDecimal("-50.00"))
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 6: cargar disminuye el saldo")
void cargarDisminuyeSaldo() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.cargar(new BigDecimal("30.00"));


    assertEquals(
        new BigDecimal("70.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 7: cargar cero no esta permitido")
void cargarCero() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        MontoInvalidoException.class,
        () -> cuenta.cargar(BigDecimal.ZERO)
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}


@Test
@DisplayName("Ciclo 7: cargar monto negativo")
void cargarNegativo() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        MontoInvalidoException.class,
        () -> cuenta.cargar(new BigDecimal("-30.00"))
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 8 R3: cargar con saldo insuficiente")
void cargarSaldoInsuficiente() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        SaldoInsuficienteException.class,
        () -> cuenta.cargar(new BigDecimal("100.01"))
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 9: toda cuenta nueva nace activa")
void cuentaNuevaActiva() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertEquals(
        EstatusCuenta.ACTIVA,
        cuenta.getEstatus()
    );
}
@Test
@DisplayName("Ciclo 10: bloquear cuenta")
void bloquearCuenta() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.bloquear();


    assertEquals(
        EstatusCuenta.BLOQUEADA,
        cuenta.getEstatus()
    );
}
@Test
@DisplayName("Ciclo 11: desbloquear cuenta")
void desbloquearCuenta() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.bloquear();
    cuenta.desbloquear();


    assertEquals(
        EstatusCuenta.ACTIVA,
        cuenta.getEstatus()
    );
}
@Test
@DisplayName("Ciclo 12: cuenta bloqueada no acepta abonos")
void abonarCuentaBloqueada() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.bloquear();


    assertThrows(
        CuentaBloqueadaException.class,
        () -> cuenta.abonar(new BigDecimal("50.00"))
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 13: cuenta bloqueada no acepta cargos")
void cargarCuentaBloqueada() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.bloquear();


    assertThrows(
        CuentaBloqueadaException.class,
        () -> cuenta.cargar(new BigDecimal("30.00"))
    );


    assertEquals(
        new BigDecimal("100.00"),
        cuenta.getSaldo()
    );
}
@Test
@DisplayName("Ciclo 14: actualizar titular")
void actualizarTitular() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    cuenta.actualizarTitular("Ana María López");


    assertEquals(
        "Ana María López",
        cuenta.getTitular()
    );
}
@Test
@DisplayName("Ciclo 15 R1: actualizar titular vacio")
void actualizarTitularVacio() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        DatoInvalidoException.class,
        () -> cuenta.actualizarTitular("  ")
    );


    assertEquals("Rocio Juarez", cuenta.getTitular());
}


@Test
@DisplayName("Ciclo 15 R1: actualizar titular nulo")
void actualizarTitularNulo() {


    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Rocio Juarez",
        new BigDecimal("100.00")
    );


    assertThrows(
        DatoInvalidoException.class,
        () -> cuenta.actualizarTitular(null)
    );


    assertEquals("Rocio Juarez", cuenta.getTitular());
}
}