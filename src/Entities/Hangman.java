package Entities;

import java.util.*;

public class Hangman {
	private String word;
	private char[] hiddenWord;
	private Set<Character> guessedLetters;
	private int attemptsLeft;

	public Hangman(String word, int attempts) {
		this.word = word;
		this.hiddenWord = new char[word.length()];
		Arrays.fill(this.hiddenWord, '_');
		this.guessedLetters = new HashSet<>();
		this.attemptsLeft = attempts;
	}

	public boolean playRound(char guess) {
		if (guessedLetters.contains(guess)) {
			System.out.println("You already tried this letter!");
			return false;
		}

		guessedLetters.add(guess);

		if (word.contains(String.valueOf(guess))) {
			for (int i = 0; i < word.length(); i++) {
				if (word.charAt(i) == guess) {
					hiddenWord[i] = guess;
				}
			}
			System.out.println("Correct!");
			return true;
		} else {
			attemptsLeft--;
			System.out.println("Wrong guess!");
			return false;
		}
	}

	public boolean isGameWon() {
		return new String(hiddenWord).equals(word);
	}

	public boolean isGameOver() {
		return attemptsLeft <= 0 || isGameWon();
	}

	public void showStatus() {
		System.out.println("\nWord: " + String.valueOf(hiddenWord));
		System.out.println("Attempts left: " + attemptsLeft);
		System.out.println("Used letters: " + guessedLetters);
	}

	public String getWord() {
		return word;
	}
}
