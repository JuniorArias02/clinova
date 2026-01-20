package clinicalhouse.com.clinova.pais.application.ports;

import clinicalhouse.com.clinova.pais.application.dtos.PaisDTO;
import clinicalhouse.com.clinova.pais.domain.model.Pais;

import java.util.List;


public interface PaisPuerto {
    Pais crearPais(PaisDTO paisDTO);
    Pais obtenerPaisPorId(Long id);
    List<Pais> obtenerPaises();
    Pais actualizarPaisPorId(Long id, PaisDTO paisDTO);
    String eliminarPaisPorId(Long id);
}
