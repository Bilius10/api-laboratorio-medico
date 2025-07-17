package med.voll.api.exception.consulta;

public class ClinicaIsClosedException extends RuntimeException{

    public ClinicaIsClosedException(String message) {
        super(message);
    }
}
