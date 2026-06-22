package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Libro;

public interface LibroRepository {
    void crear(Libro libro);

    Libro buscar(Integer id);

}
