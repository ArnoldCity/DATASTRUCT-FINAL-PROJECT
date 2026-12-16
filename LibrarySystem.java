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

class BorrowRequest {
    int bookId;
    String borrower;

    BorrowRequest(int bookId, String borrower) {
        this.bookId = bookId;
        this.borrower = borrower;
    }
}

public class LibrarySystem {

    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<BorrowRequest> requests = new ArrayList<>();
    static ArrayList<String> history = new ArrayList<>();

    static Scanner input = new Scanner(System.in);

    // Add Book
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author: ");
        String author = input.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book added successfully!");
    }

  // Display Books
    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println("\nBook ID: " + b.id);
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            System.out.println("Status: " +
                (b.available ? "Available" : "Borrowed"));
        }
    }

  // Search by ID
    static void searchById() {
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

  // Search by Title
    static void searchByTitle() {
        input.nextLine();

        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        boolean found = false;

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.println("Book ID: " + b.id);
                System.out.println("Author: " + b.author);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

  // Sort Books using Bubble Sort
    static void sortBooks() {
        for (int i = 0; i < books.size() - 1; i++) {

            for (int j = 0; j < books.size() - 1 - i; j++) {

                String first = books.get(j).title;
                String second = books.get(j + 1).title;

                if (first.compareToIgnoreCase(second) > 0) {
                    Book temp = books.get(j);

                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);
                }
            }
        }

        System.out.println("Books sorted successfully!");
        displayBooks();
    }

  // Request to Borrow
    static void requestBorrow() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        boolean found = false;

        for (Book b : books) {
            if (b.id == id) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
            return;
        }

        System.out.print("Enter Borrower's Name: ");
        String name = input.nextLine();

        requests.add(new BorrowRequest(id, name));

        System.out.println("Borrow request added!");
    }

  // Process Borrow Request
    static void processBorrow() {
        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        BorrowRequest r = requests.remove(0);

        Book book = null;

        for (Book b : books) {
            if (b.id == r.bookId) {
                book = b;
                break;
            }
        }

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.available) {
            System.out.println("Book is already borrowed.");
            return;
        }

        book.available = false;

        String record = r.borrower + " borrowed " + book.title;

        history.add(record);

        System.out.println("Borrow approved!");
        System.out.println(record);
    }

  // Return Book
    static void returnBook() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();

        for (Book b : books) {
            if (b.id == id) {

                if (b.available) {
                    System.out.println("Book is not borrowed.");
                } else {
                    b.available = true;

                    history.add("Returned: " + b.title);

                    System.out.println("Book returned!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

  // View History
    static void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No borrowing history.");
            return;
        }

        System.out.println("\n===== BORROWING HISTORY =====");

        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

  // Main Menu
    static void menu() {
        int choice;

        do {
            System.out.println("\n===== LIBRARY SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Sort Books");
            System.out.println("6. Request Borrow");
            System.out.println("7. Process Borrow");
            System.out.println("8. Return Book");
            System.out.println("9. View History");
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
                    searchById();
                    break;
                case 4:
                    searchByTitle();
                    break;
                case 5:
                    sortBooks();
                    break;
                case 6:
                    requestBorrow();
                    break;
                case 7:
                    processBorrow();
                    break;
                case 8:
                    returnBook();
                    break;
                case 9:
                    showHistory();
                    break;
                case 0:
                    System.out.println("Thank you for using the Library System!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    public static void main(String[] args) {
        menu();
    }
}
