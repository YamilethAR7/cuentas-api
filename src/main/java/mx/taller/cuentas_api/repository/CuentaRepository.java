package mx.taller.cuentas_api.repository;

import java.util.List;
import java.util.Optional;

import mx.taller.cuentas_api.model.Cuenta;

public interface CuentaRepository {

    Cuenta save(Cuenta cuenta);

    Optional<Cuenta> findById(Long id);

    List<Cuenta> findAll();

    void deleteById(Long id);
}