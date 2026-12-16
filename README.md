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
