package cuentas_api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

import cuentas_api.service.NumeroCuentasService;

@Slf4j
@Component
public class InicioRunner implements CommandLineRunner {

    private final NumeroCuentasService numeroCuentaService;

    public InicioRunner(NumeroCuentasService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Override
    public void run(String... args) throws Exception {
        log.debug("Iniciando la aplicación...");
        log.debug("Siguiente número " + numeroCuentaService.siguiente());
    }
}
