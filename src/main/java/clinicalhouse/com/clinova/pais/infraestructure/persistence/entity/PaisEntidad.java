package clinicalhouse.com.clinova.pais.infraestructure.persistence.entity;

import clinicalhouse.com.clinova.pais.application.dtos.PaisDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@Table(name = "pais")
public class PaisEntidad {
    public PaisEntidad(){}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String sigla;
    @Column(unique = true)
    private String nombre;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

    public PaisEntidad(String sigla, String nombre, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion, String creadoPor, String modificadoPor) {
        this.sigla = sigla;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
        this.creadoPor = creadoPor;
        this.modificadoPor = modificadoPor;

    }
    public PaisEntidad(PaisDTO paisDTO, LocalDateTime fechaCreacion){
        this.sigla = paisDTO.sigla();
        this.nombre = paisDTO.nombre();
        this.fechaCreacion = fechaCreacion;

    }


}
