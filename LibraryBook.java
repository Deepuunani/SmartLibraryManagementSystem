public class LibraryBook {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean issued;
    private int issueCount;

    public LibraryBook(int bookId, String title, String author, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.issued = false;
        this.issueCount = 0;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public int getIssueCount() {
        return issueCount;
    }

    public void increaseIssueCount() {
        issueCount++;
    }

    @Override
    public String toString() {
        return "Book ID: " + bookId +
                ", Title: " + title +
                ", Author: " + author +
                ", Category: " + category +
                ", Status: " + (issued ? "Issued" : "Available");
    }
}