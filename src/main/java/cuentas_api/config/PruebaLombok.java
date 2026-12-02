package cuentas_api.config;

import lombok.Getter;

@Getter
public class PruebaLombok {

    private String mensaje = "Lombok funciona";

    public String probar() {
        return getMensaje();
    }
}
