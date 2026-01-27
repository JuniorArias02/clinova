package clinicalhouse.com.clinova.persona.domain.model;

import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.ciudad.domain.mappers.CiudadMapper;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.departamento.domain.mappers.DepartamentoMapper;
import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
import clinicalhouse.com.clinova.persona.infraestructure.persistence.entity.PersonaEntidad;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.mappers.TipoDocumentoMapper;

import java.util.Date;

public class Persona {

    private Long id;
    private TipoDocumento tipoDocumento;
    private Pais paisNacimiento;
    private Departamento departamentoNacimiento;
    private Ciudad ciudadNacimiento;
    private Pais paisResidencia;
    private Sexo genero;
    private EstadoCivil estadoCivil;
    private Departamento departamentoResidencia;
    private Ciudad ciudadResidencia;
    private String direccionResidencia;
    private String identificacion;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private Date fechaNacimiento;
    private Long numeroTelefonico;
    private String nombreContactoEmergencia;
    private Long telefonoContactoEmergencia;
    private String parentescoContactoEmergencia;
    private String correoElectronico;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

    public Persona() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Ciudad getCiudadNacimiento() {
        return ciudadNacimiento;
    }

    public void setCiudadNacimiento(Ciudad ciudadNacimiento) {
        this.ciudadNacimiento = ciudadNacimiento;
    }

    public Pais getPaisNacimiento() {
        return paisNacimiento;
    }

    public void setPaisNacimiento(Pais paisNacimiento) {
        this.paisNacimiento = paisNacimiento;
    }

    public Departamento getDepartamentoNacimiento() {
        return departamentoNacimiento;
    }

    public void setDepartamentoNacimiento(Departamento departamentoNacimiento) {
        this.departamentoNacimiento = departamentoNacimiento;
    }

    public Pais getPaisResidencia() {
        return paisResidencia;
    }

    public void setPaisResidencia(Pais paisResidencia) {
        this.paisResidencia = paisResidencia;
    }

    public Departamento getDepartamentoResidencia() {
        return departamentoResidencia;
    }

    public void setDepartamentoResidencia(Departamento departamentoResidencia) {
        this.departamentoResidencia = departamentoResidencia;
    }

    public Ciudad getCiudadResidencia() {
        return ciudadResidencia;
    }

    public void setCiudadResidencia(Ciudad ciudadResidencia) {
        this.ciudadResidencia = ciudadResidencia;
    }

    public Sexo getGenero() {
        return genero;
    }

    public void setGenero(Sexo genero) {
        this.genero = genero;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccionResidencia() {
        return direccionResidencia;
    }

    public void setDireccionResidencia(String direccionResidencia) {
        this.direccionResidencia = direccionResidencia;
    }

    public Long getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public void setModificadoPor(String modificadoPor) {
        this.modificadoPor = modificadoPor;
    }

    public void setNumeroTelefonico(Long numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }

    public String getNombreContactoEmergencia() {
        return nombreContactoEmergencia;
    }

    public void setNombreContactoEmergencia(String nombreContactoEmergencia) {
        this.nombreContactoEmergencia = nombreContactoEmergencia;
    }

    public Long getTelefonoContactoEmergencia() {
        return telefonoContactoEmergencia;
    }

    public void setTelefonoContactoEmergencia(Long telefonoContactoEmergencia) {
        this.telefonoContactoEmergencia = telefonoContactoEmergencia;
    }

    public String getParentescoContactoEmergencia() {
        return parentescoContactoEmergencia;
    }

    public void setParentescoContactoEmergencia(String parentescoContactoEmergencia) {
        this.parentescoContactoEmergencia = parentescoContactoEmergencia;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }


    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public String getModificadoPor() {
        return modificadoPor;
    }


    public Persona(PersonaEntidad personaEntidad)
    {
        this.id = personaEntidad.getId();
        this.identificacion = personaEntidad.getIdentificacion();
        this.primerNombre = personaEntidad.getPrimerNombre();
        this.segundoNombre = personaEntidad.getSegundoNombre();
        this.primerApellido = personaEntidad.getPrimerApellido();
        this.segundoApellido = personaEntidad.getSegundoApellido();
        this.fechaNacimiento = personaEntidad.getFechaNacimiento();
        this.genero = personaEntidad.getGenero();
        this.estadoCivil = personaEntidad.getEstadoCivil();
        this.paisNacimiento = PaisMapper.toPais(personaEntidad.getPaisNacimiento());
        this.departamentoNacimiento = DepartamentoMapper.toDepartamento(personaEntidad.getDepartamentoNacimiento());
        this.paisResidencia = PaisMapper.toPais(personaEntidad.getPaisResidencia());
        this.departamentoResidencia = DepartamentoMapper.toDepartamento(personaEntidad.getDepartamentoResidencia());
        this.ciudadResidencia = CiudadMapper.toCiudad(personaEntidad.getCiudadResidencia());
        this.direccionResidencia = personaEntidad.getDireccionResidencia();
        this.numeroTelefonico = personaEntidad.getNumeroTelefonico();
        this.nombreContactoEmergencia = personaEntidad.getNombreContactoEmergencia();
        this.telefonoContactoEmergencia = personaEntidad.getTelefonoContactoEmergencia();
        this.parentescoContactoEmergencia = personaEntidad.getParentescoContactoEmergencia();
        this.correoElectronico = personaEntidad.getCorreoElectronico();
        this.ciudadNacimiento = CiudadMapper.toCiudad(personaEntidad.getCiudadNacimiento());
        this.tipoDocumento = TipoDocumentoMapper.toTipoDocumento(personaEntidad.getTipoDocumento());
        this.fechaCreacion = personaEntidad.getFechaCreacion();
        this.fechaModificacion = personaEntidad.getFechaModificacion();
        this.creadoPor = personaEntidad.getCreadoPor();
        this.modificadoPor = personaEntidad.getModificadoPor();
    }

}
