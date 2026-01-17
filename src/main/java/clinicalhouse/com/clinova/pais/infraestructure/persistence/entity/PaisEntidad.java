package clinicalhouse.com.clinova.pais.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Table(name = "pais")
public class PaisEntidad {

    public PaisEntidad(){}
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

    public PaisEntidad(String sigla, String nombre){
        this.sigla = sigla;
        this.nombre = nombre;
    }
}
