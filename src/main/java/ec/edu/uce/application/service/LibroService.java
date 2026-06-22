package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Libro;
import ec.edu.uce.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class LibroService {

    @Inject
    private LibroRepository libroRepository;

    public void registrarLibro(Libro libro) {
        this.libroRepository.crear(libro);
    }

}
