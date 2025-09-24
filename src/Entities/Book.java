package Entities;

public class Book {
	private String title;
	private Author author;
	private boolean isBorrowed;

	public Book(String title, Author author) {
		this.title = title;
		this.author = author;
		this.isBorrowed = false;
	}

	public String getTitle() {
		return title;
	}

	public Author getAuthor() {
		return author;
	}

	public boolean isBorrowed() {
		return isBorrowed;
	}

	public void borrowBook() {
		if (!isBorrowed) {
			isBorrowed = true;
			System.out.println("Book borrowed successfully!");
		} else {
			System.out.println("Book is already borrowed!");
		}
	}

	public void returnBook() {
		if (isBorrowed) {
			isBorrowed = false;
			System.out.println("Book returned successfully!");
		} else {
			System.out.println("Book was not borrowed!");
		}
	}

	@Override
	public String toString() {
		return "Book: " + title + " | " + author + " | Status: " + (isBorrowed ? "Borrowed" : "Available");
	}
}
