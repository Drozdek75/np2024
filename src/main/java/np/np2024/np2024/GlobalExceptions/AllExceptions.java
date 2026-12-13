package np.np2024.np2024.GlobalExceptions;

import java.time.Instant;
import java.util.Date;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import np.np2024.np2024.GlobalExceptions.models.*;

@ControllerAdvice
public class AllExceptions {

    @ExceptionHandler({ DataIntegrityViolationException.class })
    public ResponseEntity<Object> handleGloabExceptionIntegrity(DataIntegrityViolationException exception) {
        System.out.println(exception.toString());
        ServerErrorMessage error = new ServerErrorMessage();
        error.setStatusCode(HttpStatus.BAD_REQUEST.value());
        error.setErrorMessage("violazione integrità dati " + exception.toString());
        error.setDate(Instant.now().toEpochMilli());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
