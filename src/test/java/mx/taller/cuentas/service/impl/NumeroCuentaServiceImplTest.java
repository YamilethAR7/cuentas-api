package mx.taller.cuentas.service.impl;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
    void debeGenerarNumeroDeNueveDigitos() {
        String numero = servicio.siguiente();


        assertTrue(numero.matches("\\d{9}"));
    }


    @Test
    void debeGenerarNumerosDistintosYConsecutivos() {
        String primero = servicio.siguiente();
        String segundo = servicio.siguiente();


        assertNotEquals(primero, segundo);


        assertEquals(
            Long.parseLong(primero) + 1,
            Long.parseLong(segundo)
        );
    }
}
//aplicar las 3A para poder pasar este paso//