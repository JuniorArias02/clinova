package clinicalhouse.com.clinova.pais.infraestructure.mappers;

import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;

public class PaisMapper {
    public static Pais toPais(PaisEntidad paisEntidad){
        return new Pais(paisEntidad);
    }
    public static PaisEntidad toPaisEntidad(Pais pais){
        return new PaisEntidad(pais);
    }
}
