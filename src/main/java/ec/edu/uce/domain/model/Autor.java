package ec.edu.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "autor")
public class Autor {
    @Id
    @SequenceGenerator(name = "seq_autor_generador", sequenceName = "seq_autor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_autor_generador")

    @Column(name = "auto_id")
    private Integer id;
    @Column(name="auto_nombre")
    private String nombre;
    @Column(name = "auto_fecha_nacimiento") 
    private LocalDateTime fechaNacimiento;

}
