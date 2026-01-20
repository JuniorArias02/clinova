package clinicalhouse.com.clinova.pais.domain.model;

import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

@JsonPropertyOrder({ "id", "sigla", "nombre", "fechaCreacion", "fechaModificacion", "creadoPor", "modificadoPor" })
public class Pais {
    private Long id;
    private String sigla;
    private String nombre;
    private LocalDateTime  fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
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

    public String getModificadoPor() {
        return modificadoPor;
    }

    public void setModificadoPor(String modificadoPor) {
        this.modificadoPor = modificadoPor;
    }

    public Pais(Long id, String sigla, String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor)
    {
        this.id = id;
        this.sigla = sigla;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }
    public Pais(){}

    public Pais(PaisEntidad paisEntidad){
        this.id = paisEntidad.getId();
        this.sigla = paisEntidad.getSigla();
        this.nombre = paisEntidad.getNombre();
        this.fechaCreacion = paisEntidad.getFechaCreacion();
        this.fechaModificacion = paisEntidad.getFechaModificacion();
        this.creadoPor = paisEntidad.getCreadoPor();
        this.modificadoPor = paisEntidad.getModificadoPor();
    }
}
