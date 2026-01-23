package clinicalhouse.com.clinova.tipodocumento.application.ports;

import clinicalhouse.com.clinova.tipodocumento.application.dtos.TipoDocumentoDTO;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;

import java.util.List;

public interface TipoDocumentoPuerto {
    TipoDocumento crearTipoDocumento(TipoDocumentoDTO tipoDocumentoDTO);
    TipoDocumento obtenerTipoDocumentoPorId(Long id);
    List<TipoDocumento> obtenerTipoDocumentoPorPais(Long paisId);
    List<TipoDocumento> obtenerTiposDocumento();
    TipoDocumento actualizarTipoDocumentoPorId(Long id, TipoDocumentoDTO tipoDocumentoDTO);
    Void eliminarTipoDocumentoPorId(Long id);

}
