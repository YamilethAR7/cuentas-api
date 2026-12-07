package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsufienteException;
import mx.taller.cuentas_api.util.MontoUtil;
import mx.taller.cuentas_api.enums.EstatusCuenta;

public class Cuenta {

    private Long id;
    private String numero;
    private BigDecimal saldo;
    private String titular;
    private EstatusCuenta estatus = EstatusCuenta.ACTIVA;

    public Cuenta(String numero, String titular, BigDecimal saldo) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }

        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void abonar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsufienteException("El saldo es insuficiente");
        }

        saldo = saldo.subtract(monto);
    }

    public Long getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public EstatusCuenta getEstatus() {
        return estatus;
    }
}