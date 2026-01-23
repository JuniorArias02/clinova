package clinicalhouse.com.clinova.pais.infraestructure.endpoints;

import clinicalhouse.com.clinova.pais.application.dtos.PaisDTO;
import clinicalhouse.com.clinova.pais.application.ports.PaisPuerto;
import clinicalhouse.com.clinova.pais.domain.model.Pais;
import clinicalhouse.com.clinova.shared.StructureResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("pais")
@RequiredArgsConstructor
@RestController
public class PaisController {

    private final PaisPuerto paisPuerto;

    @PostMapping("/crear")
    public StructureResponses<Pais> crearPais(@RequestBody PaisDTO paisDTO){
        return new StructureResponses<>("Pais creado correctamente", paisPuerto.crearPais(paisDTO), HttpStatus.CREATED);
    }
    @GetMapping("/obtener/{id}")
    public StructureResponses<Pais> obtenerPaisPorId(@PathVariable Long id){
        return new StructureResponses<>("Pais encontrado", paisPuerto.obtenerPaisPorId(id), HttpStatus.OK);
    }
    @GetMapping("/obtener")
    public StructureResponses<List<Pais>> obtenerPaises() {
        return new StructureResponses<>("Paises encontrados", paisPuerto.obtenerPaises(), HttpStatus.OK);
    }
    @PutMapping("/actualizar/{id}")
    public StructureResponses<Pais> actualizarPaisPorId(@PathVariable Long id, @RequestBody PaisDTO paisDTO){
        return new StructureResponses<>("Pais actualizado correctamente", paisPuerto.actualizarPaisPorId(id, paisDTO), HttpStatus.OK);
    }
    @DeleteMapping("/eliminar/{id}")
    public StructureResponses<Void> eliminarPaisPorId(@PathVariable Long id){
        return new StructureResponses<>("Pais eliminado correctamente", paisPuerto.eliminarPaisPorId(id), HttpStatus.ACCEPTED);
    }

}
