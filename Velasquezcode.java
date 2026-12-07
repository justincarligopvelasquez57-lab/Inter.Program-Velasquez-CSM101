package velasquez;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Velasquezcode {
	
	public static void printBanner() {
		System.out.println("=== MINI GAME SCORE	& LOOT TRACKER ===");
	}
	
	
	
	
	public int calculateTotalScore(int[] scores) {
		int total = 0;
		for(int s : scores) {
			total += s;
		}
		return total;
	}
	
	public static void attack() {
		System.out.println("Player swings a wooden stick for 5 damage!");
		
	}
	
	public static void attack(String weapon) {
		System.out.println("Player slashes with " + weapon + "for 25 damage!");
		
	}
	
	
	
	public static void attack(String weapon, int multiplier) {
		int damage = 25 * multiplier;
		System.out.println("CRITICAL HIT! " + weapon + "deals " + damage +"damage!");
	}
	
	
	public static void main(String[] args) {
		printBanner();
		
		Velasquezcode myGame = new Velasquezcode();
		
		System.out.println("\n---- Testing Attacks (Methods Overloading) ---" );
		attack();
		attack("Iron Sword");
		attack("Dragon Blade" , 3);
		
		int[][] roundScores = {
				{100,250,300},
				{150,200,400}
				
		};
		
		System.out.println("\n--- Round Scores (2D Array)---");
		for(int row = 0; row < roundScores.length; row++) {
			int playerTotal = myGame.calculateTotalScore(roundScores[row]);
			System.out.println("Player" + (row + 1) + " Total Score: " + playerTotal);
		}
		ArrayList<String> backpack = new ArrayList<>();
		backpack.add("Health");
		backpack.add("Iron Sword");
		backpack.add("Gold Coin");
		backpack.remove("Gold Coin");
		
		System.out.println("\n--- Backpack Items (ArrayList) ---");
		System.out.println("Items inside:" + backpack);
		System.out.println("Total Items: " + backpack.size());
		
		System.out.println("\n--- Saving & Loading Data (File Handling) ---");
		String fileName = "savage.txt";
		
		try {
			FileWriter writer = new FileWriter(fileName);
			writer.write("Player 1 Score: " + myGame.calculateTotalScore(roundScores[0]) +"\n");
			writer.write("Backpack: " + backpack.toString());
			writer.close();
			System.out.println("Game Saved sucessfully" + fileName + "!");
			File saveFile = new File(fileName);
            Scanner reader = new Scanner(saveFile);
            System.out.println("Reading from save file:");
            while (reader.hasNextLine()) {
                System.out.println("  > " + reader.nextLine());
		}
         reader.close();    
	}catch (IOException e) {
        // Safety net if file saving/loading fails
        System.out.println("Oops! Something went wrong with the save file: " + e.getMessage());
	}
	}

}
