package clinicalhouse.com.clinova.departamento.application.ports;

import clinicalhouse.com.clinova.departamento.application.dtos.DepartamentoDTO;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;

import java.util.List;

public interface DepartamentoPuerto {
    Departamento crearDepartamento(DepartamentoDTO departamentoDTO);
    Departamento obtenerDepartamentoPorId(Long id);
    List<Departamento> obtenerDepartamentoPorPaisId(Long paisId);
    List<Departamento> obtenerDepartamentos();
    Departamento actualizarDepartamentoPorId(Long id, DepartamentoDTO departamentoDTO);
    Void eliminarDepartamentoPorId(Long id);

}
