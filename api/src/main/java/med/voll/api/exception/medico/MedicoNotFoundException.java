package med.voll.api.exception.medico;

public class MedicoNotFoundException extends RuntimeException{
    public MedicoNotFoundException(String message) {
        super(message);
    }
}
