package clinicalhouse.com.clinova.departamento.domain.model;

import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;

import java.time.LocalDateTime;



public class Departamento {

    private Long id;
    private Long paisId;
    private Pais pais;
    private String nombre;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

    public Long getId() {
        return this.id;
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


    public Departamento() {
    }

    public Departamento(Long id,
                        String sigla,
                        Long paisId,
                        String nombre,
                        LocalDateTime fechaCreacion,
                        LocalDateTime fechaModificacion,
                        String creadoPor,
                        String modificadoPor) {
        this.id = id;
        this.paisId = paisId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

    public Departamento(DepartamentoEntidad departamentoEntidad) {
        this.id = departamentoEntidad.getId();
        this.nombre = departamentoEntidad.getNombre();
        if (departamentoEntidad.getPais() != null) {
            this.pais = PaisMapper.toPais(departamentoEntidad.getPais());
        }
        this.fechaCreacion = departamentoEntidad.getFechaCreacion();
        this.fechaModificacion = departamentoEntidad.getFechaModificacion();
        this.creadoPor = departamentoEntidad.getCreadoPor();
        this.modificadoPor = departamentoEntidad.getModificadoPor();
    }

    public Departamento(
            Long paisId,
            String nombre,
            LocalDateTime fechaCreacion,
            LocalDateTime fechaModificacion,
            String creadoPor,
            String modificadoPor
    ) {
        this.paisId = paisId;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;
    }

}
