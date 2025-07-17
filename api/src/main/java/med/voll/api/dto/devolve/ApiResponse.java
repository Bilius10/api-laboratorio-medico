package med.voll.api.dto.devolve;

import org.springframework.http.HttpStatus;

public record ApiResponse<T>(HttpStatus status,
                             String message,
                             T data) {

}
