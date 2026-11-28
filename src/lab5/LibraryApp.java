package lab5;

public class LibraryApp {

    private static LibrarianController librarian = new LibrarianController();

    private static void addMember(String name) {
        librarian.addMember(name);
    }

    private static void addPaperBook(String title) {
        librarian.addPaperBook(title);
    }

    private static void addEBook(String title) {
        librarian.addEBook(title);
    }

    private static void addAudioBook(String title) {
        librarian.addAudioBook(title);
    }

    private static void borrowBook(String title, String name) {
        librarian.borrowBookByMember(title, name);
    }

    private static void returnBook(String title, String name) {
        librarian.returnBookByMember(title, name);
    }

    public static void main(String[] args) {

        System.out.println(" *** Library management system demo *** ");

        addPaperBook("Dune");
        addMember("Alice");
        borrowBook("Dune", "Alice");
        returnBook("Dune", "Alice");

        System.out.println("\n *** Adding different book types:");
        addPaperBook("Dune");
        addEBook("Java Programming");
        addAudioBook("The Hobbit");

        System.out.println("\n *** Adding members:");
        addMember("Bob");

        librarian.borrowBookByMember("Dune", "Alice");
        librarian.borrowBookByMember("Java Programming", "Alice");
        librarian.borrowBookByMember("The Hobbit", "Bob");

        System.out.println("\n *** Books borrowed by Alice:");
        librarian.showMemberBooks("Alice");

        System.out.println("\n *** Books borrowed by Bob:");
        librarian.showMemberBooks("Bob");

        librarian.returnBookByMember("Dune", "Alice");
        librarian.returnBookByMember("Java Programming", "Alice");
        librarian.returnBookByMember("The Hobbit", "Bob");
    }
}
