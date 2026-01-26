package clinicalhouse.com.clinova.ciudad.application.ports;

import clinicalhouse.com.clinova.ciudad.application.dtos.CiudadDTO;
import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;


import java.util.List;

public interface CiudadPuerto {
    Ciudad crearCiudad(CiudadDTO ciudadDTO);
    Ciudad obtenerCiudadPorId(Long id);
    List<Ciudad> obtenerCiudadPorDepartamentoId(Long paisId);
    List<Ciudad> obtenerCiudades();
    Ciudad actualizarCiudadPorId(Long id, CiudadDTO ciudadDTO);
    Void eliminarCiudadPorId(Long id);

}
