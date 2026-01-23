package clinicalhouse.com.clinova.departamento.infraestructure.mappers;

import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;

public class DepartamentoMapper
{
   public static Departamento toDepartamento(DepartamentoEntidad departamentoEntidad){
       return new Departamento(departamentoEntidad);
   }
}
