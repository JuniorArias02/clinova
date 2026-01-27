package clinicalhouse.com.clinova.ciudad.domain.mappers;

import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;


public class CiudadMapper
{
   public static Ciudad toCiudad(CiudadEntidad ciudadEntidad){
       return new Ciudad(ciudadEntidad);
   }
   public static CiudadEntidad toCiudadEntidad(Ciudad ciudad){
       return new CiudadEntidad(ciudad);
   }
}
