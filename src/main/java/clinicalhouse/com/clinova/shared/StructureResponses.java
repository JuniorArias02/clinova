package clinicalhouse.com.clinova.shared;

import org.springframework.http.HttpStatus;

public class StructureResponses <D>{
    private String message;
    private D object;
    private HttpStatus status;

    public StructureResponses(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }
    public StructureResponses(String message , D object, HttpStatus status) {
        this.message = message;
        this.object = object;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public D getObject() {
        return object;
    }

    public void setObject(D object) {
        this.object = object;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }
}
