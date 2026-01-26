package clinicalhouse.com.clinova.ciudad.domain.model;

import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.departamento.infraestructure.mappers.DepartamentoMapper;
import java.time.LocalDateTime;

public class Ciudad {

    private Long id;
    private Long departamentoId;
    private Departamento departamento;
    private String nombre;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

    public Long getId() {
        return this.id;
    }

    public Long getPaisId() {
        return departamentoId;
    }

    public Departamento getDepartamento(){
        return departamento;
    }

    public void setDepartamento(){
        this.departamento = departamento;
    }

    public void setPaisId(Long departamentoId) {
        this.departamentoId = departamentoId;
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


    public Ciudad() {
    }

    public Ciudad(Long id,
                  String sigla,
                  Long departamentoId,
                  String nombre,
                  LocalDateTime fechaCreacion,
                  LocalDateTime fechaModificacion,
                  String creadoPor,
                  String modificadoPor) {
        this.id = id;
        this.departamentoId = departamentoId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

    public Ciudad(CiudadEntidad ciudadEntidad) {
        this.id = ciudadEntidad.getId();
        this.nombre = ciudadEntidad.getNombre();
        if (ciudadEntidad.getDepartamento() != null) {
            this.departamento = DepartamentoMapper.toDepartamento(ciudadEntidad.getDepartamento());
        }
        this.fechaCreacion = ciudadEntidad.getFechaCreacion();
        this.fechaModificacion = ciudadEntidad.getFechaModificacion();
        this.creadoPor = ciudadEntidad.getCreadoPor();
        this.modificadoPor = ciudadEntidad.getModificadoPor();
    }

    public Ciudad(
            Long departamentoId,
            String nombre,
            LocalDateTime fechaCreacion,
            LocalDateTime fechaModificacion,
            String creadoPor,
            String modificadoPor
    ) {
        this.departamentoId = departamentoId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

}
