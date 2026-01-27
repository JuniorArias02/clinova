package clinicalhouse.com.clinova.shared;

import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreAlreadyExistsException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreNullException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNotFoundException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreAlreadyExistsException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreNullException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNotFoundException;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNotFoundException;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNullException;
import clinicalhouse.com.clinova.persona.domain.exceptions.*;
import clinicalhouse.com.clinova.tipodocumento.domain.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.sql.SQLIntegrityConstraintViolationException;


@ControllerAdvice
public class GeneralExceptionHandler {

    @ExceptionHandler(PaisNotFoundException.class)
    public ResponseEntity<StructureResponses<Void>> handlePaisNotFoundException() {
        StructureResponses<Void> body = new StructureResponses<>("Pais no encontrado", null, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TipoDocumentoNotFoundException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoNotFoundException() {
        StructureResponses<Void> body = new StructureResponses<>("Tipo de documento no encontrado", null, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TipoDocumentoNombreNullException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoNombreNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El campo de nombre no puede ir nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TipoDocumentoSiglaNullException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoSiglaNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El campo de sigla no puede ir nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TipoDocumentoPaisNullException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoPaisNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El campo de pais no puede ir nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TipoDocumentoSiglaAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoSiglaAlreadyExistsException() {
        StructureResponses<Void> body = new StructureResponses<>("La sigla ya existe", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(TipoDocumentoNombreAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handleTipoDocumentoNombreAlreadyExistsException() {
        StructureResponses<Void> body = new StructureResponses<>("El nombre del tipo documento ya existe", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PaisNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePaisNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El pais no puede enviarse nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DepartamentoNotFoundException.class)
    public ResponseEntity<StructureResponses<Void>> handleDepartamentoNotFoundException() {
        StructureResponses<Void> body = new StructureResponses<>("Departamento no encontrado", null, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DepartamentoNombreNullException.class)
    public ResponseEntity<StructureResponses<Void>> handleDepartamentoNombreNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El nombre no puede ir nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DepartamentoNombreAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handleDepartamentoNombreAlreadyExistsException() {
        StructureResponses<Void> body = new StructureResponses<>("El departamento ya se encuentra registrado", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(CiudadNotFoundException.class)
    public ResponseEntity<StructureResponses<Void>> handleCiudadNotFoundException() {
        StructureResponses<Void> body = new StructureResponses<>("Ciudad no encontrada", null, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CiudadNombreNullException.class)
    public ResponseEntity<StructureResponses<Void>> handleCiudadNombreNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El nombre de la ciudad no puede ir nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CiudadNombreAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handleCiudadNombreAlreadyExists() {
        StructureResponses<Void> body = new StructureResponses<>("La ciudad ya se encuentra registrada", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<StructureResponses<Void>> handleSQLIntegrityConstraintViolationException() {
        StructureResponses<Void> body = new StructureResponses<>("No se puede eliminar porque uno o varios valores estan asociados a este valor", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PersonaCiudadResidenciaNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaCiudadResidenciaNullException() {
        StructureResponses<Void> body = new StructureResponses<>("La ciudad de residencia no puede ser nula", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaDepartamentoResidenciaNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaDepartamentoResidenciaNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El departamento de residencia no puede ser nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaPaisNacimientoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaPaisNacimientoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El país de nacimiento no puede ser nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaPaisResidenciaNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaPaisResidenciaNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El país de residencia no puede ser nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaCiudadNacimientoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaCiudadNacimientoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("La ciudad de nacimiento no puede ser nula", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaDepartamentoNacimientoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaDepartamentoNacimientoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El departamento de nacimiento no puede ser nulo", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaPrimerNombreNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaPrimerNombreNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El primer nombre no puede ser nulo o vacío", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaPrimerApellidoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaPrimerApellidoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El primer apellido no puede ser nulo o vacío", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaCorreoElectronicoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaCorreoElectronicoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("El correo electrónico no puede ser nulo o vacío", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaCorreoElectronicoAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaCorreoElectronicoAlreadyExistsException() {
        StructureResponses<Void> body = new StructureResponses<>("El correo electrónico ya se encuentra registrado", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PersonaAlreadyExistsException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaAlreadyExistsException() {
        StructureResponses<Void> body = new StructureResponses<>("La persona con esta identificación ya existe", null, HttpStatus.CONFLICT);
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PersonaDireccionResidenciaNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaDireccionResidenciaNullException() {
        StructureResponses<Void> body = new StructureResponses<>("La dirección de residencia no puede ser nula o vacía", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PersonaFechaNacimientoNullException.class)
    public ResponseEntity<StructureResponses<Void>> handlePersonaFechaNacimientoNullException() {
        StructureResponses<Void> body = new StructureResponses<>("La fecha de nacimiento no puede ser nula", null, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}
