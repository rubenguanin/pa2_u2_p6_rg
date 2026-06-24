package ec.edu.uce.domain.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {

    public void crear(Estudiante estudiante);

    public Estudiante seleccionarPorId(Integer id);

    public void actualizar(Estudiante estudiante);

    public void eliminar(Integer id);

    public List<Estudiante> seleccionarTodos();

    public List<Estudiante> seleccionarPorNombre(String nombre);

    public Estudiante seleccionarPorCedula(String cedula);


    //1.2 NamedQuery
    public List<Estudiante> seleccionarPorGenero(String genero);
    public List<Estudiante> seleccionarPorGeneroTyped(String genero);
    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin);
    public Long contar();

     //Native QUERY
    public List<Estudiante> seleccionarTodosNative();

    //CriteriaApiQuerry
    public List<Estudiante> seleccionarTodosCriteria();
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre);
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre,String apellido);


}
/// Tres tipos de JPA
// 1.-Querrys
// 2.-nativeQuerrys
// 3.-criteriaApiQuerrys
// JPQL lenguaje de consultas basado en obejtos

// 1.-Querry
// 1.1 TypedQuerry: conozco cual es el tipo de objeto a trabajar 0
// 1.2 Named Querry: consulya prederfinida y que se pude reutilizar


// 2.-NativeQuerrys, no tiene subtipos 

//3.-criteriaApiQuerrys: construye de forma provisto de criteria Api Querry

