package mx.taller.cuentas_api.dto;

import lombok.Getter;

@Getter
public class ErrorDto {

    private final String codigo;
    private final String mensaje;

    public ErrorDto(String codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public static String codigoDe(Exception ex) {
        return ex.getClass().getSimpleName()
                .replace("Exception", "")
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toUpperCase();
    }
}