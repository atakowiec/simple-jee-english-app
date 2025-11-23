package pl.atakowiec.englishapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ExceptionResponse {
    private final String message;
    private final String error;
    private final int status;
    private Object data;
}
