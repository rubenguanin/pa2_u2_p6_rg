package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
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
        private ProfesorService profesorService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            Profesor profesor = new Profesor();
            profesor.setNombre("Ruben");
            profesor.setApellido("Guanin");
            profesor.setEmail("ra@gmail.com");
            profesorService.guardar(profesor);
           
            System.out.println(profesorService.buscar(1));

            Profesor profesor1 = profesorService.buscar(1);

            profesor1.setNombre("Ruben");

            profesorService.actualizar(1, profesor1);

            System.out.println(profesorService.buscar(1));

            Profesor profesorActualizar = profesorService.buscar(3);

            profesorActualizar.setApellido("Lomas");

            profesorService.actualizar(3, profesorActualizar);

            //profesorService.eliminar(2);



            System.out.println(profesorService.listar());
            System.out.println("----------------");

            System.out.println(profesorService.buscarPorNombre("Ruben"));

            System.out.println("----------------");

            System.out.println(profesorService.buscarPorEmail("ra@gmail.com"));

            return 0;
        }

    }
    // .\mvnw.cmd quarkus:dev

}
