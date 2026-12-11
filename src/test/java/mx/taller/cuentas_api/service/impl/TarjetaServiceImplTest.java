package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.repository.TarjetaRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarjetaServiceImplTest {

    @Mock
    private TarjetaRepository repository;

    @InjectMocks
    private TarjetaServiceImpl service;

    @Test
    void crearTarjetaCorrectamente() {

        when(repository.save(any(Tarjeta.class)))
                .thenAnswer(invocation -> {
                    Tarjeta tarjeta = invocation.getArgument(0);
                    tarjeta.setId(1L);
                    return tarjeta;
                });

        Tarjeta resultado = service.crear(
                "4000123412341234",
                "CREDITO",
                new BigDecimal("5000.00"));

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("4000123412341234", resultado.getNumero());
        assertEquals("CREDITO", resultado.getTipo());
        assertEquals(new BigDecimal("5000.00"), resultado.getLimite());

        verify(repository).save(any(Tarjeta.class));
    }

    @Test
    void crearTarjetaConLimiteCero() {

        assertThrows(DatoInvalidoException.class, () ->
                service.crear(
                        "4000123412341234",
                        "CREDITO",
                        BigDecimal.ZERO));

        verify(repository, never()).save(any(Tarjeta.class));
    }

    @Test
    void buscarTarjetaPorIdCorrectamente() {

        Tarjeta tarjeta = new Tarjeta(
                "4000123412341234",
                "CREDITO",
                new BigDecimal("5000.00"));

        tarjeta.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(tarjeta));

        Tarjeta resultado = service.buscarPorId(1L);

        assertNotNull(resultado);
        assertSame(tarjeta, resultado);
        assertEquals(1L, resultado.getId());

        verify(repository).findById(1L);
    }

    @Test
    void buscarTarjetaPorIdNoEncontrada() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(TarjetaNoEncontradaException.class,
                () -> service.buscarPorId(99L));

        verify(repository).findById(99L);
    }
}