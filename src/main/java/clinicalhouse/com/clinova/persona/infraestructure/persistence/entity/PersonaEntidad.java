package clinicalhouse.com.clinova.persona.infraestructure.persistence.entity;


import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaDTO;
import clinicalhouse.com.clinova.persona.domain.model.EstadoCivil;
import clinicalhouse.com.clinova.persona.domain.model.Sexo;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "persona")
@Getter
public class PersonaEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TipoDocumentoEntidad tipoDocumento;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY,  optional = false)
    private PaisEntidad paisNacimiento;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY,   optional = false)
    private DepartamentoEntidad departamentoNacimiento;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private CiudadEntidad  ciudadNacimiento;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private PaisEntidad paisResidencia;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private DepartamentoEntidad departamentoResidencia;
    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private CiudadEntidad  ciudadResidencia;
    @Setter
    private Sexo genero;
    @Setter
    private EstadoCivil estadoCivil;
    @Setter
    private String direccionResidencia;
    @Setter
    @Column(unique = true)
    private String identificacion;

    @Setter
    @Column(nullable = false)
    private String primerNombre;

    @Setter
    private String segundoNombre;

    @Setter
    @Column(nullable = false)
    private String primerApellido;

    @Setter
    private String segundoApellido;

    @Setter
    @Column(nullable = false)
    private Date fechaNacimiento;

    @Setter
    @Column(nullable = false, unique = true)
    private Long numeroTelefonico;

    @Setter
    @Column(nullable = false)
    private String nombreContactoEmergencia;

    @Setter
    @Column(nullable = false)
    private Long telefonoContactoEmergencia;

    @Setter
    @Column(nullable = false)
    private String parentescoContactoEmergencia;

    @Setter
    @Column(nullable = false, unique = true)
    private String correoElectronico;

    @Setter
    @Column(nullable = false)
    private Date fechaCreacion;
    @Setter
    private Date fechaModificacion;
    @Setter
    @Column(nullable = false)
    private String creadoPor;
    @Setter
    private String modificadoPor;

    public PersonaEntidad(){}

    public PersonaEntidad(PersonaDTO personaDTO){
        this.genero = personaDTO.genero();
        this.estadoCivil = personaDTO.estadoCivil();
        this.direccionResidencia = personaDTO.direccionResidencia();
        this.identificacion = personaDTO.identificacion();
        this.primerNombre = personaDTO.primerNombre();
        this.segundoNombre = personaDTO.segundoNombre();
        this.primerApellido = personaDTO.primerApellido();
        this.segundoApellido = personaDTO.segundoApellido();
        this.fechaNacimiento = personaDTO.fechaNacimiento();
        this.numeroTelefonico = personaDTO.numeroTelefonico();
        this.correoElectronico = personaDTO.correoElectronico();
        this.nombreContactoEmergencia = personaDTO.nombreContactoEmergencia();
        this.telefonoContactoEmergencia = personaDTO.telefonoContactoEmergencia();
        this.parentescoContactoEmergencia = personaDTO.parentescoContactoEmergencia();

    }



}
