package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import cuentas_api.service.impl.NumeroCuentaServiceImpl;
import mx.taller.cuentas_api.exception.RecursoNoEncontradoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaInMemoryRepository;

class CuentaServiceImplTest {

    @Test
    void debeAbrirCuenta() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        Cuenta cuenta = servicio.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        assertNotNull(cuenta);
        assertNotNull(cuenta.getId());
        assertEquals("Ana López", cuenta.getTitular());
        assertEquals(new BigDecimal("100.00"), cuenta.getSaldo());
    }

    @Test
    void debeConsultarCuenta() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        Cuenta creada = servicio.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta encontrada = servicio.consultar(creada.getId());

        assertEquals(creada.getId(), encontrada.getId());
        assertEquals("Ana López", encontrada.getTitular());
    }

    @Test
    void debeListarCuentas() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        servicio.abrir("Ana López", new BigDecimal("100.00"));
        servicio.abrir("María García", new BigDecimal("200.00"));

        assertEquals(2, servicio.listar().size());
    }

    @Test
    void debeActualizarTitular() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        Cuenta creada = servicio.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta actualizada = servicio.actualizarTitular(
            creada.getId(),
            "Ana García"
        );

        assertEquals("Ana García", actualizada.getTitular());
        assertEquals(creada.getId(), actualizada.getId());
        assertEquals(new BigDecimal("100.00"), actualizada.getSaldo());
    }

    @Test
    void debeCerrarCuentaSinSaldo() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        Cuenta creada = servicio.abrir(
            "Ana López",
            BigDecimal.ZERO
        );

        servicio.cerrar(creada.getId());

        assertTrue(servicio.listar().isEmpty());
    }

    @Test
    void noDebeCerrarCuentaConSaldo() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        Cuenta cuenta = servicio.abrir(
            "Ana López",
            new BigDecimal("500.00")
        );

        assertThrows(
            ReglaNegocioException.class,
            () -> servicio.cerrar(cuenta.getId())
        );

        assertEquals(1, servicio.listar().size());
    }

    @Test
    void noDebeConsultarCuentaInexistente() {

        CuentaServiceImpl servicio = new CuentaServiceImpl(
            new CuentaInMemoryRepository(),
            new NumeroCuentaServiceImpl()
        );

        assertThrows(
            RecursoNoEncontradoException.class,
            () -> servicio.consultar(999L)
        );
    }
}