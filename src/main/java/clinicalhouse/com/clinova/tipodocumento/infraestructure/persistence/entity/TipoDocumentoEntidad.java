package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;


@Entity
@Table(name = "tipo_documento")
@Getter
public class TipoDocumentoEntidad {

    public TipoDocumentoEntidad(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    private String sigla;

    @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PaisEntidad PaisId;
    @Setter
    private String nombre;
    @Setter
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    @Setter
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public TipoDocumentoEntidad(Long id, PaisEntidad paisId,String sigla, String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor) {
        this.id = id;
        this.PaisId = paisId;
        this.sigla = sigla;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }
}
