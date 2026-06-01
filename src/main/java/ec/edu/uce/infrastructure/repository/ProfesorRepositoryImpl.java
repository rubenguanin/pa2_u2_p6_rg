package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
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

}
