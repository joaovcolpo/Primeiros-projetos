package Main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Entities.registerStudent;

public class System_StudentRegistration {

	static List<registerStudent> list = new ArrayList<>();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int option;

		do {
			System.out.println("\n==== STUDENT REGISTRATION SYSTEM ====");
			System.out.println("1 - Register student");
			System.out.println("2 - List students");
			System.out.println("3 - Exit");
			System.out.print("Choose an option:");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:

				System.out.println("\n==== STUDENT REGISTRATION SYSTEM ====");
				System.out.print("Enter the student's name: ");
				String name = sc.nextLine();

				System.out.print("Enter the student's email:");
				String email = sc.nextLine();

				System.out.print("Enter the student's age: ");
				int age = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter the student's course:");
				String course = sc.nextLine();

				int id = list.size() + 1;
				list.add(new registerStudent(id, name, age, course, email));

				System.out.println("Student successfully registered!");
				break;

			case 2:

				if (list.isEmpty()) {
					System.out.println("\nNo students registered yet.");
				} else {
					System.out.println("\n--- LIST OF STUDENTS ---");
					int counter = 1;
					for (registerStudent Student : list) {
						System.out.println(counter + ". " + Student);
						counter++;
					}
				}
				break;

			case 3:
				System.out.println("\nExiting the system. See you later!");
				break;

			default:
				System.out.println("\n Invalid option! Choose an option between 1 and 3.");
				break;
			}

		} while (option != 3);

		sc.close();
	}
}