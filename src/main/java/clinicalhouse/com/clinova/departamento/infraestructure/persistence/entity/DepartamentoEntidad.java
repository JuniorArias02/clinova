package clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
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
    @ManyToOne(fetch = FetchType.LAZY)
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
    public DepartamentoEntidad(Departamento departamento){
        this.pais = PaisMapper.toPaisEntidad(departamento.getPais());
        this.nombre = departamento.getNombre();
        this.fechaCreacion = departamento.getFechaCreacion();
        this.fechaModificacion = departamento.getFechaModificacion();
        this.creadoPor = departamento.getCreadoPor();
        this.modificadoPor = departamento.getModificadoPor();
    }
}
