package velasquez;
import java.io.*;
import java.util.*;
public class velasquezexam2 {
	static ArrayList<String> books = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    // Appends a single book title to "books.txt"
    static void writeFile(String newBook) throws Exception {
        try {
            File path = new File("books.txt");
            if (!path.exists()) {
                path.createNewFile();
            }
            FileWriter filewriter = new FileWriter(path.getAbsoluteFile(), true);
            BufferedWriter bufferedwriter = new BufferedWriter(filewriter);
            bufferedwriter.write("\n" + newBook);
            bufferedwriter.close();
            System.out.println("Saved: " + newBook);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Reads and displays all saved book titles from "books.txt"
    static void readFile() throws Exception {
        File path = new File("books.txt");
        if (!path.exists()) {
            System.out.println("No saved books yet!");
            return;
        }

        System.out.println("\n--- SAVED BOOKS ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) {
                    System.out.println("- " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("\n------ BOOKSTORE MENU ------");
            System.out.println("1: Add new book");
            System.out.println("2: Save books to file");
            System.out.println("3: View saved books");
            System.out.println("0: Quit");
            System.out.print("Enter choice: ");
            
            int choice = scan.nextInt();
            scan.nextLine(); // Clears the leftover Enter key so nextLine() works properly

            switch (choice) {
                case 1: {
                    System.out.print("Enter book title: ");
                    String newBook = scan.nextLine(); // Allows multi-word book titles!
                    books.add(newBook);
                    System.out.println("Book added to temporary list!");
                    break;
                }
                case 2: {
                    if (books.isEmpty()) {
                        System.out.println("Nothing new to save.");
                    } else {
                        for (String newBook : books) {
                            writeFile(newBook);
                        }
                        books.clear(); // Clears list after saving so items don't duplicate
                    }
                    break;
                }
                case 3: {
                    readFile();
                    break;
                }
                case 0: {
                    System.out.println("Thank you! Goodbye!");
                    System.exit(0);
                }
                default: {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }


}
