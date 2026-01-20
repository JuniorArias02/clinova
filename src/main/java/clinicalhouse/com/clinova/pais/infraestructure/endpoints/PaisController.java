package clinicalhouse.com.clinova.pais.infraestructure.endpoints;

import clinicalhouse.com.clinova.pais.application.dtos.PaisDTO;
import clinicalhouse.com.clinova.pais.application.ports.PaisPuerto;
import clinicalhouse.com.clinova.pais.domain.model.Pais;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("pais")
@RequiredArgsConstructor
@RestController
public class PaisController {

    private final PaisPuerto paisPuerto;

    @PostMapping("/crear")
    public ResponseEntity<Pais> crearPais(@RequestBody PaisDTO paisDTO){
        return new ResponseEntity<>(paisPuerto.crearPais(paisDTO), HttpStatus.CREATED);
    }
    @GetMapping("/obtener/{id}")
    public ResponseEntity<Pais> obtenerPaisPorId(@PathVariable Long id){
        return new ResponseEntity<>(paisPuerto.obtenerPaisPorId(id), HttpStatus.OK);
    }
    @GetMapping("/obtener")
    public ResponseEntity<List<Pais>> obtenerPaises() {
        return new ResponseEntity<>(paisPuerto.obtenerPaises(), HttpStatus.OK);
    }
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarPaisPorId(@PathVariable Long id){
        return new ResponseEntity<>(paisPuerto.eliminarPaisPorId(id),HttpStatus.ACCEPTED);
    }
}
