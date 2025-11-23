package pl.atakowiec.englishapp.exception;

import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.atakowiec.englishapp.dto.ExceptionResponse;

@RestControllerAdvice
@Order()
public class ServerExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleHttpException(Exception ex) {
        return new HttpException(500, ex.getMessage()).toResponseEntity();
    }
}
