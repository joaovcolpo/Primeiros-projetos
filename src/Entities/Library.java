package Entities;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books;

	public Library() {
		books = new ArrayList<>();
	}

	public void addBook(Book book) {
		books.add(book);
		System.out.println("Book added successfully!");
	}

	public void listAllBooks() {
		if (books.isEmpty()) {
			System.out.println("No books in library.");
		} else {
			System.out.println("--- All Books ---");
			for (int i = 0; i < books.size(); i++) {
				System.out.println((i + 1) + ". " + books.get(i));
			}
		}
	}

	public void listAvailableBooks() {
		System.out.println("--- Available Books ---");
		for (Book b : books) {
			if (!b.isBorrowed()) {
				System.out.println(b);
			}
		}
	}

	public void listBorrowedBooks() {
		System.out.println("--- Borrowed Books ---");
		for (Book b : books) {
			if (b.isBorrowed()) {
				System.out.println(b);
			}
		}
	}

	public Book findBook(int index) {
		if (index >= 0 && index < books.size()) {
			return books.get(index);
		} else {
			return null;
		}
	}
}
