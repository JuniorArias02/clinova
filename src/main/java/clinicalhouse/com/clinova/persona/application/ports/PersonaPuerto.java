package clinicalhouse.com.clinova.persona.application.ports;

import clinicalhouse.com.clinova.persona.application.dtos.PersonaDTO;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaResponseDTO;
import clinicalhouse.com.clinova.persona.domain.model.Persona;

public interface PersonaPuerto {
    PersonaResponseDTO crearPersona(PersonaDTO personaDTO);
    Persona obtenerPersonaPorId(Long id);
    Persona obtenerPersonaPorDocumento(String documento);
    Persona obtenerPersonas();
    Persona actualizarPersonaPorId(Long id, PersonaDTO personaDTO);
    Void eliminarPersonaPorId(Long id);
}
