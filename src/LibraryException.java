/**
 * Classe de exceção personalizada para erros do sistema de biblioteca
 */
public class LibraryException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Construtor com mensagem de erro
     * 
     * @param message A mensagem de erro
     */
    public LibraryException(String message) {
        super(message);
    }

    /**
     * Construtor com mensagem de erro e causa
     * 
     * @param message A mensagem de erro
     * @param cause   A causa da exceção
     */
    public LibraryException(String message, Throwable cause) {
        super(message, cause);
    }
}