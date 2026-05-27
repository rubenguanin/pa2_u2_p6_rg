package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.EstudianteRepository;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped

public class ProfesorService {

 @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.crear(profesor);

    }

    public Profesor buscar(Integer id) {
        return this.profesorRepository.seleccionarPorId(id);

    }

   public void actualizar(Integer id, Profesor profesor){

    Profesor profesordb = this.buscar(id);

    profesordb.setNombre(profesor.getNombre());
    profesordb.setApellido(profesor.getApellido());
    
    this.profesorRepository.actualizar(profesordb);
}

    public void eliminar (Integer id){
        this.profesorRepository.eliminar(id);
    }

   //public List<Profesor> listar() {
     //   return this.profesorRepository.listar();
    //}

}



