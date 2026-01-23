package clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table(name = "departamento")
@Getter
public class DepartamentoEntidad {

    public DepartamentoEntidad(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PaisEntidad pais;
    @Setter
    @Column(unique = true, nullable = false)
    private String nombre;
    @Setter
    private LocalDateTime fechaCreacion;
    @Setter
    private LocalDateTime fechaModificacion;
    @Setter
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public DepartamentoEntidad(Long id, PaisEntidad pais,  String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor) {
        this.id = id;
        this.pais = pais;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }
}
