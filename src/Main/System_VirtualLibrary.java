package Main;

import java.util.Scanner;

import Entities.Author;
import Entities.Book;
import Entities.Library;

public class System_VirtualLibrary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		int option;

		do {
			System.out.println("\n==== VIRTUAL LIBRARY ====");
			System.out.println("1 - Add Book");
			System.out.println("2 - List All Books");
			System.out.println("3 - List Available Books");
			System.out.println("4 - List Borrowed Books");
			System.out.println("5 - Borrow Book");
			System.out.println("6 - Return Book");
			System.out.println("7 - Exit");
			System.out.print("Choose an option: ");
			option = sc.nextInt();
			sc.nextLine(); // clear buffer

			switch (option) {
			case 1 -> {
				System.out.print("Book title: ");
				String title = sc.nextLine();
				System.out.print("Author name: ");
				String authorName = sc.nextLine();
				System.out.print("Author email: ");
				String authorEmail = sc.nextLine();
				Author author = new Author(authorName, authorEmail);
				Book book = new Book(title, author);
				library.addBook(book);
			}
			case 2 -> library.listAllBooks();
			case 3 -> library.listAvailableBooks();
			case 4 -> library.listBorrowedBooks();
			case 5 -> {
				library.listAvailableBooks();
				System.out.print("Enter book number to borrow: ");
				int index = sc.nextInt() - 1;
				sc.nextLine();
				Book book = library.findBook(index);
				if (book != null) {
					book.borrowBook();
				} else {
					System.out.println("Invalid book number.");
				}
			}
			case 6 -> {
				library.listBorrowedBooks();
				System.out.print("Enter book number to return: ");
				int index = sc.nextInt() - 1;
				sc.nextLine();
				Book book = library.findBook(index);
				if (book != null) {
					book.returnBook();
				} else {
					System.out.println("Invalid book number.");
				}
			}
			case 7 -> System.out.println("Exiting...");
			default -> System.out.println("Invalid option!");
			}

		} while (option != 7);

		sc.close();
	}

}
