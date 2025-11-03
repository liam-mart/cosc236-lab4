package lab4.library;

import java.util.ArrayList;
import java.util.List;

public class Member {

	// GRASP Principle: Information Expert and Low Coupling
	// Can borrow and return books.

	private String name;
	private String memberID;
	private List<Book> borrowedBooks = new ArrayList<>();

	public Member(String name) {
		this.name = name;
		int value = (int) (Math.random() * 9000) + 1000;
		this.memberID = Integer.toString(value);
	}

	public boolean borrow(Book book) {
		return borrowedBooks.add(book);
	}

	public boolean returnBook(Book book) {
		return borrowedBooks.remove(book);
	}

	public boolean hasBook(Book book) {
		return borrowedBooks.contains(book);
	}

	public List<Book> listBorrowed() {
		return borrowedBooks;
	}

	public String getName() {
		return this.name;
	}

	public String getMemberID() {
		return memberID;
	}

}
