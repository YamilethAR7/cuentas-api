package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cuentas_api.service.impl.NumeroCuentaServiceImpl;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl servicio;

    @BeforeEach
    void setUp() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void siguienteDevuelveElNumeroInicial() {
        assertEquals("100000000", servicio.siguiente());
    }

    @Test
    void siguienteIncrementaElNumeroEnCadaLlamada() {
        assertEquals("100000000", servicio.siguiente());
        assertEquals("100000001", servicio.siguiente());
    }
}