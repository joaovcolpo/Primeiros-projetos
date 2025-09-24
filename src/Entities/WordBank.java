package Entities;

import java.util.Random;

public class WordBank {
	private static final String[] EASY_WORDS = { "dog", "cat", "car", "sun", "book" };
	private static final String[] MEDIUM_WORDS = { "computer", "guitar", "school", "planet", "bottle" };
	private static final String[] HARD_WORDS = { "algorithm", "university", "programming", "electricity", "challenge" };

	public static String getRandomWord(int difficulty) {
		Random random = new Random();
		return switch (difficulty) {
		case 1 -> EASY_WORDS[random.nextInt(EASY_WORDS.length)];
		case 2 -> MEDIUM_WORDS[random.nextInt(MEDIUM_WORDS.length)];
		case 3 -> HARD_WORDS[random.nextInt(HARD_WORDS.length)];
		default -> EASY_WORDS[random.nextInt(EASY_WORDS.length)];
		};
	}
}
