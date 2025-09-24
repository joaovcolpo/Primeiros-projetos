package Entities;

public class Player {
	private int wins;
	private int losses;

	public void addWin() {
		wins++;
	}

	public void addLoss() {
		losses++;
	}

	public void showScoreboard() {
		System.out.println("\n==== SCOREBOARD ====");
		System.out.println("Wins: " + wins);
		System.out.println("Losses: " + losses);
	}
}
