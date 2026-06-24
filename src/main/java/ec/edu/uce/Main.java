package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.CuentaService;
import ec.edu.uce.application.service.TransferenciaService;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CuentaService cuentaService;

        @Inject
        private TransferenciaService transferenciaService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            /* Cuenta c1 = new Cuenta();
            c1.setNumeroCuenta("001");
            c1.setSaldo(new BigDecimal("1000"));

            Cuenta c2 = new Cuenta();
            c2.setNumeroCuenta("002");
            c2.setSaldo(new BigDecimal("500"));

            cuentaService.crear(c1);
            cuentaService.crear(c2); */

            transferenciaService.transferir(1, 2, new BigDecimal("200"));

            transferenciaService.transferir(2,1, new BigDecimal("10"));

            return 0;

        }

    }
    // .\mvnw.cmd quarkus:devciudadano

}
