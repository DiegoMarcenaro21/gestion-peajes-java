package oblig.diseno.diemau.peajes; 

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import oblig.diseno.diemau.peajes.modelo.PeajeException;

@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(PeajeException.class)
    public ResponseEntity<String> manejarException(PeajeException ex) {
        
       return ResponseEntity.status(299).body(ex.getMessage());
    }
}