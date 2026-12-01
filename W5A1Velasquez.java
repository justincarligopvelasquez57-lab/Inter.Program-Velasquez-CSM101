package velasquez_project;

public class W5A1Velasquez {
	public static void printMessage() {
		System.out.println(" Hello Goodmorning, Welcome to JAVA Programming. ");
	}
	
	public static void printMessage(String name) {
		System.out.println("Hello Goodmorning " + name + "! Welcome to JAVA Programming. ");
	}
	public static void printMessage(String name , int age) {
		System.out.println("Hello,  " + name + " ! You are  " + age + "  years old.");
	}
	public static void main(String[] args) {
		printMessage();
        printMessage("Carl");
        printMessage("Carl", 19);	
	}
     
}
