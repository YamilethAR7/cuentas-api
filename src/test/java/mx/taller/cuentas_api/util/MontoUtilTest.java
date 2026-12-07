package mx.taller.cuentas_api.util;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;

class MontoUtilTest {

    @Test
    @DisplayName("Acepta un monto positivo")
    void aceptaMontoPositivo() {
        assertDoesNotThrow(
            () -> MontoUtil.validarPositivo(new BigDecimal("0.01"))
        );
    }

    @Test
    @DisplayName("Rechaza montos nulos, cero y negativos")
    void rechazaMontoNuloCeroYNegativo() {
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(null)
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(new BigDecimal("-1.00"))
            )
        );
    }

    @Test
    @DisplayName("Las excepciones de datos y montos inválidos son reglas de negocio")
    void montoInvalidoEsDatoInvalido() {
        assertAll(
            () -> assertInstanceOf(
                DatoInvalidoException.class,
                new MontoInvalidoException("Monto inválido")
            ),
            () -> assertInstanceOf(
                ReglaNegocioException.class,
                new DatoInvalidoException("Dato inválido")
            ),
            () -> assertInstanceOf(
                ReglaNegocioException.class,
                new MontoInvalidoException("Monto inválido")
            )
        );
    }
}