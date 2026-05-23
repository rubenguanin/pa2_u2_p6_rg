package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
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

        //return miQuery.getSingleResult();
        //return miQuery.getResultList().get(0);

        return miQuery.getResultList().getFirst();



    }

    // JPQL: lenguaje de consultas orinetado a objetos
    // Java Persistence Query Language

}
