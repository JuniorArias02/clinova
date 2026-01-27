package clinicalhouse.com.clinova.persona.domain.mappers;

import clinicalhouse.com.clinova.persona.application.dtos.PersonaDTO;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaResponseDTO;
import clinicalhouse.com.clinova.persona.domain.model.Persona;
import clinicalhouse.com.clinova.persona.infraestructure.persistence.entity.PersonaEntidad;

public class PersonaMapper {
    public static Persona personaEntidadtoPersona(PersonaEntidad personaEntidad){
        return new Persona(personaEntidad);
    }
    public static PersonaEntidad personaDTOToPersonaEntidad(PersonaDTO personaDTO){
        return new PersonaEntidad(personaDTO);
    }
    public static PersonaResponseDTO personaEntidadToResponseDTO(PersonaEntidad personaEntidad){
        return new PersonaResponseDTO(personaEntidad.getId(),personaEntidad.getTipoDocumento().getNombre(),personaEntidad.getPaisNacimiento().getNombre(),
                personaEntidad.getDepartamentoNacimiento().getNombre(),personaEntidad.getPaisResidencia().getNombre(),personaEntidad.getDepartamentoResidencia().getNombre()
        , personaEntidad.getCiudadResidencia().getNombre(), personaEntidad.getGenero(), personaEntidad.getEstadoCivil(), personaEntidad.getDireccionResidencia(), personaEntidad.getIdentificacion()
        , personaEntidad.getPrimerNombre(), personaEntidad.getCiudadNacimiento().getNombre(), personaEntidad.getSegundoNombre(), personaEntidad.getPrimerApellido(),
                personaEntidad.getSegundoApellido(), personaEntidad.getFechaNacimiento(), personaEntidad.getNumeroTelefonico(), personaEntidad.getCorreoElectronico(), personaEntidad.getNombreContactoEmergencia(),
                personaEntidad.getTelefonoContactoEmergencia(), personaEntidad.getParentescoContactoEmergencia());

    }
}
