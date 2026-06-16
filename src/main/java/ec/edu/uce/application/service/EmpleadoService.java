package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.infrastructure.repository.EmpleadoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
//@Transactional
// Una transaccion es un conjunto de instrucciones que se ejecutan de manera
// completa
// o no se ejecuta ninguna de las instrucciones

public class EmpleadoService {
    @Inject
    private EmpleadoRepositoryImpl empleadoRepositoryImpl;

    @Inject
    private CiudadanoService ciudadanoService;
    @Transactional
    public void insertar(Empleado empleado ) {
       
        this.empleadoRepositoryImpl.crear(empleado);

    }

}
