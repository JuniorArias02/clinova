package clinicalhouse.com.clinova.persona.application.dtos;

import clinicalhouse.com.clinova.persona.domain.model.EstadoCivil;
import clinicalhouse.com.clinova.persona.domain.model.Sexo;

import java.util.Date;

public record PersonaDTO(Long tipoDocumentoId, Long paisNacimientoId, Long departamentoNacimientoId, Long paisResidenciaId,
                         Long departamentoResidenciaId, Long ciudadResidenciaId, Sexo genero, EstadoCivil estadoCivil, String direccionResidencia,
                         String identificacion, String primerNombre, Long ciudadNacimientoId,
                         String segundoNombre, String primerApellido, String segundoApellido, Date fechaNacimiento, Long numeroTelefonico,
                         String correoElectronico,
                         String nombreContactoEmergencia, Long telefonoContactoEmergencia, String parentescoContactoEmergencia) {
}
