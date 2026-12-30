package Excecoes;

public class EstadoValidateException extends RuntimeException {
    public EstadoValidateException() {
        super("O estado não foi localizado");
    }
}
