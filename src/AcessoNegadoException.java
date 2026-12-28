public class AcessoNegadoException extends Exception{ //acesso negado, é um exception vai servir para encerrar o método no proxy caso não está verificado
    public AcessoNegadoException(String message) { 
        super(message);
    }
    
}