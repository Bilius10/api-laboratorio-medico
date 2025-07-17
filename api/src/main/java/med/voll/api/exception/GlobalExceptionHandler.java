package med.voll.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import med.voll.api.exception.consulta.*;
import med.voll.api.exception.medico.EspecialidadeNotFoundException;
import med.voll.api.exception.medico.MedicoNotFoundException;
import med.voll.api.exception.paciente.PacienteNotFoundException;
import med.voll.api.exception.usuario.CreateTokenException;
import med.voll.api.exception.usuario.UsuarioExistsException;
import med.voll.api.exception.usuario.ValidationTokenException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({MedicoNotFoundException.class})
    public ResponseEntity<ExceptionResponse> handlerMedicoNotFoundException(
            MedicoNotFoundException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({PacienteNotFoundException.class})
    public ResponseEntity<ExceptionResponse> handlerPacienteNotFoundException(
            PacienteNotFoundException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({ConsultaNotFoundException.class})
    public ResponseEntity<ExceptionResponse> handlerConsultaNotFoundException(
            ConsultaNotFoundException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({MedicoHasConsultaException.class})
    public ResponseEntity<ExceptionResponse> handlerMedicoHasConsultaException(
            MedicoHasConsultaException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({PacienteHasConsultaException.class})
    public ResponseEntity<ExceptionResponse> handlerPacienteHasConsultaException(
            PacienteHasConsultaException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({EspecialidadeNotFoundException.class})
    public ResponseEntity<ExceptionResponse> handleEspecialidadeNotFoundException(
            EspecialidadeNotFoundException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({CreateTokenException.class})
    public ResponseEntity<ExceptionResponse> handleCreateTokenException(
            CreateTokenException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({UsuarioExistsException.class})
    public ResponseEntity<ExceptionResponse> handleUsuarioExistsException(
            UsuarioExistsException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({ValidationTokenException.class})
    public ResponseEntity<ExceptionResponse> handleValidationTokenException(
            ValidationTokenException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({ClinicaIsClosedException.class})
    public ResponseEntity<ExceptionResponse> handleClinicaIsClosedException(
            ClinicaIsClosedException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({AntecendenciaMenorQue30MinutosException.class})
    public ResponseEntity<ExceptionResponse> handleAntecendenciaMenorQue30MinutosException(
            AntecendenciaMenorQue30MinutosException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({PacienteJaPossuiConsultaNoDiaException.class})
    public ResponseEntity<ExceptionResponse> handlePacienteJaPossuiConsultaNoDiaException(
            PacienteJaPossuiConsultaNoDiaException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler({ConsultaForaDoHorarioPermitidoException.class})
    public ResponseEntity<ExceptionResponse> handleConsultaForaDoHorarioPermitidoException(
            ConsultaForaDoHorarioPermitidoException ex, HttpServletRequest request) {

        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI());

        return ResponseEntity.status(response.status()).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


}
