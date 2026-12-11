package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.repository.TarjetaRepository;
import mx.taller.cuentas_api.service.TarjetaService;

@Service
public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository repository;

    public TarjetaServiceImpl(TarjetaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {
        validarLimite(limite);

        Tarjeta tarjeta = new Tarjeta(numero, tipo, limite);
        return repository.save(tarjeta);
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TarjetaNoEncontradaException(id));
    }

    @Override
    public List<Tarjeta> listar() {
        return repository.findAll();
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {
        Tarjeta tarjeta = buscarPorId(id);

        validarLimite(limite);

        tarjeta.actualizar(tipo, limite);

        return repository.save(tarjeta);
    }

    @Override
    public void eliminar(Long id) {
        Tarjeta tarjeta = buscarPorId(id);
        repository.delete(tarjeta);
    }

    private void validarLimite(BigDecimal limite) {
        if (limite == null || limite.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DatoInvalidoException(
                    "El limite debe ser mayor que cero");
        }
    }
}