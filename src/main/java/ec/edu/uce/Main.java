package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Ruben");
            estudiante.setApellido("GUanin");
            estudiante.setFechaNacimiento(LocalDate.of(2002, 12, 17));
            estudiante.setGenero("H");
            estudianteService.guardar(estudiante);

            System.out.println(estudianteService.buscar(1));

            Estudiante estudiante1 = estudianteService.buscar(1);

            estudiante1.setGenero("Masculino");

            estudianteService.actualizar(1, estudiante1);

            System.out.println(estudianteService.buscar(1));

            Estudiante estudianteActualizar = estudianteService.buscar(3);

            estudianteActualizar.setApellido("Lomas");

            estudianteService.actualizar(3, estudianteActualizar);

            // qestudianteService.eliminar(2);

            System.out.println(estudianteService.listar());
            System.out.println("----------------");

            System.out.println(estudianteService.buscarPorNombre("Ruben"));

            System.out.println("----------------");

            System.out.println(estudianteService.buscarPorCedula("1725509085"));
            // System.out.println(estudianteService.buscarPorCedula("1725509089"));

            return 0;

        }

    }
    // .\mvnw.cmd quarkus:dev

}
