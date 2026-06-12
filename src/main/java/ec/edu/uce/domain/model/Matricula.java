package ec.edu.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "matricula")

public class Matricula {

    @SequenceGenerator(name = "seq_matricula_generador", sequenceName = "seq_matricula", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_matricula_generador")
    @Id

    @Column(name = "matr_matricula_id")
    private Integer matriculaId;
    @Column(name = "matr_fecha_emision")
    private LocalDateTime fechaEmision;

    @OneToOne
    @JoinColumn(name = "matr_vehiculo")
    private Vehiculo estudiante;

    public Matricula() {

    }

    public Integer getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Integer matriculaId) {
        this.matriculaId = matriculaId;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Vehiculo getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Vehiculo estudiante) {
        this.estudiante = estudiante;
    }

}
