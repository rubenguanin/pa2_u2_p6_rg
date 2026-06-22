package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AutorService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.LibroService;
import ec.edu.uce.application.service.VehiculoService;
import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Libro;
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
        private AutorService autorService;
        @Inject
        private LibroService libroService;
        

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");


            Autor autor = new Autor();
            autor.setNombre("YO");
            autor.setFechaNacimiento(LocalDateTime.of(2000, 1, 1, 0, 0));


            Libro libro1 = new Libro();
            libro1.setTitulo("El principito");
            libro1.setFechaPublicacion(LocalDate.of(2026, 1, 1));
            Libro libro2 = new Libro();
            libro2.setTitulo("Odisea");
            libro2.setFechaPublicacion(LocalDate.of(2024, 3, 11));
            List<Libro> libros = List.of(libro1, libro2);
            autor.setLibros(libros);
            autorService.crear(autor);

            Autor busAutor = autorService.buscar(1);

            System.out.println("Autor creado: " + busAutor.getNombre());

            System.out.println("Autor encontrado: " + busAutor.getNombre());

            return 0;

        }

    }
    // .\mvnw.cmd quarkus:dev

}
