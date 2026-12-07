package velasquez;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class GameTracker{
	
    // ==========================================
    // 1. TYPES OF METHODS IN JAVA
    // ==========================================

    /*
     * METHOD 1: printBanner()
     * - Type: Static & Void
     * - What it does: Prints the game's title banner on the screen.
     * - Inputs: None ()
     * - Returns: Nothing (void) - it just prints text and finishes.
     */
    public static void printBanner() {
        System.out.println("=== MINI GAME SCORE & LOOT TRACKER ===");
    }

    /*
     * METHOD 2: calculateTotalScore(int[] scores)
     * - Type: Instance & Return Value
     * - What it does: Loops through a player's round scores and adds them up.
     * - Inputs: An array of integers (int[] scores) representing one player's rounds.
     * - Returns: An integer (int) containing the final added-up total score.
     */
    public int calculateTotalScore(int[] scores) {
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        return total;
    }

    // ==========================================
    // 2. METHOD OVERLOADING
    // ==========================================

    /*
     * METHOD 3 (Overload Version 1): attack()
     * - Type: Static, Void, & Overloaded
     * - What it does: Performs a weak default attack when no weapon is chosen.
     * - Inputs: None ()
     * - Returns: Nothing (void)
     */
    public static void attack() {
        System.out.println("Player swings a wooden stick for 5 damage!");
    }

    /*
     * METHOD 4 (Overload Version 2): attack(String weapon)
     * - Type: Static, Void, & Overloaded
     * - What it does: Performs a stronger attack using a specific named weapon.
     * - Inputs: 1 String (the name of the weapon).
     * - Returns: Nothing (void)
     */
    public static void attack(String weapon) {
        System.out.println("Player slashes with " + weapon + " for 25 damage!");
    }

    /*
     * METHOD 5 (Overload Version 3): attack(String weapon, int multiplier)
     * - Type: Static, Void, & Overloaded
     * - What it does: Calculates bonus critical-hit damage by multiplying base damage (25).
     * - Inputs: 1 String (weapon name) AND 1 integer (damage multiplier).
     * - Returns: Nothing (void)
     */
    public static void attack(String weapon, int multiplier) {
        int damage = 25 * multiplier;
        System.out.println("CRITICAL HIT! " + weapon + " deals " + damage + " damage!");
    }

    // ==========================================
    // 3. MAIN METHOD (THE STARTING POINT)
    // ==========================================

    /*
     * METHOD 6: main(String[] args)
     * - Type: Static & Void (Required by Java to start the program)
     * - What it does: Acts as the boss/controller. It calls all the other methods,
     *   sets up the 2D array and ArrayList, and saves/reads the game file.
     * - Inputs: String[] args (command-line arguments from the system).
     * - Returns: Nothing (void)
     */
    public static void main(String[] args) {
        // Calling a STATIC method directly
        printBanner();

        // Creating an object to call an INSTANCE method
        GameTracker myGame = new GameTracker();

        // Demonstrating Method Overloading
        System.out.println("\n--- Testing Attacks (Method Overloading) ---");
        attack();
        attack("Iron Sword");
        attack("Dragon Blade", 3);

        // Two-Dimensional (2D) Array: 2 rows (Players) x 3 columns (Rounds)
        int[][] roundScores = {
            {100, 250, 300}, // Player 1's scores
            {150, 200, 400}  // Player 2's scores
        };

        System.out.println("\n--- Round Scores (2D Array) ---");
        for (int row = 0; row < roundScores.length; row++) {
            int playerTotal = myGame.calculateTotalScore(roundScores[row]);
            System.out.println("Player " + (row + 1) + " Total Score: " + playerTotal);
        }

        // ArrayList: Flexible list that grows and shrinks automatically
        ArrayList<String> backpack = new ArrayList<>();
        backpack.add("Health Potion");
        backpack.add("Iron Sword");
        backpack.add("Gold Coin");
        backpack.remove("Gold Coin"); // Spent the coin!

        System.out.println("\n--- Backpack Items (ArrayList) ---");
        System.out.println("Items inside: " + backpack);
        System.out.println("Total items: " + backpack.size());

        // Java File Handling & Exceptions
        System.out.println("\n--- Saving & Loading Data (File Handling) ---");
        String fileName = "savegame.txt";

        try {
            // Writing data to savegame.txt
            FileWriter writer = new FileWriter(fileName);
            writer.write("Player 1 Score: " + myGame.calculateTotalScore(roundScores[0]) + "\n");
            writer.write("Backpack: " + backpack.toString());
            writer.close();
            System.out.println("Game saved successfully to " + fileName + "!");

            // Reading data back from savegame.txt
            File saveFile = new File(fileName);
            Scanner reader = new Scanner(saveFile);
            System.out.println("Reading from save file:");
            while (reader.hasNextLine()) {
                System.out.println("  > " + reader.nextLine());
            }
            reader.close();

        } catch (IOException e) {
            // Safety net if file saving/loading fails
            System.out.println("Oops! Something went wrong with the save file: " + e.getMessage());
        }
    }
}