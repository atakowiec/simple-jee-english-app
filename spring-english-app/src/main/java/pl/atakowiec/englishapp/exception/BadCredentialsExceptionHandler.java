package pl.atakowiec.englishapp.exception;

import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.atakowiec.englishapp.dto.ExceptionResponse;

@RestControllerAdvice
@Order(0)
public class BadCredentialsExceptionHandler {
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionResponse> handleHttpException(BadCredentialsException ex) {
        return new HttpException(401, ex.getMessage()).toResponseEntity();
    }
}

