package ec.edu.uce;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.VehiculoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Vehiculo;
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
        private CiudadanoService ciudadanoService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            Ciudadano ciudadano = new Ciudadano();
            ciudadano.setNombre("Ruben");
            ciudadano.setFechaNacimiento(LocalDateTime.of(2002, 10, 10, 0, 0));

            Vehiculo v1 = new Vehiculo();
            v1.setMarca("Toyota");
            v1.setModelo("Yaris");

            Vehiculo v2 = new Vehiculo();
            v2.setMarca("Chevrolet");
            v2.setModelo("Camaro");
            List<Vehiculo> vehiculo = new ArrayList<>();

            vehiculo.add(v1);
            vehiculo.add(v2);
            ciudadano.setVehiculos(vehiculo);
            ciudadanoService.insertar(ciudadano);

            Quarkus.waitForExit();
            return 0;

        }

    }
    // .\mvnw.cmd quarkus:dev

}
