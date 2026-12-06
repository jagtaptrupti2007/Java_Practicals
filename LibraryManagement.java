import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
// Main Class
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // ArrayList to store book records
        ArrayList<String> books = new ArrayList<>();
        // HashMap to store Book ID and Book Name
        HashMap<Integer, String> bookMap = new HashMap<>();
        int choice;
        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                // Add Book
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (bookMap.containsKey(id)) {
                        System.out.println("Book ID already exists!");
                        break;
                    }
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    bookMap.put(id, name);
                    books.add(name);
                    System.out.println("Book added successfully!");
                    break;
                // Delete Book
                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();
                    if (bookMap.containsKey(deleteId)) {
                        String deletedBook = bookMap.remove(deleteId);
                        books.remove(deletedBook);
                        System.out.println("Book deleted successfully!");
                    }
                    else {
                        System.out.println("Book not found!");
                    }
                    break;
                // Search Book
                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = sc.nextInt();
                    if (bookMap.containsKey(searchId)) {
                        System.out.println("Book Found!");
                        System.out.println("Book ID: " + searchId);
                        System.out.println("Book Name: "
                                + bookMap.get(searchId));
                    }
                    else {
                        System.out.println("Book not found!");
                    }
                    break;

                // Update Book
                case 4:
                    System.out.print("Enter Book ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    if (bookMap.containsKey(updateId)) {
                        System.out.print("Enter New Book Name: ");
                        String newName = sc.nextLine();
                        String oldName = bookMap.put(updateId, newName);
                        books.remove(oldName);
                        books.add(newName);
                        System.out.println("Book updated successfully!");
                    }
                    else {
                        System.out.println("Book not found!");
                    }
                    break;
                // Display All Books
                case 5:
                    if (bookMap.isEmpty()) {
                        System.out.println("No books available!");
                    }
                    else {
                        System.out.println("\nAvailable Books:");
                        for (Integer bookId : bookMap.keySet()) {
                            System.out.println("Book ID: " + bookId
                                    + " | Book Name: "
                                    + bookMap.get(bookId));
                        }
                    }
                    break;
                // Exit
                case 6:
                    System.out.println("Thank you for using Library Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
        sc.close();
    }
}

