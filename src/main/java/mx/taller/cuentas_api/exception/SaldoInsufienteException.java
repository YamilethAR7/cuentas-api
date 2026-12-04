package mx.taller.cuentas_api.exception;

public class SaldoInsufienteException extends RuntimeException {

    public SaldoInsufienteException(String mensaje) {
        super(mensaje);
    }
}

