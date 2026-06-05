package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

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

            // profesorService.eliminar(2);

            System.out.println(profesorService.listar());
            System.out.println("----------------");

            System.out.println(profesorService.buscarPorNombre("Ruben"));

            System.out.println("----------------");

            System.out.println(profesorService.buscarPorEmail("ra@gmail.com"));

            System.out.println("Seleccionar por apellido usando NamedQuery");
            List<Profesor> profesoresporApellido = profesorService.seleccionarPorApellido("Guanin");
            for (Profesor p : profesoresporApellido) {
                System.out.println(p);
            }
            System.out.println("Seleccionar por email usando NamedQuery");
            List<Profesor> profesoresporEmail = profesorService.seleccionarPorEmailTyped("ra@gmail.com");
            for (Profesor p : profesoresporEmail) {
                System.out.println(p);
            }
            System.out.println("Contar el numero de profesores usando NamedQuery");
            long numeroProfesores = profesorService.contar();
            System.out.println("Numero de profesores: " + numeroProfesores);

            System.out.println("----------------------------------");
            System.out.println("Seleccionar todos usando NativeQuery");
            List<Profesor> profesores = profesorService.buscarTodosNative();
            for (Profesor p : profesores) {
                System.out.println(p);
            }

            System.out.println("Seleccionar por email usando NativeQuery");
            List<Profesor> profesoresEmail = profesorService.buscarPorEmailNative("ra@gmail.com");
            for (Profesor p : profesoresEmail) {
                System.out.println(p);
            }

            System.out.println("Seleccionar todos usando CriteriaQuery...");

            List<Profesor> profesoresCriteria = profesorService.seleccionarTodosCriteria();

            for (Profesor p : profesoresCriteria) {
                System.out.println(p);
            }

            System.out.println("Seleccionar por nombre usando CriteriaQuery...");

            List<Profesor> profesoresPorNombre = profesorService.buscarPorNombreCriteria("Ruben");

            for (Profesor p : profesoresPorNombre) {
                System.out.println(p);
            }

            System.out.println("Busqueda dinamica: nombre y apellido");

            List<Profesor> profesore = profesorService.buscarDinamicoCriteria("Ruben", "Guanin");

            for (Profesor p : profesore) {
                System.out.println(p);
            }

            System.out.println("Busqueda dinamica: solo nombre");

            List<Profesor> profesores1 = profesorService.buscarDinamicoCriteria("Ruben", null);

            for (Profesor p : profesores1) {
                System.out.println(p);
            }

            System.out.println("Busqueda dinamica: solo apellido");

            List<Profesor> profesores2 = profesorService.buscarDinamicoCriteria(null, "GGuanin");

            for (Profesor p : profesores2) {
                System.out.println(p);
            }

            System.out.println("Busqueda dinamica: null");

            List<Profesor> profesores3 = profesorService.buscarDinamicoCriteria(null, null);

            for (Profesor p : profesores3) {
                System.out.println(p);
            }

            Quarkus.waitForExit();
            return 0;
        }

    }
    // .\mvnw.cmd quarkus:dev

}
