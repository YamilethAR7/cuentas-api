package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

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
        Tarjeta tarjeta = new Tarjeta(numero, tipo, limite);
        return repository.save(tarjeta);
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return null;
    }

    @Override
    public List<Tarjeta> listar() {
        return null;
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {
        return null;
    }

    @Override
    public void eliminar(Long id) {
    }
}