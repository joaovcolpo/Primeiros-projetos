package Main;

import java.util.Scanner;

import Entities.Hangman;
import Entities.Player;
import Entities.WordBank;

public class System_GameHangman {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Player player = new Player();
		int option;

		do {
			System.out.println("\n==== HANGMAN GAME ====");
			System.out.println("1 - Play");
			System.out.println("2 - Scoreboard");
			System.out.println("3 - Exit");
			System.out.print("Choose an option: ");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1 -> {
				System.out.println("\nChoose difficulty:");
				System.out.println("1 - Easy (10 attempts)");
				System.out.println("2 - Medium (7 attempts)");
				System.out.println("3 - Hard (5 attempts)");
				int difficulty = sc.nextInt();
				sc.nextLine();

				int attempts = (difficulty == 1) ? 10 : (difficulty == 2) ? 7 : 5;
				String word = WordBank.getRandomWord(difficulty);

				Hangman game = new Hangman(word, attempts);

				while (!game.isGameOver()) {
					game.showStatus();
					System.out.print("Enter a letter: ");
					char guess = sc.nextLine().toLowerCase().charAt(0);
					game.playRound(guess);
				}

				if (game.isGameWon()) {
					System.out.println("\n🎉 You won! Word: " + game.getWord());
					player.addWin();
				} else {
					System.out.println("\n💀 You lost! The word was: " + game.getWord());
					player.addLoss();
				}
			}
			case 2 -> player.showScoreboard();
			case 3 -> System.out.println("Exiting...");
			default -> System.out.println("Invalid option!");
			}
		} while (option != 3);

		sc.close();
	}
}
