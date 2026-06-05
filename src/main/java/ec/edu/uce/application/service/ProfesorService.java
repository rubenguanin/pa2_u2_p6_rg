package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.EstudianteRepository;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.crear(profesor);

    }

    public Profesor buscar(Integer id) {
        return this.profesorRepository.seleccionarPorId(id);

    }

    public void actualizar(Integer id, Profesor profesor) {

        Profesor profesordb = this.buscar(id);

        profesordb.setNombre(profesor.getNombre());
        profesordb.setApellido(profesor.getApellido());

        this.profesorRepository.actualizar(profesordb);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminar(id);
    }

    public List<Profesor> listar() {
        return this.profesorRepository.seleccionarTodos();

    }

    public List<Profesor> buscarPorNombre(String nombre) {
        return this.profesorRepository.seleccionarPorNombre(nombre);
    }

    public Profesor buscarPorEmail(String email) {
        return this.profesorRepository.seleccionarPorEmail(email);
    }

    public List<Profesor> seleccionarPorApellido(String apellido) {
        return this.profesorRepository.seleccionarPorApellido(apellido);
    }

    public List<Profesor> seleccionarPorEmailTyped(String email) {

        return this.profesorRepository.seleccionarPorEmailTyped(email);
    }

    public Long contar() {
        return this.profesorRepository.contar();

    }

    public List<Profesor> buscarTodosNative() {

        return this.profesorRepository.seleccionarTodosNative();
    }

    public List<Profesor> buscarPorNombreNative(String nombre) {
        return this.profesorRepository.seleccionarPorNombreNative(nombre);
    }

    public List<Profesor> buscarPorApellidoNative(String apellido) {
        return this.profesorRepository.seleccionarPorApellidoNative(apellido);
    }

    public List<Profesor> buscarPorEmailNative(String email) {
        return this.profesorRepository.seleccionarPorEmailNative(email);
    }

    public List<Profesor> seleccionarTodosCriteria() {
        return this.profesorRepository.seleccionarTodosCriteria();
    }

    public List<Profesor> buscarPorNombreCriteria(String nombre) {
        return this.profesorRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Profesor> buscarDinamicoCriteria(String nombre, String apellido) {
        return this.profesorRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }
}
