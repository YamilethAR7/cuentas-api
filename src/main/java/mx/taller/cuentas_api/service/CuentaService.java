package mx.taller.cuentas_api.service;

import java.math.BigDecimal;
import java.util.List;

import mx.taller.cuentas_api.model.Cuenta;

public interface CuentaService {

    Cuenta abrir(String titular, BigDecimal saldoInicial);

    Cuenta consultar(Long id);

    List<Cuenta> listar();

    Cuenta actualizarTitular(Long id, String titular);

    void cerrar(Long id);
}