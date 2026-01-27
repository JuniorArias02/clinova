package clinicalhouse.com.clinova.persona.application.dtos;

import clinicalhouse.com.clinova.persona.domain.model.EstadoCivil;
import clinicalhouse.com.clinova.persona.domain.model.Sexo;

import java.util.Date;

public record PersonaResponseDTO(Long personaId, String tipoDocumento, String paisNacimiento, String departamentoNacimiento, String paisResidencia,
                                 String departamentoResidencia, String ciudadResidencia, Sexo genero, EstadoCivil estadoCivil, String direccionResidencia,
                                 String identificacion, String primerNombre, String ciudadNacimientoId,
                                 String segundoNombre, String primerApellido, String segundoApellido, Date fechaNacimiento, Long numeroTelefonico,
                                 String correoElectronico,
                                 String   nombreContactoEmergencia, Long telefonoEmergencia, String parentescoEmergencia) {
}
