package clinicalhouse.com.clinova.shared;

import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreAlreadyExistsException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreNullException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNotFoundException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreAlreadyExistsException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreNullException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNotFoundException;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNotFoundException;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNullException;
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
}