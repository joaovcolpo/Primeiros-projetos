package Main;

import java.util.Scanner;

import Entities.Task;
import Entities.TaskManager;
import EntitiesEnum.Status;

public class System_TaskManager {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TaskManager manager = new TaskManager();
		String filename = "tasks.dat";

		manager.loadFromFile(filename);

		int option;
		do {
			System.out.println("\n==== TASK MANAGER ====");
			System.out.println("1 - Add task");
			System.out.println("2 - List tasks");
			System.out.println("3 - Update task status");
			System.out.println("4 - Save tasks to file");
			System.out.println("5 - Exit");
			System.out.print("Choose an option: ");
			option = sc.nextInt();
			sc.nextLine(); 

			switch (option) {
			case 1 -> {
				System.out.print("Task title: ");
				String title = sc.nextLine();
				System.out.print("Task description: ");
				String description = sc.nextLine();
				Task task = new Task(title, description);
				manager.addTask(task);
			}
			case 2 -> manager.listTasks();
			case 3 -> {
				manager.listTasks();
				System.out.print("Enter task number to update: ");
				int index = sc.nextInt() - 1;
				sc.nextLine();
				System.out.println("Choose new status: 1-PENDING, 2-IN_PROGRESS, 3-COMPLETED");
				int statusOption = sc.nextInt();
				sc.nextLine();
				Status status = switch (statusOption) {
				case 1 -> Status.PENDING;
				case 2 -> Status.IN_PROGRESS;
				case 3 -> Status.COMPLETED;
				default -> Status.PENDING;
				};
				manager.updateStatus(index, status);
			}
			case 4 -> manager.saveToFile(filename);
			case 5 -> System.out.println("Exiting...");
			default -> System.out.println("Invalid option!");
			}

		} while (option != 5);

		sc.close();
	}
}