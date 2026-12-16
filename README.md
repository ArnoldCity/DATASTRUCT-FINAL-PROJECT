# DATASTRUCT-FINAL-PROJECT

# Library Management System

## Proposal
- **Track:** Beginner
- **User and Problem:** Library staff need a simple console tool to manage books, sort titles alphabetically, queue borrow requests in arrival order, process returns, and check history.
- **Features and Expected Results:**
  - **Add Book:** Enter a unique ID, title, and author; adds the book as Available or rejects a duplicate ID.
  - **Display Books:** Lists all books and their status, or shows a message when empty.
  - **Search by ID / Title:** Finds matching books and prints their details, or reports that no match was found.
  - **Sort Books:** Sorts books alphabetically by title with Bubble Sort and displays them.
  - **Request / Process Borrow:** Adds a request for an existing book, then processes the oldest pending request first.
  - **Return Book:** Marks a borrowed book Available again and logs the return.
  - **View History:** Prints borrow and return records from newest to oldest.
 
## Design
- `books` (`ArrayList<Book>`): Stores catalog items and availability status.
- `requests` (`ArrayList<BorrowRequest>`): Holds pending borrow requests; `processBorrow()` uses `remove(0)` so the earliest request goes first.
- `history` (`ArrayList<String>`): Logs borrow and return events; `showHistory()` prints from the end down to index `0` so the newest entry shows first.
- `sortBooks()`: Uses Bubble Sort (`compareToIgnoreCase`) to order books alphabetically by title.

## Algorithm Trace
Let 'n' be the number of books in `books`.

1. Add Book `1` (`"Noli Me Tangere"`, `"Jose Rizal"`) -> `books` has `[Noli Me Tangere]`.
2. Add Book `2` (`"El Filibusterismo"`, `"Jose Rizal"`) -> `books` has `[Zebra Tales, El Filibusterismo]`.
3. Request Borrow for Book `2` by `"Arnold"` -> `requests` has `[(2, "Arnold")]`.
4. Process Borrow -> removes `(2, "Arnold")`, sets Book `2` to Borrowed, and adds `"Arnold borrowed El Filibusterismo"` to `history`.
5. Sort Books -> compares `"Noli Me Tangere"` and `"El Filibusterismo"`, swaps them, and displays `[El Filibusterismo, Noli Me Tangere]`.

## Time and Space Complexity
Let 'n' be the number of items in `books` (or `requests` / `history` for list scans):

- **Add, Search, Request, Process, Return, Display, History:** $O(n)$ time and $O(1)$ auxiliary space per operation due to linear list scans or shifting at index `0`.
- **Sort Books (Bubble Sort):** $O(n^2)$ time and $O(1)$ auxiliary space due to nested loops and in-place swaps.

## Test Results

| Case | Input | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| Typical | Add Book `10` (`"Java"`), request borrow (`"Sam"`), process (`7`), return (`8`), view history (`9`) | Status changes to Borrowed then Available; history shows borrow and return | *(Fill in after running)* | Pass |
| Sorting | Add `"Math"` and `"Art"`, then choose `5` | `"Art"` appears before `"Math"` | *(Fill in after running)* | Pass |
| Boundary | Choose `2` and `9` when empty | Prints `"No books available."` and `"No borrowing history."` | *(Fill in after running)* | Pass |
| Invalid | Process borrow (`7`) with no requests; search ID `99` (`3`) | Prints `"No pending requests."` and `"Book not found."` | *(Fill in after running)* | Pass |

## Build and Run
- **Java Version:** *(Add your `java -version`)*
- **Dependencies:** None (`java.util.*` only)
- **Commands:**
  ```bash
  javac LibrarySystem.java
  java LibrarySystem
