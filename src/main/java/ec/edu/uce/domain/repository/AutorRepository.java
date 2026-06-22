package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Autor;

public interface AutorRepository {
    void crear(Autor autor);
    Autor buscar(Integer id);
    

}
