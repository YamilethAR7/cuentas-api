package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CuentaRequestDto {
    private String titular;
    private BigDecimal saldoInicial;
}