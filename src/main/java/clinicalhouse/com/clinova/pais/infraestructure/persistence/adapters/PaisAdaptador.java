package clinicalhouse.com.clinova.pais.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.pais.application.dtos.PaisDTO;
import clinicalhouse.com.clinova.pais.application.ports.PaisPuerto;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNotFoundException;
import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.repository.PaisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;


@RequiredArgsConstructor
@Service
public class PaisAdaptador implements PaisPuerto {

    private final PaisRepository paisRepository;
    @Override
    public Pais crearPais(PaisDTO paisDTO) {
        PaisEntidad paisEntidad = new PaisEntidad(paisDTO, LocalDateTime.now(ZoneId.of("America/Bogota")));
        paisEntidad.setCreadoPor("pues por mi");
        paisEntidad.setModificadoPor("pues por mi");
        paisRepository.save(paisEntidad);
        return  PaisMapper.toPais(paisEntidad);
    }

    @Override
    public Pais obtenerPaisPorId(Long id) {
        return paisRepository.findById(id).map(PaisMapper::toPais).orElseThrow(PaisNotFoundException::new);
    }

    @Override
    public List<Pais> obtenerPaises() {
        return paisRepository.findAll().stream().map(PaisMapper::toPais).toList();
    }

    @Override
    public Pais actualizarPaisPorId(Long id, PaisDTO paisDTO) {
        return paisRepository.findById(id).map((paisEntidad)->{
            if(paisDTO.sigla() != null){
                paisEntidad.setSigla(paisDTO.sigla());
            }
            if(paisDTO.nombre() != null){
                paisEntidad.setNombre(paisDTO.nombre());
            }
            paisRepository.save(paisEntidad);
            return PaisMapper.toPais(paisEntidad);

        }).orElseThrow(PaisNotFoundException::new);
    }

    @Override
    public String eliminarPaisPorId(Long id) {
        PaisEntidad paisEntidad = paisRepository.findById(id).orElseThrow(PaisNotFoundException::new);
        paisRepository.delete(paisEntidad);
        return "País eliminado correctamente";
    }
}
