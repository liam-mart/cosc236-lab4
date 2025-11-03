package lab4.library;

import java.util.List;

public class LibraryApp {

    private final Library library;
    private final LibrarianController librarian;

    public LibraryApp() {
        this.library = new Library();
        this.librarian = new LibrarianController(library);
    }

    public static void main(String[] args) {
        new LibraryApp().runDemo();
    }

    private void runDemo() {
        System.out.println("=== Library Management Demo ===");

        System.out.println("\n-- Adding Books --");
        System.out.println(librarian.addBook("Dune", "Frank Herbert"));
        System.out.println(librarian.addBook("1984", "George Orwell"));
        System.out.println(librarian.addBook("Moby Dick", "Herman Melville"));
        displayCatalog();

        System.out.println("\n-- Registering Members --");
        System.out.println(librarian.registerMember("Alice"));
        System.out.println(librarian.registerMember("Bob"));
        displayMembers();

        System.out.println("\n-- Lookup Use Cases --");
        System.out.println(librarian.lookupBook("1984"));
        System.out.println(librarian.lookupMember("Alice"));

        System.out.println("\n-- Borrow Book Use Case --");
        System.out.println(librarian.borrowBook("Dune", "Alice"));
        displayCatalog();

        System.out.println("\n-- Borrow Extension: Reject Request --");
        System.out.println(librarian.borrowBook("Dune", "Bob"));

        System.out.println("\n-- Return Book Use Case --");
        System.out.println(librarian.returnBook("Dune", "Alice"));
        displayCatalog();

        System.out.println("\n-- Borrow After Return --");
        System.out.println(librarian.borrowBook("Dune", "Bob"));
        displayCatalog();

        System.out.println("\n-- Display Borrowed Books --");
        System.out.println(librarian.listBorrowedBooks("alice"));
        System.out.println(librarian.listBorrowedBooks("bob"));

        System.out.println("\n-- Remove Book Use Case --");
        System.out.println(librarian.removeBook("Moby Dick", "Herman Melville"));
        displayCatalog();

        System.out.println("\n-- Remove Member Use Case --");
        System.out.println(librarian.removeMember("Bob"));
        displayMembers();

        System.out.println("\n-- Final Lookups --");
        System.out.println(librarian.lookupBook("Dune"));
        System.out.println(librarian.lookupMember("Bob"));

        System.out.println("\n=== Demo Complete ===");
    }

    public void displayMembers() {
        List<Member> members = librarian.listMembers();
        System.out.println("\nCurrent Members:");
        if (members.isEmpty()) {
            System.out.println("  (none)");
            return;
        }
        for (Member member : members) {
            System.out.println("  - " + member.getName() + " (ID: " + member.getMemberID() + ")");
        }
    }

    public void displayCatalog() {
        List<Book> catalog = librarian.listCatalog();
        System.out.println("\nCatalog:");
        if (catalog.isEmpty()) {
            System.out.println("  (no books)");
            return;
        }
        for (Book book : catalog) {
            String status = book.isAvailable() ? "available" : "checked out";
            System.out.println("  - " + book.getTitle() + " by " + book.getAuthor() + " (" + status + ")");
        }
    }
}
