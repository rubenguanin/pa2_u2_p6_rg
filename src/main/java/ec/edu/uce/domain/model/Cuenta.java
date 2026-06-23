package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuenta")

public class Cuenta {

    @SequenceGenerator(name = "seq_cuenta_generator", sequenceName = "seq_cuenta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generator")
    @Id

    @Column(name = "cuen_id")
    private Integer id;
    @Column(name = "cuen_numero_cuenta")
    private String numeroCuenta;
    @Column(name = "cuen_saldo")
    private BigDecimal saldo;

    @OneToMany(mappedBy = "cuentaOrigen")
    private List<Transferencia> transferenciaEnviadas;

    @OneToMany(mappedBy = "cuentaDestino")
    private List<Transferencia> transferenciaRecibidas;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public List<Transferencia> getTransferenciaEnviadas() {
        return transferenciaEnviadas;
    }

    public void setTransferenciaEnviadas(List<Transferencia> transferenciaEnviadas) {
        this.transferenciaEnviadas = transferenciaEnviadas;
    }

    public List<Transferencia> getTransferenciaRecibidas() {
        return transferenciaRecibidas;
    }

    public void setTransferenciaRecibidas(List<Transferencia> transferenciaRecibidas) {
        this.transferenciaRecibidas = transferenciaRecibidas;
    }



}
