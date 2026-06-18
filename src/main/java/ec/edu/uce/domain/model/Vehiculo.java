package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")

public class Vehiculo {
    @SequenceGenerator(name = "seq_vehiculo_generador", sequenceName = "seq_vehiculo", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculo_generador")
    @Id
    @Column(name = "vehi_chasis")
    private Integer chasis;
    @Column(name = "vehi_marca")
    private String marca;
    @Column(name = "vehi_modelo")
    private String modelo;

    @ManyToOne
     private Ciudadano propietario;

    public Vehiculo() {

    }

    public Integer getChasis() {
        return chasis;
    }

    public void setChasis(Integer chasis) {
        this.chasis = chasis;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Ciudadano getPropietario() {
        return propietario;
    }

    public void setPropietario(Ciudadano propietario) {
        this.propietario = propietario;
    }

    

}
