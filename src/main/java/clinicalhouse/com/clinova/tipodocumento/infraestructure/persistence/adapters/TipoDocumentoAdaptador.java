package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.pais.application.ports.PaisPuerto;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNullException;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import clinicalhouse.com.clinova.tipodocumento.application.dtos.TipoDocumentoDTO;
import clinicalhouse.com.clinova.tipodocumento.domain.exceptions.*;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import clinicalhouse.com.clinova.tipodocumento.application.ports.TipoDocumentoPuerto;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.mappers.TipoDocumentoMapper;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.repository.TipoDocumentoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
@RequiredArgsConstructor
@Service
public class TipoDocumentoAdaptador implements TipoDocumentoPuerto {
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final PaisPuerto paisPuerto;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public TipoDocumento crearTipoDocumento(TipoDocumentoDTO tipoDocumentoDTO) {
        validarCreacion(tipoDocumentoDTO);
        paisPuerto.obtenerPaisPorId(tipoDocumentoDTO.paisId());
        PaisEntidad paisEntidad = entityManager.getReference(PaisEntidad.class, tipoDocumentoDTO.paisId());
        TipoDocumentoEntidad tipoDocumentoEntidad = new TipoDocumentoEntidad();
        tipoDocumentoEntidad.setSigla(tipoDocumentoDTO.sigla());
        tipoDocumentoEntidad.setNombre(tipoDocumentoDTO.nombre());
        tipoDocumentoEntidad.setPais(paisEntidad);
        tipoDocumentoEntidad.setFechaCreacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
        tipoDocumentoEntidad.setCreadoPor("pues por mi");
        tipoDocumentoEntidad.setModificadoPor("pues por mi");
        tipoDocumentoRepository.save(tipoDocumentoEntidad);
        return new TipoDocumento(tipoDocumentoEntidad);
    }

    @Override
    public TipoDocumento obtenerTipoDocumentoPorId(Long id) {
        return TipoDocumentoMapper.toTipoDocumento(tipoDocumentoRepository.findById(id).orElseThrow(TipoDocumentoNotFoundException::new));
    }

    @Override
    public List<TipoDocumento> obtenerTipoDocumentoPorPais(Long paisId) {
        return  tipoDocumentoRepository.findByPaisId(paisId).stream().map(TipoDocumentoMapper::toTipoDocumento).toList();
    }

    @Override
    public List<TipoDocumento> obtenerTiposDocumento() {
        return  tipoDocumentoRepository.findAll().stream().map(TipoDocumentoMapper::toTipoDocumento).toList();
    }

    @Override
    public TipoDocumento actualizarTipoDocumentoPorId(Long id, TipoDocumentoDTO tipoDocumentoDTO) {
        return tipoDocumentoRepository.findById(id).map(tipoDocumentoEntidad -> {
            if(tipoDocumentoDTO.sigla() != null){
                tipoDocumentoEntidad.setSigla(tipoDocumentoDTO.sigla());
            }
            if(tipoDocumentoDTO.nombre() != null){
                tipoDocumentoEntidad.setNombre(tipoDocumentoDTO.nombre());
            }
            if(tipoDocumentoDTO.paisId() != null){
                paisPuerto.obtenerPaisPorId(tipoDocumentoDTO.paisId());
                PaisEntidad paisEntidad = entityManager.getReference(PaisEntidad.class, tipoDocumentoDTO.paisId());
                tipoDocumentoEntidad.setPais(paisEntidad);
            }
            tipoDocumentoEntidad.setFechaModificacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
            tipoDocumentoEntidad.setModificadoPor("pues por mi");
            tipoDocumentoRepository.save(tipoDocumentoEntidad);
            return TipoDocumentoMapper.toTipoDocumento(tipoDocumentoEntidad);
        }).orElseThrow(TipoDocumentoNotFoundException::new);
    }

    @Override
    public Void eliminarTipoDocumentoPorId(Long id) {
        tipoDocumentoRepository.findById(id).orElseThrow(TipoDocumentoNotFoundException::new);
        tipoDocumentoRepository.deleteById(id);
        return null;
    }

    public void validarCreacion(TipoDocumentoDTO tipoDocumentoDTO){
        if(tipoDocumentoDTO.sigla().isBlank() && tipoDocumentoDTO.nombre().isEmpty()){
            throw new TipoDocumentoSiglaNullException();
        }
        if(tipoDocumentoDTO.nombre().isBlank() && tipoDocumentoDTO.nombre().isEmpty()){
            throw new TipoDocumentoNombreNullException();
        }
        if(existsByNombre(tipoDocumentoDTO.nombre())){
            throw new TipoDocumentoNombreAlreadyExistsException();
        }
        if(existsBySigla(tipoDocumentoDTO.sigla())){
            throw new TipoDocumentoSiglaAlreadyExistsException();
        }
        if(tipoDocumentoDTO.paisId() == null){
            throw new PaisNullException();
        }
    }

    public boolean existsByNombre(String nombre){
        return tipoDocumentoRepository.existsByNombre(nombre);
    }
    public boolean existsBySigla(String sigla){
        return tipoDocumentoRepository.existsBySigla(sigla);
    }

}
