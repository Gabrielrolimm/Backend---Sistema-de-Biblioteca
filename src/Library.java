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
            System.out.println("3. Gerenciar usuários");
            System.out.println("4. Gerenciar itens");
            System.out.println("5. Salvar e sair");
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
                        userManagementMenu();
                        break;
                    case 4:
                        itemManagementMenu();
                        break;
                    case 5:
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
     * Menu de gerenciamento de usuários
     */
    private void userManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n----- GERENCIAMENTO DE USUÁRIOS -----");
            System.out.println("1. Visualizar todos os usuários");
            System.out.println("2. Visualizar itens emprestados de um usuário");
            System.out.println("3. Deletar usuário");
            System.out.println("4. Voltar ao menu principal");
            System.out.print("Digite sua escolha: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        viewAllUsers();
                        break;
                    case 2:
                        viewUserBorrowedItems();
                        break;
                    case 3:
                        deleteUser();
                        break;
                    case 4:
                        back = true;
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
     * Menu de gerenciamento de itens
     */
    private void itemManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n----- GERENCIAMENTO DE ITENS -----");
            System.out.println("1. Visualizar todos os itens");
            System.out.println("2. Pesquisar itens");
            System.out.println("3. Emprestar um item");
            System.out.println("4. Devolver um item");
            System.out.println("5. Voltar ao menu principal");
            System.out.print("Digite sua escolha: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        viewAllItems();
                        break;
                    case 2:
                        searchItems();
                        break;
                    case 3:
                        borrowItem();
                        break;
                    case 4:
                        returnItem();
                        break;
                    case 5:
                        back = true;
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
            System.out.print("Digite o nome (ou 'cancelar' para voltar): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            System.out.print("Digite o email (ou 'cancelar' para voltar): ");
            String email = scanner.nextLine().trim();

            if (email.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            System.out.print("Digite o número de telefone (ou 'cancelar' para voltar): ");
            String phoneNumber = scanner.nextLine().trim();

            if (phoneNumber.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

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
        System.out.println("4. Cancelar");
        System.out.print("Digite o tipo de item: ");

        try {
            int type = Integer.parseInt(scanner.nextLine().trim());

            if (type == 4) {
                System.out.println("Operação cancelada.");
                return;
            }

            if (type < 1 || type > 3) {
                System.out.println("Tipo de item inválido.");
                return;
            }

            System.out.print("Digite o título (ou 'cancelar' para voltar): ");
            String title = scanner.nextLine().trim();

            if (title.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            System.out.print("Digite o autor/criador (ou 'cancelar' para voltar): ");
            String author = scanner.nextLine().trim();

            if (author.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            System.out.print("Digite o ano de publicação (ou 'cancelar' para voltar): ");
            String yearInput = scanner.nextLine().trim();

            if (yearInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int year = Integer.parseInt(yearInput);

            System.out.print("Digite a editora (ou 'cancelar' para voltar): ");
            String publisher = scanner.nextLine().trim();

            if (publisher.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            if (title.isEmpty() || author.isEmpty() || publisher.isEmpty()) {
                System.out.println("Título, autor e editora são obrigatórios.");
                return;
            }

            LibraryItem item = null;

            switch (type) {
                case 1: // Livro
                    System.out.print("Digite o número de páginas (ou 'cancelar' para voltar): ");
                    String pageInput = scanner.nextLine().trim();

                    if (pageInput.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    int pageCount = Integer.parseInt(pageInput);

                    System.out.print("Digite o ISBN (ou 'cancelar' para voltar): ");
                    String isbn = scanner.nextLine().trim();

                    if (isbn.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    System.out.print("Digite o gênero (ou 'cancelar' para voltar): ");
                    String bookGenre = scanner.nextLine().trim();

                    if (bookGenre.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    item = new Book(nextItemId++, title, author, year, publisher, pageCount, isbn, bookGenre);
                    break;

                case 2: // DVD
                    System.out.print("Digite a duração em minutos (ou 'cancelar' para voltar): ");
                    String durationInput = scanner.nextLine().trim();

                    if (durationInput.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    int duration = Integer.parseInt(durationInput);

                    System.out.print("Digite o diretor (ou 'cancelar' para voltar): ");
                    String director = scanner.nextLine().trim();

                    if (director.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    System.out.print("Digite o gênero (ou 'cancelar' para voltar): ");
                    String dvdGenre = scanner.nextLine().trim();

                    if (dvdGenre.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    System.out.print("Digite a classificação (ou 'cancelar' para voltar): ");
                    String rating = scanner.nextLine().trim();

                    if (rating.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    item = new DVD(nextItemId++, title, author, year, publisher, duration, director, dvdGenre, rating);
                    break;

                case 3: // Revista
                    System.out.print("Digite o número da edição (ou 'cancelar' para voltar): ");
                    String issueNumber = scanner.nextLine().trim();

                    if (issueNumber.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    System.out.print("Digite a categoria (ou 'cancelar' para voltar): ");
                    String category = scanner.nextLine().trim();

                    if (category.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    System.out.print("É mensal? (s/n ou 'cancelar' para voltar): ");
                    String monthlyInput = scanner.nextLine().trim();

                    if (monthlyInput.equalsIgnoreCase("cancelar")) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    boolean isMonthly = monthlyInput.toLowerCase().startsWith("s");

                    item = new Magazine(nextItemId++, title, author, year, publisher, issueNumber, category, isMonthly);
                    break;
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
        System.out.println("3. Cancelar");
        System.out.print("Digite o tipo de pesquisa: ");

        try {
            int searchType = Integer.parseInt(scanner.nextLine().trim());

            if (searchType == 3) {
                System.out.println("Operação cancelada.");
                return;
            }

            if (searchType < 1 || searchType > 2) {
                System.out.println("Tipo de pesquisa inválido.");
                return;
            }

            System.out.print("Digite o termo de pesquisa (ou 'cancelar' para voltar): ");
            String searchTerm = scanner.nextLine().trim();

            if (searchTerm.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            if (searchTerm.isEmpty()) {
                System.out.println("O termo de pesquisa não pode estar vazio.");
                return;
            }

            List<LibraryItem> results = new ArrayList<>();
            searchTerm = searchTerm.toLowerCase();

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
            System.out.print("Digite o ID do usuário (ou 'cancelar' para voltar): ");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int userId = Integer.parseInt(userInput);

            User user = findUserById(userId);
            if (user == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            System.out.print("Digite o ID do item (ou 'cancelar' para voltar): ");
            String itemInput = scanner.nextLine().trim();

            if (itemInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int itemId = Integer.parseInt(itemInput);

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

            // Confirmar o empréstimo
            System.out.println("Usuário: " + user.getName() + " (" + user.getEmail() + ")");
            System.out.println("Item: " + item.getTitle() + " - " + item.getAuthor());
            System.out.print("Confirmar empréstimo? (s/n): ");
            String confirm = scanner.nextLine().trim();

            if (!confirm.equalsIgnoreCase("s") && !confirm.equalsIgnoreCase("sim")) {
                System.out.println("Operação cancelada.");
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
            System.out.print("Digite o ID do usuário (ou 'cancelar' para voltar): ");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int userId = Integer.parseInt(userInput);

            User user = findUserById(userId);
            if (user == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            // Mostrar itens emprestados pelo usuário
            if (user.getBorrowedItems().isEmpty()) {
                System.out.println("Este usuário não possui itens emprestados.");
                return;
            }

            System.out.println("Itens emprestados por " + user.getName() + ":");
            for (Integer itemId : user.getBorrowedItems()) {
                LibraryItem item = items.get(itemId);
                if (item != null) {
                    System.out.println("ID: " + itemId + " - " + item.getTitle() + " (" + item.getAuthor() + ")");
                }
            }

            System.out.print("Digite o ID do item a ser devolvido (ou 'cancelar' para voltar): ");
            String itemInput = scanner.nextLine().trim();

            if (itemInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int itemId = Integer.parseInt(itemInput);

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

            // Confirmar a devolução
            System.out.println("Usuário: " + user.getName() + " (" + user.getEmail() + ")");
            System.out.println("Item: " + item.getTitle() + " - " + item.getAuthor());
            System.out.print("Confirmar devolução? (s/n): ");
            String confirm = scanner.nextLine().trim();

            if (!confirm.equalsIgnoreCase("s") && !confirm.equalsIgnoreCase("sim")) {
                System.out.println("Operação cancelada.");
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
            System.out.print("Digite o ID do usuário (ou 'cancelar' para voltar): ");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int userId = Integer.parseInt(userInput);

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
     * Deleta um usuário da biblioteca
     */
    private void deleteUser() {
        System.out.println("\n----- Deletar Usuário -----");

        if (users.isEmpty()) {
            System.out.println("Nenhum usuário encontrado.");
            return;
        }

        // Mostrar todos os usuários primeiro
        System.out.println("Usuários disponíveis:");
        for (User user : users) {
            System.out.println("ID: " + user.getId() + " - " + user.getName() + " (" + user.getEmail() + ")");
        }

        try {
            System.out.print("Digite o ID do usuário a ser deletado (ou 'cancelar' para voltar): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("cancelar")) {
                System.out.println("Operação cancelada.");
                return;
            }

            int userId = Integer.parseInt(input);

            User userToDelete = findUserById(userId);
            if (userToDelete == null) {
                System.out.println("Usuário não encontrado.");
                return;
            }

            // Verificar se o usuário tem itens emprestados
            if (!userToDelete.getBorrowedItems().isEmpty()) {
                System.out.println("ATENÇÃO: Este usuário possui " + userToDelete.getBorrowedItems().size()
                        + " item(s) emprestado(s).");
                System.out.println("Itens emprestados:");
                for (Integer itemId : userToDelete.getBorrowedItems()) {
                    LibraryItem item = items.get(itemId);
                    if (item != null) {
                        System.out.println("- " + item.getTitle());
                    }
                }

                System.out.print("Deseja continuar mesmo assim? (s/n): ");
                String confirm = scanner.nextLine().trim();

                if (!confirm.equalsIgnoreCase("s") && !confirm.equalsIgnoreCase("sim")) {
                    System.out.println("Operação cancelada.");
                    return;
                }

                // Devolver todos os itens emprestados automaticamente
                for (Integer itemId : new ArrayList<>(userToDelete.getBorrowedItems())) {
                    LibraryItem item = items.get(itemId);
                    if (item instanceof Borrowable) {
                        ((Borrowable) item).returnItem();
                        userToDelete.removeBorrowedItem(itemId);
                    }
                }
                System.out.println("Todos os itens emprestados foram devolvidos automaticamente.");
            }

            // Confirmar a exclusão
            System.out.print("Tem certeza que deseja deletar o usuário '" + userToDelete.getName() + "'? (s/n): ");
            String finalConfirm = scanner.nextLine().trim();

            if (finalConfirm.equalsIgnoreCase("s") || finalConfirm.equalsIgnoreCase("sim")) {
                users.remove(userToDelete);
                System.out.println("Usuário deletado com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um ID numérico válido.");
        } catch (Exception e) {
            System.out.println("Erro ao deletar usuário: " + e.getMessage());
        }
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