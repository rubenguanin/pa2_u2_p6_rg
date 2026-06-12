package ec.edu.uce;


import ec.edu.uce.application.service.VehiculoService;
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
        private VehiculoService vehiculoService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            Vehiculo vehiculo = new Vehiculo();

            vehiculo.setMarca("Toyota");
            vehiculo.setModelo("Yaris");

            vehiculoService.crearVehiculo(vehiculo); 


            Quarkus.waitForExit();
            return 0;

        }

    }
    // .\mvnw.cmd quarkus:dev

}
