package backend.exceções;

public class DevolucaoInvalidaException extends Exception {
    public DevolucaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}