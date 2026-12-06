package mx.taller.cuentas_api.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.MontoInvalidoException;

class MontoUtilTest {

    @Test
    void aceptaMontoPositivo() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("0.01")));
    }

    @Test
    void rechazaMontoNuloCeroYNegativo() {
        assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(null));
        assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(BigDecimal.ZERO));
        assertThrows(MontoInvalidoException.class, () -> MontoUtil.validarPositivo(new BigDecimal("-1.00")));
    }
}