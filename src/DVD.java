/**
 * Classe que representa um DVD na biblioteca
 */
public class DVD extends LibraryItem implements Borrowable {
    private int duration; // Duração em minutos
    private String director;
    private String genre;
    private String rating;
    private boolean borrowed;
    private int borrowedBy;

    /**
     * Construtor para DVD
     * 
     * @param id              O identificador único para o DVD
     * @param title           O título do DVD
     * @param author          O ator principal/diretor do DVD
     * @param publicationYear O ano em que o DVD foi publicado
     * @param publisher       A distribuidora do DVD
     * @param duration        A duração do DVD em minutos
     * @param director        O diretor do DVD
     * @param genre           O gênero do DVD
     * @param rating          A classificação do DVD
     */
    public DVD(int id, String title, String author, int publicationYear, String publisher,
            int duration, String director, String genre, String rating) {
        super(id, title, author, publicationYear, publisher);
        this.duration = duration;
        this.director = director;
        this.genre = genre;
        this.rating = rating;
        this.borrowed = false;
        this.borrowedBy = -1;
    }

    @Override
    public String getDescription() {
        return String.format("%s | Diretor: %s | Gênero: %s | Duração: %d min | Classificação: %s",
                toString(), director, genre, duration, rating);
    }

    @Override
    public String getItemType() {
        return "DVD";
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
    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }
}