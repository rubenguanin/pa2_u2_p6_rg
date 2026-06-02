package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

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
            estudiante.setCedula("1525509085");

            estudianteService.guardar(estudiante);

            // seleccionar por cedula
            System.out.println("Seleccionar por cedula...");
            Estudiante estudianteporCedula = estudianteService.buscarPorCedula("1525509085");
            System.out.println(estudianteporCedula);
            // 1.2
            // NamedQuery--------------------------------------------------------------------------------------------------------------
            // Seleccionar por genero
            System.out.println("Seleccionar por genero...");
            List<Estudiante> estudiantesporGenero = estudianteService.buscarPorGenero("H");
            for (Estudiante e : estudiantesporGenero) {
                System.out.println(e);
            }

            // Seleccionar por genero usando NamedQuery
            System.out.println("Seleccionar por genero usando NamedQuery...");
            List<Estudiante> estudiantesporGeneroTyped = estudianteService.buscarPorGeneroTyped("H");
            for (Estudiante e : estudiantesporGeneroTyped) {
                System.out.println(e);
            }
            // Seleccionar por rango de fecha usando NamedQuery
            System.out.println("Seleccionar por rango de fecha usando NamedQuery...");
            List<Estudiante> estudiantesporRangoFecha = estudianteService
                    .buscarPorRangoFecha(LocalDate.of(2002, 12, 17), LocalDate.of(2007, 12, 31));
            for (Estudiante e : estudiantesporRangoFecha) {
                System.out.println(e);
            }

            System.out.println("Contar el numero de estudiantes usando NamedQuery...");
            Long totalEstudiantes = estudianteService.contar();
            System.out.println("Total de estudiantes: " + totalEstudiantes);

            // Seleccionar todos los estudiantes usando Native Query
            System.out.println("Seleccionar todos los estudiantes usando Native Query...");
            List<Estudiante> estudiantesTodosNative = estudianteService.buscarTodosNative();
            for (Estudiante e : estudiantesTodosNative) {
                System.out.println(e);
            }

            System.out.println("Seleccionar todos usando CriteriaQuery...");

            List<Estudiante> estudiantesCriteria = estudianteService.seleccionarTodosCriteria();

            for (Estudiante e : estudiantesCriteria) {
                System.out.println(e);
            }

            System.out.println("Seleccionar por nombre usando CriteriaQuery...");

            List<Estudiante> estudiantesPorNombre = estudianteService.buscarPorNombreCriteria("Ruben");

            for (Estudiante e : estudiantesPorNombre) {
                System.out.println(e);
            }

            System.out.println("Busqueda dinamica: nombre y apellido");

            List<Estudiante> estudiantes = estudianteService.buscarDinamicoCriteria("Ruben", "Guanin");

            for (Estudiante e : estudiantes) {
                System.out.println(e);
            }

            System.out.println("Busqueda dinamica: solo nombre");

            List<Estudiante> estudiantes1 = estudianteService.buscarDinamicoCriteria("Ruben", null);

            for (Estudiante e : estudiantes1) {
                System.out.println(e);
            }

            System.out.println("Busqueda dinamica: solo apellido");

            List<Estudiante> estudiantes2 = estudianteService.buscarDinamicoCriteria(null, "GUanin");

            for (Estudiante e : estudiantes2) {
                System.out.println(e);
            }

            System.out.println("Busqueda dinamica: null");

            List<Estudiante> estudiantes3 = estudianteService.buscarDinamicoCriteria(null, null);

            for (Estudiante e : estudiantes3) {
                System.out.println(e);
            }

            Quarkus.waitForExit();
            return 0;

        }

    }
    // .\mvnw.cmd quarkus:dev

}
