package med.voll.api.exception.usuario;

public class UsuarioExistsException extends RuntimeException{
    public UsuarioExistsException(String message) {
        super(message);
    }
}
