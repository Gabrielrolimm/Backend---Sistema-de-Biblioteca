import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um usuário da biblioteca
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String email;
    private String phoneNumber;
    private List<Integer> borrowedItems;

    /**
     * Construtor para Usuário
     * 
     * @param id          O identificador único para o usuário
     * @param name        O nome do usuário
     * @param email       O email do usuário
     * @param phoneNumber O número de telefone do usuário
     */
    public User(int id, String name, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowedItems = new ArrayList<>();
    }

    /**
     * Adiciona um item emprestado à lista do usuário
     * 
     * @param itemId O ID do item emprestado
     */
    public void addBorrowedItem(int itemId) {
        if (!borrowedItems.contains(itemId)) {
            borrowedItems.add(itemId);
        }
    }

    /**
     * Remove um item emprestado da lista do usuário
     * 
     * @param itemId O ID do item devolvido
     * @return true se o item foi removido, false se não estava na lista
     */
    public boolean removeBorrowedItem(int itemId) {
        return borrowedItems.remove(Integer.valueOf(itemId));
    }

    /**
     * Verifica se o usuário pegou emprestado um item específico
     * 
     * @param itemId O ID do item a verificar
     * @return true se o usuário pegou o item emprestado, false caso contrário
     */
    public boolean hasBorrowedItem(int itemId) {
        return borrowedItems.contains(itemId);
    }

    /**
     * Obtém o número de itens que o usuário pegou emprestado
     * 
     * @return O número de itens emprestados
     */
    public int getBorrowedItemCount() {
        return borrowedItems.size();
    }

    // Getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Integer> getBorrowedItems() {
        return new ArrayList<>(borrowedItems);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Email: %s | Telefone: %s | Itens Emprestados: %d",
                id, name, email, phoneNumber, borrowedItems.size());
    }
}