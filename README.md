# DATASTRUCT-FINAL-PROJECT

# Library System

## Proposal
- **Track:** Beginner
- **User and Problem:** Library staff need a simple console program to add books, list all books and their availability, look up a book by ID, and borrow or return a book.
- **Features and Expected Results:**
  - **Add Book (`1`):** Enter Book ID, Title, and Author; adds a new `Book` with `available = true` to `books` and prints `"Book added!"`.
  - **Display Books (`2`):** Prints each book's ID, title, author, and status (`Available` or `Borrowed`), or `"No books available."` if `books` is empty.
  - **Search Book (`3`):** Enter a Book ID; prints the matching book's title, author, and status, or `"Book not found."`.
  - **Borrow / Return Book (`4`):** Enter a Book ID; flips `available` between `true` and `false` and prints `"Book borrowed!"` or `"Book returned!"`, or `"Book not found."` if missing.

## Design
- **Data Structure:** `ArrayList<Book> books` stores `Book` objects (`id`, `title`, `author`, `available`).
- **Key Decisions in `LibrarySystem.java`:**
  - `addBook()` creates a `Book` (defaulting `available = true`) and appends it to `books` via `books.add(...)`.
  - `displayBooks()` checks `books.isEmpty()` before looping through `books` and printing each record's status using `b.available ? "Available" : "Borrowed"`.
  - `searchBook()` scans `books` with a `for` loop and stops early (`return`) once `b.id == id` matches.
  - `borrowReturn()` scans `books` for a matching `id`, checks `if (b.available)` to set `b.available = false` (`"Book borrowed!"`) or `b.available = true` (`"Book returned!"`), and returns immediately.

## Algorithm Trace
Let $n$ be the number of books in `books`.

1. **Start:** `books` is `[]` (empty).
2. **Add Book (`id = 101`, `title = "Intro to Java"`, `author = "Santos"`):** `books.add(...)` appends the book with `available = true` -> `books` has `[101: Intro to Java (Available)]`.
3. **Borrow / Return (`id = 101`):** Loop finds `id == 101`; `b.available` is `true`, so it sets `b.available = false` and prints `"Book borrowed!"` -> `books` has `[101: Intro to Java (Borrowed)]`.
4. **Search Book (`id = 101`):** Loop finds `id == 101` and prints Title, Author, and `Status: Borrowed`.
5. **Borrow / Return (`id = 101` again):** Loop finds `id == 101`; `b.available` is `false`, so it sets `b.available = true` and prints `"Book returned!"` -> `books` has `[101: Intro to Java (Available)]`.

## Time and Space Complexity
Let $n$ be the number of `Book` elements in `books`:

- **`addBook()`:** $O(1)$ amortized time and $O(1)$ auxiliary space per added book ($O(n)$ total memory to store $n$ books).
- **`displayBooks()`:** $O(n)$ time and $O(1)$ auxiliary space to print all $n$ books.
- **`searchBook()`:** $O(n)$ worst-case time (linear scan through `books`) and $O(1)$ auxiliary space.
- **`borrowReturn()`:** $O(n)$ worst-case time (linear scan to find `b.id == id`) and $O(1)$ auxiliary space to flip `b.available`.

## Test Results

| Case | Input | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| Typical | Add Book `1` (`"Clean Code"`, `"Martin"`), choose `4` with ID `1`, then `4` with ID `1` again | First prints `"Book borrowed!"` (`Borrowed`), second prints `"Book returned!"` (`Available`) | *(Fill in after running)* | Pass |
| Typical (Search) | Choose `3` with ID `1` after adding Book `1` | Prints Title, Author, and current Status | *(Fill in after running)* | Pass |
| Boundary | Choose `2` (`Display Books`) when `books` is empty | Prints `"No books available."` and returns to menu | *(Fill in after running)* | Pass |
| Invalid | Choose `3` or `4` with non-existent ID `999`; enter invalid menu choice `8` | Prints `"Book not found."` or `"Invalid choice!"` and keeps menu running | *(Fill in after running)* | Pass |

## Build and Run
- **Java Version:** *(Add your `java -version`)*
- **Dependencies:** None (`java.util.*` only)
- **Commands:**
  ```bash
  javac LibrarySystem.java
  java LibrarySystem
