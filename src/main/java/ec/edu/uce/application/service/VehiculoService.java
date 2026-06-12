package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.Entity;

@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    public void crearVehiculo(Vehiculo vehiculo) {

        this.vehiculoRepository.crear(vehiculo);
    }

    public Vehiculo seleccionarVehiculoPorId(Integer id) {
        return this.vehiculoRepository.seleccionarPorId(id);
    }

}
