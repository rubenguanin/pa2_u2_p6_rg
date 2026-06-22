package ec.edu.uce.infrastructure.repository;

import org.hibernate.boot.internal.Abstract;

import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.repository.AutorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class AutorRepositoryImpl implements AutorRepository {

    @Inject
    private EntityManager emp;

    @Override
    public void crear(Autor autor) {
        this.emp.persist(autor);
    }

    @Override
    public Autor buscar(Integer id) {
       return this.emp.find(Autor.class, id);
    }

}
