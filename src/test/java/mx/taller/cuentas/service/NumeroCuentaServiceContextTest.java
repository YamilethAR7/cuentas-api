package mx.taller.cuentas.service;


import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import cuentas_api.service.NumeroCuentasService;
import cuentas_api.service.impl.NumeroCuentaServiceImpl;
import mx.taller.cuentas_api.CuentasApiApplication;


@SpringBootTest(classes = CuentasApiApplication.class)
class NumeroCuentaServiceContextTest {


    private final NumeroCuentasService servicio;


    @Autowired
    public NumeroCuentaServiceContextTest(NumeroCuentasService servicio) {
        this.servicio = servicio;
    }


    @Test
    void debeExistirBeanDelServicio() {
        assertNotNull(servicio);


        assertInstanceOf(
            NumeroCuentaServiceImpl.class,
            servicio
        );
    }


    @Test
    void debeGenerarNumeroDeNueveDigitos() {
        String numero = servicio.siguiente();


        assertTrue(numero.matches("\\d{9}"));
    }
}