package med.voll.api.exception.usuario;

public class ValidationTokenException extends RuntimeException{
    public ValidationTokenException(String message) {
        super(message);
    }
}
