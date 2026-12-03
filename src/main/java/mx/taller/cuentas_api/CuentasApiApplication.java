
package mx.taller.cuentas_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "mx.taller.cuentas_api",
    "cuentas_api"
})
public class CuentasApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CuentasApiApplication.class, args);
    }
}
