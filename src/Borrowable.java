/**
 * Interface que define o contrato para itens que podem ser emprestados na
 * biblioteca
 */
public interface Borrowable {
    /**
     * Empresta o item para um usuário
     * 
     * @param userId O ID do usuário que está pegando o item emprestado
     * @return true se o item foi emprestado com sucesso, false caso contrário
     */
    boolean borrow(int userId);

    /**
     * Devolve um item emprestado
     * 
     * @return true se o item foi devolvido com sucesso, false caso contrário
     */
    boolean returnItem();

    /**
     * Verifica se o item está atualmente emprestado
     * 
     * @return true se o item está emprestado, false caso contrário
     */
    boolean isBorrowed();
}