/**
 * Classe que representa um livro na biblioteca
 */
public class Book extends LibraryItem implements Borrowable {
    private int pageCount;
    private String isbn;
    private String genre;
    private boolean borrowed;
    private int borrowedBy;

    /**
     * Construtor para Livro
     * 
     * @param id              O identificador único para o livro
     * @param title           O título do livro
     * @param author          O autor do livro
     * @param publicationYear O ano em que o livro foi publicado
     * @param publisher       A editora do livro
     * @param pageCount       O número de páginas do livro
     * @param isbn            O ISBN do livro
     * @param genre           O gênero do livro
     */
    public Book(int id, String title, String author, int publicationYear, String publisher,
            int pageCount, String isbn, String genre) {
        super(id, title, author, publicationYear, publisher);
        this.pageCount = pageCount;
        this.isbn = isbn;
        this.genre = genre;
        this.borrowed = false;
        this.borrowedBy = -1;
    }

    @Override
    public String getDescription() {
        return String.format("%s | ISBN: %s | Gênero: %s | Páginas: %d",
                toString(), isbn, genre, pageCount);
    }

    @Override
    public String getItemType() {
        return "Livro";
    }

    @Override
    public boolean borrow(int userId) {
        if (!borrowed) {
            borrowed = true;
            borrowedBy = userId;
            return true;
        }
        return false;
    }

    @Override
    public boolean returnItem() {
        if (borrowed) {
            borrowed = false;
            borrowedBy = -1;
            return true;
        }
        return false;
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    public int getBorrowedBy() {
        return borrowedBy;
    }

    // Getters e setters
    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}