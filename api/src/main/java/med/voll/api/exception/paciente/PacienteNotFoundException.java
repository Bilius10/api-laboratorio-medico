package med.voll.api.exception.paciente;

public class PacienteNotFoundException extends RuntimeException{
    public PacienteNotFoundException(String message) {
        super(message);
    }
}
