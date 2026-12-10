package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import cuentas_api.service.impl.NumeroCuentaServiceImpl;
import mx.taller.cuentas_api.exception.RecursoNoEncontradoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;

class CuentaServiceImplTest {

    private CuentaRepository repositorioMock() {
        CuentaRepository repository = mock(CuentaRepository.class);

        when(repository.save(any(Cuenta.class))).thenAnswer(invocation -> {
            Cuenta cuenta = invocation.getArgument(0);
            if (cuenta.getId() == null) {
                cuenta.setId(1L);
            }
            return cuenta;
        });

        return repository;
    }

    @Test
    void debeAbrirCuenta() {
        CuentaRepository repository = repositorioMock();
        CuentaServiceImpl servicio =
                new CuentaServiceImpl(repository, new NumeroCuentaServiceImpl());

        Cuenta cuenta = servicio.abrir("Ana López", new BigDecimal("100.00"));

        assertNotNull(cuenta.getId());
        assertEquals("Ana López", cuenta.getTitular());
        assertEquals(new BigDecimal("100.00"), cuenta.getSaldo());
        verify(repository).save(any(Cuenta.class));
    }

    @Test
    void debeConsultarCuenta() {
        CuentaRepository repository = repositorioMock();
        Cuenta cuenta = new Cuenta("100000001", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta encontrada = new CuentaServiceImpl(
                repository, new NumeroCuentaServiceImpl()).consultar(1L);

        assertEquals(1L, encontrada.getId());
        assertEquals("Ana López", encontrada.getTitular());
    }

    @Test
    void debeListarCuentas() {
        CuentaRepository repository = repositorioMock();
        when(repository.findAll()).thenReturn(List.of(
                new Cuenta("100000001", "Ana López", new BigDecimal("100.00")),
                new Cuenta("100000002", "María García", new BigDecimal("200.00"))
        ));

        List<Cuenta> cuentas = new CuentaServiceImpl(
                repository, new NumeroCuentaServiceImpl()).listar();

        assertEquals(2, cuentas.size());
    }

    @Test
    void debeActualizarTitular() {
        CuentaRepository repository = repositorioMock();
        Cuenta cuenta = new Cuenta("100000001", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta actualizada = new CuentaServiceImpl(
                repository, new NumeroCuentaServiceImpl())
                .actualizarTitular(1L, "Ana García");

        assertEquals("Ana García", actualizada.getTitular());
        assertEquals(new BigDecimal("100.00"), actualizada.getSaldo());
        verify(repository).save(cuenta);
    }

    @Test
    void debeCerrarCuentaSinSaldo() {
        CuentaRepository repository = repositorioMock();
        Cuenta cuenta = new Cuenta("100000001", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(cuenta));

        new CuentaServiceImpl(repository, new NumeroCuentaServiceImpl()).cerrar(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void noDebeCerrarCuentaConSaldo() {
        CuentaRepository repository = repositorioMock();
        Cuenta cuenta = new Cuenta("100000001", "Ana López", new BigDecimal("500.00"));
        cuenta.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertThrows(
                ReglaNegocioException.class,
                () -> new CuentaServiceImpl(repository, new NumeroCuentaServiceImpl())
                        .cerrar(1L)
        );

        verify(repository, never()).deleteById(1L);
    }

    @Test
    void noDebeConsultarCuentaInexistente() {
        CuentaRepository repository = repositorioMock();
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(
                RecursoNoEncontradoException.class,
                () -> new CuentaServiceImpl(repository, new NumeroCuentaServiceImpl())
                        .consultar(999L)
        );
    }
}