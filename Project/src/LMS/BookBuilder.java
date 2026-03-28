package LMS;

/**
 * BookBuilder - Builder Pattern implementation for Book.
 * Allows step-by-step construction of Book objects.
 */
public class BookBuilder {
    private int id;
    private String title;
    private String subject;
    private String author;
    private boolean isIssued;

    public BookBuilder() {
        // Default values if needed
        this.id = -1;
        this.isIssued = false;
    }

    public BookBuilder setId(int id) {
        this.id = id;
        return this;
    }

    public BookBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    public BookBuilder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public BookBuilder setIsIssued(boolean isIssued) {
        this.isIssued = isIssued;
        return this;
    }

    public Book build() {
        return new Book(id, title, subject, author, isIssued);
    }
}
