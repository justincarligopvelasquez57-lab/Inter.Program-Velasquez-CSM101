package velasquez;
import java.io.*;
import java.util.*;
public class velasquezexam {


static ArrayList <String> fruits = new ArrayList<>();
static Scanner scan= new Scanner(System.in);
static void writeFile(String newFruit) throws Exception {
try {
File path=new File("fruits.txt");
if(!path.exists())
{
path.createNewFile();
}
FileWriter filewriter = new FileWriter(path.getAbsoluteFile(),true);
BufferedWriter bufferedwriter = new BufferedWriter(filewriter);
bufferedwriter.write("\n"+newFruit);
bufferedwriter.close();
System.out.println("Saved!");
}
catch (IOException e) {
e.printStackTrace();
}
//return 0;
}
    
  
    static void readFile() throws Exception{
    Scanner scanFile= new Scanner(new FileReader("fruits.txt"));
   
    String fileName = "fruits.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
             while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
   
         scanFile.close();
    }
public static void main(String [] args) throws Exception {
while(true) {
System.out.println("------OPTIONS------");
System.out.println("1: Add new items");
System.out.println("2: Save Items");
System.out.println("3: View items");
System.out.println("0: Quit");
System.out.print("Enter choice:");
int choice = scan.nextInt();
switch(choice) {
case 1:
{
System.out.print("Enter new fruit:");
String newfruit=scan.next();
fruits.add(newfruit);
System.out.println("New fruit added");
break;
}
case 2:
for(String newFruit:fruits)
writeFile(newFruit);
fruits.clear();
break;
case 3:
readFile();
break;
case 0:
System.out.print("Thank you!");
System.exit(0);;
default:
System.out.print("Invalid choice");
}
}
}
}
 

