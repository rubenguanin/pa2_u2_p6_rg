package ec.edu.uce.infrastructure.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class ProfesorRepositoryImpl implements ProfesorRepository {
    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        Profesor profesor = this.em.find(Profesor.class, id);
        if (profesor != null) {
            this.em.remove(profesor);
        }
    }

    @Override
    public List<Profesor> seleccionarTodos() {
        TypedQuery<Profesor> miQuerry = this.em.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return miQuerry.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorNombre(String nombre) {
        TypedQuery<Profesor> miQuerry = this.em.createQuery("SELECT p FROM Profesor p WHERE p.nombre = :nombre",
                Profesor.class);
        miQuerry.setParameter("nombre", nombre);
        return miQuerry.getResultList();

    }

    @Override
    public Profesor seleccionarPorEmail(String email) {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.email = :email",
                Profesor.class);
        miQuery.setParameter("email", email);

        // return miQuery.getSingleResult();
        // return miQuery.getResultList().get(0);

        return miQuery.getResultList().getFirst();

    }

    @Override
    public List<Profesor> seleccionarPorApellido(String apellido) {
        TypedQuery<Profesor> miQuery = this.em.createNamedQuery("Profesor.seleccionarPorApellido", Profesor.class);
        miQuery.setParameter("apellido", apellido);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorEmailTyped(String email) {
        TypedQuery<Profesor> miQuery = this.em.createNamedQuery("Profesor.seleccionarPorEmail", Profesor.class);
        miQuery.setParameter("email", email);
        return miQuery.getResultList();
    }

    @Override
    public Long contar() {
        TypedQuery<Long> miQuery = this.em.createNamedQuery("Profesor.contar", Long.class);
        return miQuery.getSingleResult();
    }

    @Override
    public List<Profesor> seleccionarTodosNative() {
        List<Profesor> profesores = this.em.createNativeQuery("SELECT * FROM profesor", Profesor.class).getResultList();
        return profesores;
    }

    @Override
    public List<Profesor> seleccionarPorApellidoNative(String apellido) {
        return this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_apellido = :apellido",
                Profesor.class)
                .setParameter("apellido", apellido)
                .getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorEmailNative(String email) {
        return this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_email = :email",
                Profesor.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorNombreNative(String nombre) {
        return this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_nombre = :nombre",
                Profesor.class)
                .setParameter("nombre", nombre)
                .getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodosCriteria() {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);

        Root<Profesor> root = myQuery.from(Profesor.class);

        myQuery.select(root); // Hasta aqui terminamos de contruir mi Querry

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        Predicate p1 = cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(p1);
        TypedQuery<Profesor> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String apellido) {
        // TODO Auto-generated method stub
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (nombre != null) {
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
        }

        if (apellido != null) {
            Predicate p2 = cb.equal(root.get("apellido"), apellido);
            condiciones.add(p2);
        }

        myQuery.select(root).where(condiciones);
        TypedQuery<Profesor> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

}
