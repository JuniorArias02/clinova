package clinicalhouse.com.clinova.persona.infraestructure.endpoints;

import clinicalhouse.com.clinova.persona.application.dtos.PersonaDTO;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaResponseDTO;
import clinicalhouse.com.clinova.persona.application.ports.PersonaPuerto;
import clinicalhouse.com.clinova.shared.StructureResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("persona")
@RestController
@RequiredArgsConstructor
public class PersonaController {
    private final PersonaPuerto personaPuerto;

    @PostMapping("/crear")
    public StructureResponses<PersonaResponseDTO> crearPersona(@RequestBody PersonaDTO personaDTO) {
        return new StructureResponses<>("Se ha creado exitosamente", personaPuerto.crearPersona(personaDTO), HttpStatus.ACCEPTED);
    }
}
