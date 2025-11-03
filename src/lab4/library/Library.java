package lab4.library;

import java.util.ArrayList;
import java.util.List;

public class Library {

	// GRASP Principles: Creator, Controller
	// Manage the catalog of books and members.
	// Track which books are borrowed and available

	// Attributes:
	// private catalog (list of Book)
	// private members (list of Members)

	private List<Book> catalog = new ArrayList<>();
	private List<Member> members = new ArrayList<>();

	public Library() {
		System.out.println("Library object created");
	}

	public boolean addBook(String title, String author) {
		Book book = new Book(title, author);
		return catalog.add(book);
	}

	public boolean addBook(String title) {
		Book book = new Book(title, "unknown author");
		return catalog.add(book);
	}

	public boolean removeBook(String title, String author) {
		return catalog.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
	}

	public Member registerMember(String name) {
		Member member = new Member(name);
		members.add(member);
		return member;
	}

	public boolean removeMember(String name) {
		for (Member member : members) {
			if (member.getName() == name) {
				return members.remove(member);
			}
		}
		return false;

	}

	public Book findBookByTitle(String title) {
		for (Book book : catalog) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				return book;
			}
		}
		return null;
	}

	public Member findMemberByName(String name) {
		for (Member member : members) {
			if (member.getName().equalsIgnoreCase(name)) {
				return member;
			}
		}
		return null;
	}

	public List<Book> getCatalog() {
		return this.catalog;
	}

	public List<Member> getMembers() {
		return this.members;
	}

}