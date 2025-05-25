import java.util.*;

/**
 * Classe principal para o Sistema de Gerenciamento de Biblioteca
 */
public class Library {
    private List<User> users;
    private Map<Integer, LibraryItem> items;
    private FileManager fileManager;
    private Scanner scanner;
    private int nextUserId = 1;
    private int nextItemId = 1;

    /**
     * Construtor para Biblioteca
     * Inicializa a biblioteca e carrega dados dos arquivos
     */
    public Library() {
        fileManager = new FileManager();
        scanner = new Scanner(System.in);

        try {
            users = fileManager.loadUsers();
            items = fileManager.loadItems();

            // Encontrar o maior ID de usuário e item para definir os próximos IDs
            for (User user : users) {
                if (user.getId() >= nextUserId) {
                    nextUserId = user.getId() + 1;
                }
            }

            for (Integer itemId : items.keySet()) {
                if (itemId >= nextItemId) {
                    nextItemId = itemId + 1;
                }
            }
        } catch (LibraryException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
            users = new ArrayList<>();
            items = new HashMap<>();
        }
    }

    /**
     * Salva os dados da biblioteca em arquivos
     */
    private void saveData() {
        try {
            fileManager.saveUsers(users);
            fileManager.saveItems(items);
            System.out.println("Dados salvos com sucesso.");
        } catch (LibraryException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }

    /**
     * Exibe o menu principal e trata a entrada do usuário
     */
    public void start() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA =====");
            System.out.println("1. Adicionar novo usuário");
            System.out.println("2. Adicionar novo item");
            System.out.println("3. Visualizar todos os usuários");
            System.out.println("4. Visualizar todos os itens");
            System.out.println("5. Pesquisar itens");
            System.out.println("6. Emprestar um item");
            System.out.println("7. Devolver um item");
            System.out.println("8. Visualizar itens emprestados de um usuário");
            System.out.println("9. Salvar e sair");
            System.out.print("Digite sua escolha: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        addUser();
                        break;
                    case 2:
                        addItem();
                        break;
                    case 3:
                        viewAllUsers();
                        break;
                    case 4:
                        viewAllItems();
                        break;
                    case 5:
                        searchItems();
                        break;
                    case 6:
                        borrowItem();
                        break;
                    case 7:
                        returnItem();
                        break;
                    case 8:
                        viewUserBorrowedItems();
                        break;
                    case 9:
                        saveData();
                        exit = true;
                        System.out.println("Obrigado por usar o Sistema de Gerenciamento de Biblioteca!");
                        break;
                    default:
                        System.out.println("Escolha inválida. Por favor, tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    /**
     * Adiciona um novo usuário à biblioteca
     */
    private void addUser() {
        System.out.println("\n----- Adicionar Novo Usuário -----");

        try {
            System.out.print("Digite o nome: ");
            String name = scanner.nextLine().trim();

            System.out.print("Digite o email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Digite o número de telefone: ");
            String phoneNumber = scanner.nextLine().trim();

            if (name.isEmpty() || email.isEmpty() || phoneNumber.isEmpty()) {
                System.out.println("Todos os campos são obrigatórios.");
                return;
            }

            User user = new User(nextUserId++, name, email, phoneNumber);
            users.add(user);

            System.out.println("Usuário adicionado com sucesso: " + user);
        } catch (Exception e) {
            System.out.println("Erro ao adicionar usuário: " + e.getMessage());
        }
    }

    /**
     * Adiciona um novo item à biblioteca
     */
    private void addItem() {
        System.out.println("\n----- Adicionar Novo Item -----");
        System.out.println("1. Livro");
        System.out.println("2. DVD");
        System.out.println("3. Revista");
        System.out.print("Digite o tipo de item: ");

        try {
            int type = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Digite o título: ");
            String title = scanner.nextLine().trim();

            System.out.print("Digite o autor/criador: ");
            String author = scanner.nextLine().trim();

            System.out.print("Digite o ano de publicação: ");
            int year = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Digite a editora: ");
            String publisher = scanner.nextLine().trim();

            if (title.isEmpty() || author.isEmpty() || publisher.isEmpty()) {
                System.out.println("Título, autor e editora são obrigatórios.");
                return;
            }

            LibraryItem item = null;

            switch (type) {
                case 1: // Livro
                    System.out.print("Digite o número de páginas: ");
                    int pageCount = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Digite o ISBN: ");
                    String isbn = scanner.nextLine().trim();

                    System.out.print("Digite o gênero: ");
                    String bookGenre = scanner.nextLine().trim();

                    item = new Book(nextItemId++, title, author, year, publisher, pageCount, isbn, bookGenre);
                    break;

                case 2: // DVD
                    System.out.print("Digite a duração (minutos): ");
                    int duration = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Digite o diretor: ");
                    String director = scanner.nextLine().trim();

                    System.out.print("Digite o gênero: ");
                    String dvdGenre = scanner.nextLine().trim();

                    System.out.print("Digite a classificação: ");
                    String rating = scanner.nextLine().trim();

                    item = new DVD(nextItemId++, title, author, year, publisher, duration, director, dvdGenre, rating);
                    break;

                case 3: // Revista
                    System.out.print("Digite o número da edição: ");
                    String issueNumber = scanner.nextLine().trim();

                    System.out.print("Digite a categoria: ");
                    String category = scanner.nextLine().trim();

                    System.out.print("É mensal? (s/n): ");
                    boolean isMonthly = scanner.nextLine().trim().toLowerCase().startsWith("s");

                    item = new Magazine(nextItemId++, title, author, year, publisher, issueNumber, category, isMonthly);
                    break;

                default:
                    System.out.println("Tipo de item inválido.");
                    return;
            }

            items.put(item.getId(), item);
            System.out.println("Item adicionado com sucesso: " + item);

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite valores numéricos válidos.");
        } catch (Exception e) {
            System.out.println("Erro ao adicionar item: " + e.getMessage());
        }
    }

    /**
     * Exibe todos os usuários na biblioteca
     */
    private void viewAllUsers() {
        System.out.println("\n----- Todos os Usuários -----");

        if (users.isEmpty()) {
            System.out.println("Nenhum usuário encontrado.");
            return;
        }

        for (User user : users) {
            System.out.println(user);
        }
    }

    /**
     * Exibe todos os itens na biblioteca
     */
    private void viewAllItems() {
        System.out.println("\n----- Todos os Itens -----");

        if (items.isEmpty()) {
            System.out.println("Nenhum item encontrado.");
            return;
        }

        for (LibraryItem item : items.values()) {
            System.out.println(item.getDescription());
        }
    }

    /**
     * Pesquisa itens por título ou autor
     */
    private void searchItems() {
        System.out.println("\n----- Pesquisar Itens -----");
        System.out.println("1. Pesquisar por título");
        System.out.println("2. Pesquisar por autor");
        System.out.print("Digite o tipo de pesquisa: ");

        try {
            int searchType = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Digite o termo de pesquisa: ");
            String searchTerm = scanner.nextLine().trim().toLowerCase();

            if (searchTerm.isEmpty()) {
                System.out.println("O termo de pesquisa não pode estar vazio.");
                return;
            }

            List<LibraryItem> results = new ArrayList<>();

            for (LibraryItem item : items.values()) {
                boolean match = false;

                if (searchType == 1 && item.getTitle().toLowerCase().contains(searchTerm)) {
                    match = true;
                } else if (searchType == 2 && item.getAuthor().toLowerCase().contains(searchTerm)) {
                    match = true;
                }

                if (match) {
                    results.add(item);
                }
            }

            if (results.isEmpty()) {
                System.out.println("Nenhum item correspondente encontrado.");
                return;
            }

            System.out.println("\nResultados da pesquisa:");
            for (LibraryItem item : results) {
                System.out.println(item.getDescription());
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido.");
        }
    }

    /**
     * Permite que um usuário pegue um item emprestado
     */
    private void borrowItem() {
        System.out.println("\n----- Emprestar Item -----");

        try {
            System.out.print("Digite o ID do usuário: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            User user = findUserById(userId);
            if (user == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            System.out.print("Digite o ID do item: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());

            LibraryItem item = items.get(itemId);
            if (item == null) {
                System.out.println("Item não encontrado.");
                return;
            }

            if (!(item instanceof Borrowable)) {
                System.out.println("Este item não pode ser emprestado.");
                return;
            }

            Borrowable borrowable = (Borrowable) item;

            if (borrowable.isBorrowed()) {
                System.out.println("Este item já está emprestado.");
                return;
            }

            if (borrowable.borrow(userId)) {
                user.addBorrowedItem(itemId);
                System.out.println("Item emprestado com sucesso.");
            } else {
                System.out.println("Falha ao emprestar o item.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite IDs numéricos válidos.");
        } catch (Exception e) {
            System.out.println("Erro ao emprestar item: " + e.getMessage());
        }
    }

    /**
     * Permite que um usuário devolva um item emprestado
     */
    private void returnItem() {
        System.out.println("\n----- Devolver Item -----");

        try {
            System.out.print("Digite o ID do usuário: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            User user = findUserById(userId);
            if (user == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            System.out.print("Digite o ID do item: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());

            LibraryItem item = items.get(itemId);
            if (item == null) {
                System.out.println("Item não encontrado.");
                return;
            }

            if (!(item instanceof Borrowable)) {
                System.out.println("Este item não pode ser emprestado ou devolvido.");
                return;
            }

            Borrowable borrowable = (Borrowable) item;

            if (!user.hasBorrowedItem(itemId)) {
                System.out.println("Este usuário não pegou este item emprestado.");
                return;
            }

            if (borrowable.returnItem()) {
                user.removeBorrowedItem(itemId);
                System.out.println("Item devolvido com sucesso.");
            } else {
                System.out.println("Falha ao devolver o item.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite IDs numéricos válidos.");
        } catch (Exception e) {
            System.out.println("Erro ao devolver item: " + e.getMessage());
        }
    }

    /**
     * Exibe todos os itens emprestados por um usuário específico
     */
    private void viewUserBorrowedItems() {
        System.out.println("\n----- Visualizar Itens Emprestados do Usuário -----");

        try {
            System.out.print("Digite o ID do usuário: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            User user = findUserById(userId);
            if (user == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            List<Integer> borrowedItems = user.getBorrowedItems();

            if (borrowedItems.isEmpty()) {
                System.out.println("Este usuário não pegou nenhum item emprestado.");
                return;
            }

            System.out.println("\nItens emprestados por " + user.getName() + ":");

            for (Integer itemId : borrowedItems) {
                LibraryItem item = items.get(itemId);
                if (item != null) {
                    System.out.println(item.getDescription());
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um ID de usuário válido.");
        }
    }

    /**
     * Localiza um usuário pelo seu ID
     * 
     * @param userId O ID do usuário a ser localizado
     * @return O usuário com o ID especificado, ou null se não for encontrado
     */
    private User findUserById(int userId) {
        for (User user : users) {
            if (user.getId() == userId) {
                return user;
            }
        }
        return null;
    }

    /**
     * Método principal para iniciar a aplicação
     * 
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        Library library = new Library();
        library.start();
    }
}