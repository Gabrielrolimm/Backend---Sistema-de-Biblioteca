import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe para gerenciar a persistência de arquivos do sistema de biblioteca
 */
public class FileManager {
    private static final String USERS_FILE = "usuarios.dat";
    private static final String ITEMS_FILE = "itens.dat";

    /**
     * Salva usuários em um arquivo
     * 
     * @param users A lista de usuários a salvar
     * @throws LibraryException Se houver um erro ao salvar os usuários
     */
    public void saveUsers(List<User> users) throws LibraryException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            throw new LibraryException("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    /**
     * Carrega usuários de um arquivo
     * 
     * @return A lista de usuários carregada do arquivo, ou uma lista vazia se o
     *         arquivo não existir
     * @throws LibraryException Se houver um erro ao carregar os usuários
     */
    @SuppressWarnings("unchecked")
    public List<User> loadUsers() throws LibraryException {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new LibraryException("Erro ao carregar usuários: " + e.getMessage());
        }
    }

    /**
     * Salva itens da biblioteca em um arquivo
     * 
     * @param items O mapa de itens a salvar
     * @throws LibraryException Se houver um erro ao salvar os itens
     */
    public void saveItems(Map<Integer, LibraryItem> items) throws LibraryException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ITEMS_FILE))) {
            oos.writeObject(items);
        } catch (IOException e) {
            throw new LibraryException("Erro ao salvar itens: " + e.getMessage());
        }
    }

    /**
     * Carrega itens da biblioteca de um arquivo
     * 
     * @return O mapa de itens carregado do arquivo, ou um mapa vazio se o arquivo
     *         não existir
     * @throws LibraryException Se houver um erro ao carregar os itens
     */
    @SuppressWarnings("unchecked")
    public Map<Integer, LibraryItem> loadItems() throws LibraryException {
        File file = new File(ITEMS_FILE);
        if (!file.exists()) {
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<Integer, LibraryItem>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new LibraryException("Erro ao carregar itens: " + e.getMessage());
        }
    }
}