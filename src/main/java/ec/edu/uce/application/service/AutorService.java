package ec.edu.uce.application.service;

import org.hibernate.boot.internal.Abstract;

import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.repository.AutorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AutorService {
    @Inject
    private AutorRepository autorRepository;

    public void crear(Autor autor) {
        this.autorRepository.crear(autor);
    }

    public Autor buscar(Integer id) {
        return this.autorRepository.buscar(id);
    }

}
