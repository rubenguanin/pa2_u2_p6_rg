package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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
        private EmpleadoService empleadoService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            Ciudadano ciudadano = new Ciudadano();
            ciudadano.setNombre("ALE");
            ciudadano.setFechaNacimiento(LocalDateTime.of(2002, 5, 10, 0, 0));

            // Shift+ALt+A

            Empleado empleado = new Empleado();
            empleado.setSalario(null);
            empleado.setFechaIngreso(LocalDateTime.of(2026, 5, 10, 0, 0));
            empleado.setCiudadano(ciudadano);

            empleadoService.insertar(empleado);

            Quarkus.waitForExit();
            return 0;

        }

    }
    // .\mvnw.cmd quarkus:devciudadano

}
