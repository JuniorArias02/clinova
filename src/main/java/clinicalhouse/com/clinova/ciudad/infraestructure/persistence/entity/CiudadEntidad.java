package clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.departamento.domain.mappers.DepartamentoMapper;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table(name = "ciudad")
@Getter
public class CiudadEntidad {

    public CiudadEntidad(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private DepartamentoEntidad departamento;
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

    public CiudadEntidad(Long id, DepartamentoEntidad departamento, String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor) {
        this.id = id;
        this.departamento = departamento;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

    public CiudadEntidad(Ciudad ciudad){
        this.departamento = DepartamentoMapper.toDepartamentoEntidad(ciudad.getDepartamento());
        this.nombre = ciudad.getNombre();
        this.fechaCreacion = ciudad.getFechaCreacion();
        this.fechaModificacion = ciudad.getFechaModificacion();
        this.creadoPor = ciudad.getCreadoPor();
        this.modificadoPor = ciudad.getModificadoPor();

    }
}
