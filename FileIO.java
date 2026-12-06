import java.io.*;
import java.util.Scanner;
public class FileIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Create a file
            File file = new File("student.txt");
            if (file.createNewFile()) {
                System.out.println("File created successfully!");
            }
            else {
                System.out.println("File already exists!");
            }
            // Write data into file
            FileWriter fw = new FileWriter(file);
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            System.out.print("Enter your college name: ");
            String college = sc.nextLine();
            fw.write("Student Name: " + name + "\n");
            fw.write("College Name: " + college + "\n");
            fw.close();
            System.out.println("Data written successfully!");
            // Read data from file
            System.out.println("\nReading File Data:");
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            // Append data into file
            FileWriter append = new FileWriter(file, true);
            append.write("Course: Computer Engineering\n");
            append.close();
            System.out.println("\nData appended successfully!");
            // Display updated file data
            System.out.println("\nUpdated File Data:");
            BufferedReader br2 =
                    new BufferedReader(new FileReader(file));
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
            br2.close();
            // Display file information
            System.out.println("\nFile Information:");
            System.out.println("File Name: " + file.getName());
            System.out.println("File Path: " + file.getAbsolutePath());
            System.out.println("File Size: " + file.length() + " bytes");
            // Delete file
            System.out.print("\nDo you want to delete the file? (yes/no): ");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("yes")) {
                if (file.delete()) {
                    System.out.println("File deleted successfully!");
                }
                else {
                    System.out.println("File deletion failed!");
                }
            }
            else {
                System.out.println("File is saved.");
            }
        }
        catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
        sc.close();
    }
}
