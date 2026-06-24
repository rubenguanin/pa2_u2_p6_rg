package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaRepository;
import ec.edu.uce.domain.repository.TranferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class TransferenciaService {

    @Inject
    private CuentaRepository cuentaRepository;

    @Inject
    private TranferenciaRepository transferenciaRepository;

    public void transferir(Integer idOrigen, Integer idDestino, BigDecimal monto) {

        Cuenta origen = cuentaRepository.buscar(idOrigen);
        Cuenta destino = cuentaRepository.buscar(idDestino);

        if (origen == null) {
            throw new RuntimeException("La cuenta de origen no existe");
        }

        if (destino == null) {
            throw new RuntimeException("La cuenta de destino no existe");
        }

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor que cero");
        }

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        origen.setSaldo(
                origen.getSaldo().subtract(monto));

        destino.setSaldo(
                destino.getSaldo().add(monto));

        Transferencia transferencia = new Transferencia();

        transferencia.setFecha(LocalDate.now());
        transferencia.setMonto(monto);
        transferencia.setCuentaOrigen(origen);
        transferencia.setCuentaDestino(destino);

        transferenciaRepository.crear(transferencia);

        cuentaRepository.actualizar(origen);
        cuentaRepository.actualizar(destino);
    }

}
