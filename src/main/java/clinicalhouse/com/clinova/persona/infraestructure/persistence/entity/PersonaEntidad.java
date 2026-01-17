package clinicalhouse.com.clinova.persona.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "persona")
@Getter
public class PersonaEntidad {

    public PersonaEntidad(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private TipoDocumentoEntidad tipoDocumentoId;
    @Setter
    private Long numeroDocumento;
    @Setter
    private String primerNombre;

    @Setter
    private String segundoNombre;

    @Setter
    private String primerApellido;

    @Setter
    private String segundoApellido;

    @Setter
    private Date fechaNacimiento;

    @Setter
    private String direccionResidencia;

    @Setter
    private Long numeroTelefonico;

    @Setter
    private String lugarNacimiento;

    @Setter
    private Date fechaCreacion;
    @Setter
    private Date fechaModificacion;
    @Setter
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public PersonaEntidad(String sigla, String nombre){

    }
}
