package clinicalhouse.com.clinova.tipodocumento.infraestructure.mappers;

import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;

public class TipoDocumentoMapper
{
   public static TipoDocumento toTipoDocumento(TipoDocumentoEntidad tipoDocumentoEntidad){
       return new TipoDocumento(tipoDocumentoEntidad);
   }
   public static TipoDocumentoEntidad tipoDocumentoEntidad(TipoDocumento tipoDocumento){
       return new  TipoDocumentoEntidad(tipoDocumento);
   }
}
