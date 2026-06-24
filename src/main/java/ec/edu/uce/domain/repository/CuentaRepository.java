package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Cuenta;

public interface CuentaRepository {

    void crear(Cuenta cuenta );
    Cuenta buscar (Integer id );
    void actualizar(Cuenta cuenta ); 


}
