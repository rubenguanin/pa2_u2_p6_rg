package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class EstudianteRepositoryImpl implements EstudianteRepository {

    // EntityManager clase principal
    // Gestiona todos los accesos a la base de datos, provee contenedor
    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        // cuando hago un merge si o si debe tener su dato de pk (clave primaria)
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

    @Override
    public List<Estudiante> seleccionarTodos() {

        TypedQuery<Estudiante> miQuerry = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuerry.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1 ",
                Estudiante.class);
        miQuery.setParameter("nombre1", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula",
                Estudiante.class);
        miQuery.setParameter("cedula", cedula);

        return miQuery.getResultList().stream().findFirst().orElse(null);

    }

    // 1.2 NamedQuery
    // se define en la clase entidad, es decir, en la clase que representa
    // a la tabla de la base de datos, en este caso en la clase Estudiante

    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query miQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero");
        miQuery.setParameter("genero", genero);
        // No se garantiza que sea una lista de Estudiantes
        return miQuery.getResultList();
    }

    // mejor version evitando warnings, es decir, usando el tipo de dato correcto
    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> miQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        miQuery.setParameter("genero", genero);
        return miQuery.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> miQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        miQuery.setParameter("fechaInicio", fechaInicio);
        miQuery.setParameter("fechaFin", fechaFin);
        return miQuery.getResultList();
    }

    @Override
    public Long contar() {
        TypedQuery<Long> miQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return miQuery.getSingleResult();
    }

    @Override
    // para suprimir los warnings, es decir,
    // como segundo parametro del metodo createNativeQuery
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM estudiante", Estudiante.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarTodosCriteria() {
        // crear unas instancia que va a ser la encargada de esta construccion
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        // definir tipo de objeto que va aretornar mi consulta
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);

        // Se define la entidad del FROM
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        // Defino con que tipo de SQL voy a trabajar: Select
        myQuery.select(root); // Hasta aqui terminamos de contruir mi Querry

        // myQuery transformamos a un querry ejecutable
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }

    // JPQL: lenguaje de consultas orinetado a objetos
    // Java Persistence Query Language

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        Predicate p1 = cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(p1);
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (nombre != null) {
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
        }

        if (apellido != null) {
            Predicate p2 = cb.equal(root.get("apellido"), nombre);
            condiciones.add(p2);
        }

        myQuery.select(root).where(condiciones);
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }

}
