package clinicalhouse.com.clinova.tipodocumento.domain.model;

import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import java.time.LocalDateTime;



public class TipoDocumento {

    private Long id;
    private Long paisId;
    private Pais pais;
    private String sigla;
    private String nombre;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

    public Long getId() {
        return this.id;
    }
    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public Long getPaisId() {
        return paisId;
    }

    public Pais getPais(){
        return pais;
    }

    public void setPais(){
        this.pais = pais;
    }

    public void setPaisId(Long paisId) {
        this.paisId = paisId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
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

    public void setModificadoPor(String modificadoPor) {
        this.modificadoPor = modificadoPor;
    }


    public TipoDocumento() {
    }

    public TipoDocumento(Long id,
                         String sigla,
                         Long paisId,
                         String nombre,
                         LocalDateTime fechaCreacion,
                         LocalDateTime fechaModificacion,
                         String creadoPor,
                         String modificadoPor) {
        this.id = id;
        this.sigla = sigla;
        this.paisId = paisId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

    public TipoDocumento(TipoDocumentoEntidad tipoDocumentoEntidad) {
        this.id = tipoDocumentoEntidad.getId();
        this.sigla = tipoDocumentoEntidad.getSigla();
        this.nombre = tipoDocumentoEntidad.getNombre();
        if (tipoDocumentoEntidad.getPais() != null) {
            this.pais = PaisMapper.toPais(tipoDocumentoEntidad.getPais());
        }
        this.fechaCreacion = tipoDocumentoEntidad.getFechaCreacion();
        this.fechaModificacion = tipoDocumentoEntidad.getFechaModificacion();
        this.creadoPor = tipoDocumentoEntidad.getCreadoPor();
        this.modificadoPor = tipoDocumentoEntidad.getModificadoPor();
    }

    public TipoDocumento(
            String sigla,
            Long paisId,
            String nombre,
            LocalDateTime fechaCreacion,
            LocalDateTime fechaModificacion,
            String creadoPor,
            String modificadoPor
    ) {
        this.sigla = sigla;
        this.paisId = paisId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

}
