package clinicalhouse.com.clinova.ciudad.infraestructure.mappers;

import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;


public class CiudadMapper
{
   public static Ciudad toCiudad(CiudadEntidad ciudadEntidad){
       return new Ciudad(ciudadEntidad);
   }
}
