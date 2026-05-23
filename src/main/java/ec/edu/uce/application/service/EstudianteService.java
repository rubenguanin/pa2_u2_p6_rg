package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {
    // Aqui va la logica de negocio

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {
        this.estudianteRepository.crear(estudiante);

    }

    public Estudiante buscar(Integer id) {
        return this.estudianteRepository.seleccionarPorId(id);

    }

    public void actualizar(Integer id, Estudiante estudiante) {

        Estudiante estudiantedb = this.buscar(id);

        estudiantedb.setNombre(estudiante.getNombre());
        estudiantedb.setApellido(estudiante.getApellido());
        estudiantedb.setGenero(estudiante.getGenero());
        estudiantedb.setFechaNacimiento(estudiante.getFechaNacimiento());

        this.estudianteRepository.actualizar(estudiantedb);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    public List<Estudiante> listar() {
        return this.estudianteRepository.seleccionarTodos();

    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        return this.estudianteRepository.seleccionarPorNombre(nombre);
    }

    public Estudiante buscarPorCedula(String cedula) {
    return this.estudianteRepository.seleccionarPorCedula(cedula);
}



    // public List<Estudiante> listar() {
    // return this.estudianteRepository.listar();
    // }

}
