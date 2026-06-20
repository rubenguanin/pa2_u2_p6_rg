package ec.edu.uce;

import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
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
        private MateriaService materiaService;

        @Inject
        private AlumnoService alumnoService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion base de Datos ");

            /*
             * // Alumno
             * Alumno a1 = new Alumno();
             * a1.setNombre("Ruben");
             * Materia m1 = new Materia();
             * m1.setNombre("P.avanzada");
             * m1.setNumeroCreditos(4);
             * 
             * Materia m2 = new Materia();
             * m2.setNombre("P.web");
             * m2.setNumeroCreditos(6);
             * 
             * List<Materia> listaMaterias = List.of(m1, m2);
             * a1.setMaterias(listaMaterias);
             * 
             * this.alumnoService.crear(a1);
             */

            Materia m3 = new Materia();
            m3.setNombre("P.distribuida");
            m3.setNumeroCreditos(8);

            Alumno a2 = new Alumno();
            a2.setNombre("David");
            a2.setMaterias(List.of(m3));

            Alumno a3 = new Alumno();
            a3.setNombre("Carlos");
            a3.setMaterias(List.of(m3));

            m3.setAlumnos(List.of(a2, a3));

            this.materiaService.crear(m3);

            // System.out.println(this.materiaService.buscarPorId(1));

            Materia materia = this.materiaService.buscarPorId(1);

            System.out.println(materia);

            for (Alumno alumno : materia.getAlumnos()) {
                System.out.println("Alumno: " + alumno.getNombre());
            }

            Alumno alumno = this.alumnoService.buscarPorId(2);

            System.out.println(alumno);

            for (Materia materiaAlumno : alumno.getMaterias()) {
                System.out.println("Materia: " + materiaAlumno.getNombre());
            }


             

            return 0;

        }

    }
    // .\mvnw.cmd quarkus:devciudadano

}
