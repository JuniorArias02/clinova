package clinicalhouse.com.clinova.departamento.infraestructure.endpoints;

import clinicalhouse.com.clinova.departamento.application.dtos.DepartamentoDTO;
import clinicalhouse.com.clinova.departamento.application.ports.DepartamentoPuerto;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.shared.StructureResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/departamento")
@RequiredArgsConstructor
@RestController
public class DepartamentoController {

    private final DepartamentoPuerto departamentoPuerto;

    @PostMapping("/crear")
    public StructureResponses<Departamento> crearDepartamento(@RequestBody DepartamentoDTO departamentoDTO){
        return new StructureResponses<>("Departamento creado", departamentoPuerto.crearDepartamento(departamentoDTO), HttpStatus.CREATED);
    }
    @GetMapping("/obtener/{id}")
    public StructureResponses<Departamento> obtenerDepartamentoPorId(@PathVariable Long id){
        return new StructureResponses<>("Departamentoencontrado", departamentoPuerto.obtenerDepartamentoPorId(id), HttpStatus.OK);
    }
    @GetMapping("/obtener")
    public StructureResponses<List<Departamento>> obtenerDepartamentos(){
        return new StructureResponses<>("Departamento encontrados", departamentoPuerto.obtenerDepartamentos(), HttpStatus.OK);
    }
    @GetMapping("/obtener-pais/{paisId}")
    public StructureResponses<List<Departamento>> obtenerDepartamentoPorPaisId(@PathVariable Long paisId){
        return new StructureResponses<>("Departamentos encontrados", departamentoPuerto.obtenerDepartamentoPorPaisId(paisId), HttpStatus.OK);
    }
    @PutMapping("/actualizar/{id}")
    public StructureResponses<Departamento> actualizarDepartamentoPorId(@PathVariable Long id, @RequestBody DepartamentoDTO departamentoDTO){
        return new StructureResponses<>("Departamento actualizado", departamentoPuerto.actualizarDepartamentoPorId(id, departamentoDTO), HttpStatus.OK);
    }
    @DeleteMapping("/eliminar/{id}")
    public StructureResponses<Void> eliminarDepartamentoPorId(@PathVariable Long id){
        return new StructureResponses<>("Departamento eliminado", departamentoPuerto.eliminarDepartamentoPorId(id), HttpStatus.OK);
    }
}
