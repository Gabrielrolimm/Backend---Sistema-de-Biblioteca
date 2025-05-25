import java.io.Serializable;

/**
 * Classe base abstrata para todos os itens da biblioteca
 */
public abstract class LibraryItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String author;
    private int publicationYear;
    private String publisher;

    /**
     * Construtor para LibraryItem
     * 
     * @param id              O identificador único para o item da biblioteca
     * @param title           O título do item
     * @param author          O autor ou criador do item
     * @param publicationYear O ano em que o item foi publicado
     * @param publisher       A editora do item
     */
    public LibraryItem(int id, String title, String author, int publicationYear, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
    }

    /**
     * Método abstrato para obter uma descrição do item
     * 
     * @return Uma descrição detalhada do item da biblioteca
     */
    public abstract String getDescription();

    /**
     * Método abstrato para obter o tipo do item da biblioteca
     * 
     * @return O tipo do item da biblioteca como uma string
     */
    public abstract String getItemType();

    // Getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Título: %s | Autor: %s | Ano: %d | Tipo: %s",
                id, title, author, publicationYear, getItemType());
    }
}