import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean available = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}

public class LibrarySystem {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();

    static void addBook() {
        System.out.print("Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Title: ");
        String title = input.nextLine();

        System.out.print("Author: ");
        String author = input.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added!");
    }

    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println("\nID: " + b.id);
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            System.out.println("Status: " +
                (b.available ? "Available" : "Borrowed"));
        }
    }

    static void searchBook() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Title: " + b.title);
                System.out.println("Author: " + b.author);
                System.out.println("Status: " +
                    (b.available ? "Available" : "Borrowed"));
                return;
            }
        }

        System.out.println("Book not found.");
    }

    static void borrowReturn() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (b.available) {
                    b.available = false;
                    System.out.println("Book borrowed!");
                } else {
                    b.available = true;
                    System.out.println("Book returned!");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow / Return Book");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    borrowReturn();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
