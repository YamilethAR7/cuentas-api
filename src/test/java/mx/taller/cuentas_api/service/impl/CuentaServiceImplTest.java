package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.model.Cuenta;

import static org.junit.jupiter.api.Assertions.*;

class CuentaServiceImplTest {

    @Test
    void debeAbrirCuenta() {

        CuentaServiceImpl servicio = new CuentaServiceImpl();

        Cuenta cuenta = servicio.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        assertNotNull(cuenta);
        assertNotNull(cuenta.getId());
        assertEquals("Ana López", cuenta.getTitular());
        assertEquals(new BigDecimal("100.00"), cuenta.getSaldo());
    }
}