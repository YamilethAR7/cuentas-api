package cuentas_api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InicioRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        System.out.println("Aplicación iniciada correctamente");
    }
}