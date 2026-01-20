package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.tipodocumento.application.dtos.TipoDocumentoDTO;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import clinicalhouse.com.clinova.tipodocumento.domain.ports.TipoDocumentoPuerto;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.repository.TipoDocumentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class TipoDocumentoAdaptador implements TipoDocumentoPuerto {
    private final TipoDocumentoRepository tipoDocumentoRepository;
    @Override
    public TipoDocumento crearTipoDocumento(TipoDocumentoDTO tipoDocumentoDTO) {
        return new TipoDocumento();
    }

    @Override
    public TipoDocumento obtenerTipoDocumentoPorId(Long id) {
        return null;
    }

    @Override
    public List<TipoDocumento> obtenerTipoDocumentoPorPais(Long paisId) {
        return List.of();
    }

    @Override
    public List<TipoDocumento> obtenerTiposDocumento() {
        return List.of();
    }

    @Override
    public TipoDocumento actualizarTipoDocumentoPorId(Long id, TipoDocumentoDTO tipoDocumentoDTO) {
        return null;
    }

    @Override
    public void eliminarTipoDocumentoPorId(Long id) {

    }
}
