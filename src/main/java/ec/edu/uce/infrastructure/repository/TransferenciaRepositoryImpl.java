package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TranferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaRepositoryImpl implements TranferenciaRepository {

    @Inject

    private EntityManager em;

    @Override
    public void crear(Transferencia transferencia) {
        this.em.persist(transferencia);
    }

}
