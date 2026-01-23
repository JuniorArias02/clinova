package clinicalhouse.com.clinova.tipodocumento.infraestructure.mappers;

import clinicalhouse.com.clinova.pais.infraestructure.mappers.PaisMapper;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;

public class TipoDocumentoMapper
{
   public static TipoDocumento tipoDocumento(TipoDocumentoEntidad tipoDocumentoEntidad){
       return new TipoDocumento(tipoDocumentoEntidad);
   }
}
