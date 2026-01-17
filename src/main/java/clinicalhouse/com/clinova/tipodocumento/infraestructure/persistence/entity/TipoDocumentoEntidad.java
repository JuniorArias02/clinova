package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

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
    private String nombre;
    @Setter
    private Date fechaCreacion;
    @Setter
    private Date fechaModificacion;
    @Setter
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public TipoDocumentoEntidad(String sigla, String nombre){
        this.sigla = sigla;
        this.nombre = nombre;
    }
}
