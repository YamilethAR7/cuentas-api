package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import cuentas_api.service.NumeroCuentasService;
import mx.taller.cuentas_api.exception.RecursoNoEncontradoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.CuentaService;

@Service
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository repository;
    private final NumeroCuentasService numeroService;

    public CuentaServiceImpl(
            CuentaRepository repository,
            NumeroCuentasService numeroService) {

        this.repository = repository;
        this.numeroService = numeroService;
    }

    @Override
    public Cuenta abrir(String titular, BigDecimal saldoInicial) {

        String numero = numeroService.siguiente();

        Cuenta cuenta = new Cuenta(numero, titular, saldoInicial);

        return repository.save(cuenta);
    }

    @Override
    public Cuenta consultar(Long id) {
        return repository.findById(id).orElseThrow(
            () -> new RecursoNoEncontradoException(
                "Cuenta no encontrada: " + id
            )
        );
    }

    @Override
    public List<Cuenta> listar() {
        return repository.findAll();
    }

    @Override
    public Cuenta actualizarTitular(Long id, String titular) {
        Cuenta cuenta = consultar(id);
        cuenta.actualizarTitular(titular);
        return repository.save(cuenta);
    }

    @Override
    public void cerrar(Long id) {

        Cuenta cuenta = consultar(id);

        if (cuenta.getSaldo().compareTo(BigDecimal.ZERO) != 0) {
            throw new ReglaNegocioException(
                "No se puede cerrar una cuenta con saldo"
            );
        }

        repository.deleteById(id);
    }
}