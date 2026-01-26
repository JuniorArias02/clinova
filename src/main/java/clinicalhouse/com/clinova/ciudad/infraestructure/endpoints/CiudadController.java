package clinicalhouse.com.clinova.ciudad.infraestructure.endpoints;

import clinicalhouse.com.clinova.ciudad.application.dtos.CiudadDTO;
import clinicalhouse.com.clinova.ciudad.application.ports.CiudadPuerto;
import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.shared.StructureResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RequestMapping("/ciudad")
@RequiredArgsConstructor
@RestController
public class CiudadController {

    private final CiudadPuerto ciudadPuerto;

    @PostMapping("/crear")
    public StructureResponses<Ciudad> crearCiudad(@RequestBody CiudadDTO ciudadDTO){
        return new StructureResponses<>("Ciudad creado", ciudadPuerto.crearCiudad(ciudadDTO), HttpStatus.CREATED);
    }
    @GetMapping("/obtener/{id}")
    public StructureResponses<Ciudad> obtenerCiudadPorId(@PathVariable Long id){
        return new StructureResponses<>("Ciudad encontrada", ciudadPuerto.obtenerCiudadPorId(id), HttpStatus.OK);
    }
    @GetMapping("/obtener")
    public StructureResponses<List<Ciudad>> obtenerCiudades(){
        return new StructureResponses<>("Ciudad encontrados", ciudadPuerto.obtenerCiudades(), HttpStatus.OK);
    }
    @GetMapping("/obtener-departamento/{paisId}")
    public StructureResponses<List<Ciudad>> obtenerCiudadPorDepartamentoId(@PathVariable Long paisId){
        return new StructureResponses<>("Ciudades encontradas", ciudadPuerto.obtenerCiudadPorDepartamentoId(paisId), HttpStatus.OK);
    }
    @PutMapping("/actualizar/{id}")
    public StructureResponses<Ciudad> actualizarCiudadPorId(@PathVariable Long id, @RequestBody CiudadDTO ciudadDTO){
        return new StructureResponses<>("Ciudad actualizada", ciudadPuerto.actualizarCiudadPorId(id, ciudadDTO), HttpStatus.OK);
    }
    @DeleteMapping("/eliminar/{id}")
    public StructureResponses<Void> eliminarCiudadPorId(@PathVariable Long id){
        return new StructureResponses<>("Ciudad eliminada", ciudadPuerto.eliminarCiudadPorId(id), HttpStatus.OK);
    }
}
