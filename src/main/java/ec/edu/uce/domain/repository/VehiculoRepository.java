package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Vehiculo;

public interface VehiculoRepository {
    
    public void crear(Vehiculo vehiculo);
    public Vehiculo seleccionarPorId(Integer id);

}
