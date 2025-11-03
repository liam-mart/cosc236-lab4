package lab4.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibrarianController {

    // GRASP Principle: Controller
    // Handles user requests like borrowing and returning books.
    // Delegates tasks to the appropriate objects.

    private final Library library;

    public LibrarianController(Library library) {
        this.library = library;
    }

    public String addBook(String title, String author) {
        library.addBook(title, author);
        return title + " has been added.";
    }

    public String removeBook(String title, String author) {
        library.removeBook(title, author);
        return title + " has been removed.";
    }

    public String registerMember(String name) {
        library.registerMember(name);
        return name + " has been registered.";
    }

    public String removeMember(String name) {
        library.removeMember(name);
        return name + " has been removed.";
    }

    public String borrowBook(String title, String memberName) {
        Member member = library.findMemberByName(memberName);
        Book book = library.findBookByTitle(title);
        if (book.isAvailable()) {
            member.borrow(book);
            book.checkOut();
            return member.getName() + " has borrowed " + book.getTitle();
        }
        return book.getTitle() + " is already checked out.";
    }

    public String returnBook(String title, String memberName) {
        Member member = library.findMemberByName(memberName);
        Book book = library.findBookByTitle(title);
        book.checkIn();
        member.returnBook(book);
        return book.getTitle() + " has been returned.";
    }

    public List<Book> listCatalog() {
        return Collections.unmodifiableList(new ArrayList<>(library.getCatalog()));
    }

    public List<Member> listMembers() {
        return Collections.unmodifiableList(new ArrayList<>(library.getMembers()));
    }

    public List<Book> listBorrowedBooks(String memberName) {
        Member member = library.findMemberByName(memberName);
        return member.listBorrowed();
    }

    public String lookupMember(String name) {
        Member member = library.findMemberByName(name);
        if (member == null) {
            return "No member found with the name \"" + name + "\".";
        }
        return "Name: " + member.getName()
                + " ID: " + member.getMemberID()
                + " Books: " + member.listBorrowed();
    }

    public String lookupBook(String string) {
        Book book = library.findBookByTitle(string);
        String available;
        if (book.isAvailable()) {
            available = "available.";
        } else {
            available = "not available.";
        }
        return book.getTitle() + " by " + book.getAuthor() + " is " + available;
    }

}
