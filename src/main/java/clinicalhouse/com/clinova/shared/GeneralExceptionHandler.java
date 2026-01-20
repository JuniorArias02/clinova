package clinicalhouse.com.clinova.shared;

import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GeneralExceptionHandler {

    @ExceptionHandler(PaisNotFoundException.class)
    public ResponseEntity<String> handlePaisNotFoundException(PaisNotFoundException ex) {
        return new ResponseEntity<>("Pais no encontrado", HttpStatus.NOT_FOUND);
    }

}
