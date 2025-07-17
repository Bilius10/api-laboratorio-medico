package med.voll.api.exception.consulta;

public class AntecendenciaMenorQue30MinutosException extends RuntimeException{

    public AntecendenciaMenorQue30MinutosException(String message) {
        super(message);
    }
}
