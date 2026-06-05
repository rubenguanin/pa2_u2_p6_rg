package ec.edu.uce.domain.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);

    public Profesor seleccionarPorId(Integer id);

    public void actualizar(Profesor profesor);

    public void eliminar(Integer id);

    public List<Profesor> seleccionarTodos();

    public List<Profesor> seleccionarPorNombre(String nombre);

    public Profesor seleccionarPorEmail(String email);

    // 1.2 NamedQuery
    public List<Profesor> seleccionarPorApellido(String apellido);
    public List<Profesor> seleccionarPorEmailTyped(String email);

    public Long contar();


    //NativeQuery
    public List<Profesor> seleccionarTodosNative();
    public List<Profesor> seleccionarPorApellidoNative(String apellido);
    public List<Profesor> seleccionarPorEmailNative(String email);
    public List<Profesor> seleccionarPorNombreNative(String nombre);

    //CriteriaApiQuerry
    public List<Profesor> seleccionarTodosCriteria();
    public List<Profesor> seleccionarPorNombreCriteria(String nombre);
    public List<Profesor> seleccionarDinamicoCriteria(String nombre,String apellido);



}
