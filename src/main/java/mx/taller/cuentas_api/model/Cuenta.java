package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsufienteException;

public class Cuenta {

    private Long id;
    private String numero;
    private BigDecimal saldo;
    private String titular;

    public Cuenta(String numero, String titular, BigDecimal saldo) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }

        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void cargar(BigDecimal monto) {
        if (monto == null) {
            throw new IllegalArgumentException("El monto no puede ser nulo");
        }

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }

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
}
