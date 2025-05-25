/**
 * Classe que representa uma revista na biblioteca
 * Revistas não são emprestáveis neste sistema, elas só podem ser consultadas na
 * biblioteca
 */
public class Magazine extends LibraryItem {
    private String issueNumber;
    private String category;
    private boolean isMonthly;

    /**
     * Construtor para Revista
     * 
     * @param id              O identificador único para a revista
     * @param title           O título da revista
     * @param author          A editora/editor da revista
     * @param publicationYear O ano em que a revista foi publicada
     * @param publisher       A editora da revista
     * @param issueNumber     O número da edição da revista
     * @param category        A categoria da revista
     * @param isMonthly       Se a revista é publicada mensalmente
     */
    public Magazine(int id, String title, String author, int publicationYear, String publisher,
            String issueNumber, String category, boolean isMonthly) {
        super(id, title, author, publicationYear, publisher);
        this.issueNumber = issueNumber;
        this.category = category;
        this.isMonthly = isMonthly;
    }

    @Override
    public String getDescription() {
        return String.format("%s | Edição: %s | Categoria: %s | Mensal: %s",
                toString(), issueNumber, category, isMonthly ? "Sim" : "Não");
    }

    @Override
    public String getItemType() {
        return "Revista";
    }

    // Getters e setters
    public String getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(String issueNumber) {
        this.issueNumber = issueNumber;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isMonthly() {
        return isMonthly;
    }

    public void setMonthly(boolean monthly) {
        isMonthly = monthly;
    }
}