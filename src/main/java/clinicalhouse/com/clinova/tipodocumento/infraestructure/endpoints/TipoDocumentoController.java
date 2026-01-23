package clinicalhouse.com.clinova.tipodocumento.infraestructure.endpoints;

import clinicalhouse.com.clinova.shared.StructureResponses;
import clinicalhouse.com.clinova.tipodocumento.application.dtos.TipoDocumentoDTO;
import clinicalhouse.com.clinova.tipodocumento.application.ports.TipoDocumentoPuerto;
import clinicalhouse.com.clinova.tipodocumento.domain.model.TipoDocumento;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/tipo-documento")
@RequiredArgsConstructor
@RestController
public class TipoDocumentoController{
    private final TipoDocumentoPuerto tipoDocumentoPuerto;

    @PostMapping("/crear")
    public StructureResponses<TipoDocumento> crearTipoDocumento(@RequestBody TipoDocumentoDTO tipoDocumentoDTO){
        return new StructureResponses<>("Tipo de documento creado",tipoDocumentoPuerto.crearTipoDocumento(tipoDocumentoDTO), HttpStatus.CREATED);
    }
    @GetMapping("/obtener/{id}")
    public StructureResponses<TipoDocumento> obtenerTipoDocumentoPorId(@PathVariable Long id){
        return new StructureResponses<>("Tipo de documento encontrado",tipoDocumentoPuerto.obtenerTipoDocumentoPorId(id), HttpStatus.OK);
    }
    @GetMapping("/obtener")
    public StructureResponses<List<TipoDocumento>> obtenerTiposDocumento(){
        return new StructureResponses<>("Tipos de documento encontrados",tipoDocumentoPuerto.obtenerTiposDocumento(), HttpStatus.OK);
    }
    @GetMapping("/obtener-pais/{paisId}")
    public StructureResponses<List<TipoDocumento>> obtenerTipoDocumentoPorPais(@PathVariable Long paisId){
        return new StructureResponses<>("Tipos de documento encontrados",tipoDocumentoPuerto.obtenerTipoDocumentoPorPais(paisId), HttpStatus.OK);
    }
    @PutMapping("/actualizar/{id}")
    public StructureResponses<TipoDocumento> actualizarTipoDocumentoPorId(@PathVariable Long id, @RequestBody TipoDocumentoDTO tipoDocumentoDTO){
        return new StructureResponses<>("Tipo de documento actualizado",tipoDocumentoPuerto.actualizarTipoDocumentoPorId(id, tipoDocumentoDTO), HttpStatus.OK);
    }
    @DeleteMapping("/eliminar/{id}")
    public StructureResponses<Void> eliminarTipoDocumentoPorId(@PathVariable Long id){
        return new StructureResponses<>("Tipo de documento eliminado",tipoDocumentoPuerto.eliminarTipoDocumentoPorId(id), HttpStatus.OK);
    }
}
