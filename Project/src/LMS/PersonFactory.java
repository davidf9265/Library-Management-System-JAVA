package LMS;

/**
 * PersonFactory - Abstract Factory for creating different types of Persons.
 * Helps in decoupling person creation from Library class.
 */
public class PersonFactory {
    
    public static Person createPerson(char type, int id, String name, String address, int phone, double salary, int extra) {
        switch (Character.toLowerCase(type)) {
            case 'b':
                return new Borrower(id, name, address, phone);
            case 'c':
                return new Clerk(id, name, address, phone, salary, extra);
            case 'l':
                return new Librarian(id, name, address, phone, salary, extra);
            default:
                return null;
        }
    }
}
