package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import lombok.Getter;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.util.MontoUtil;
import mx.taller.cuentas_api.enums.EstatusCuenta;

@Getter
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

        if (saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }

        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void abonar(BigDecimal monto) {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }

        MontoUtil.validarPositivo(monto);
        saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }

        MontoUtil.validarPositivo(monto);

        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }

        saldo = saldo.subtract(monto);
    }

    public void bloquear() {
        estatus = EstatusCuenta.BLOQUEADA;
    }

    public void desbloquear() {
        estatus = EstatusCuenta.ACTIVA;
    }
}