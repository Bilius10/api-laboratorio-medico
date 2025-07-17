package med.voll.api.exception;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ExceptionResponse(LocalDateTime timestamp,
                                HttpStatus status,
                                String message,
                                String path) {
}
