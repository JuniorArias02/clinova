package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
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
    @ManyToOne(fetch = FetchType.LAZY)
    private PaisEntidad pais;
    @Setter
    private String nombre;
    @Setter
    private LocalDateTime fechaCreacion;
    @Setter
    private LocalDateTime fechaModificacion;
    @Setter
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public TipoDocumentoEntidad(Long id, PaisEntidad pais,String sigla, String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor) {
        this.id = id;
        this.pais = pais;
        this.sigla = sigla;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

    public TipoDocumentoEntidad(TipoDocumento tipoDocumento) {
        this.pais = PaisMapper.toPaisEntidad(tipoDocumento.getPais());
        this.sigla = tipoDocumento.getSigla();
        this.nombre = tipoDocumento.getNombre();
        this.fechaCreacion = tipoDocumento.getFechaCreacion();
        this.fechaModificacion = tipoDocumento.getFechaModificacion();
        this.creadoPor = tipoDocumento.getCreadoPor();
        this.modificadoPor = tipoDocumento.getModificadoPor();
    }
}
