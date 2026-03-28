package LMS;

/**
 * BookFactory - Factory for creating Books.
 * Centralizes the logic of creating book objects with appropriate IDs.
 */
public class BookFactory {
    
    public static Book createBook(int id, String title, String subject, String author, boolean issued) {
        return new BookBuilder()
                .setId(id)
                .setTitle(title)
                .setSubject(subject)
                .setAuthor(author)
                .setIsIssued(issued)
                .build();
    }
}
