# Lab 1 — Digital Library Management System (Kotlin)

An object-oriented Kotlin console application implementing a **Digital Library Management System** to manage, sort, filter, and display a catalog of books.

## Files

- [`src/main/kotlin/Book.kt`](./src/main/kotlin/Book.kt) — `Book` data class representing a single publication.
- [`src/main/kotlin/LibraryManager.kt`](./src/main/kotlin/LibraryManager.kt) — `LibraryManager` class encapsulating `bookCollection` and catalog operations.
- [`src/main/kotlin/Main.kt`](./src/main/kotlin/Main.kt) — Executable `main()` entry point creating 6 sample books and testing every operation.
- [`src/test/kotlin/LibraryManagerTest.kt`](./src/test/kotlin/LibraryManagerTest.kt) — JUnit tests verifying sorting, author filtering, and exact-title removal.

## Architecture & Implementation Details

### 1. `Book` Data Class
Defined as a Kotlin `data class` with the five required properties:

| Property | Type | Description |
| --- | --- | --- |
| `title` | `String` | Title of the book |
| `author` | `String` | Full name of the author |
| `publicationYear` | `Int` | Year of publication |
| `numberOfPages` | `Int` | Total page count |
| `rating` | `Double` | Reader rating (0.0 – 5.0) |

Using `data class` automatically generates `toString()`, `equals()`, `hashCode()`, and `copy()`.

### 2. `LibraryManager` Class
`LibraryManager` contains a single encapsulated attribute:
- `private val bookCollection: MutableList<Book> = mutableListOf()`

Implemented methods:

| Function Signature | Return Type | Behavior |
| --- | --- | --- |
| `addBook(book: Book)` | `Unit` | Appends a `Book` instance to `bookCollection`. |
| `removeBook(title: String)` | `Unit` | Removes entries matching `title` exactly (`it.title == title`) using `removeAll`. |
| `sortByYear()` | `List<Book>` | Returns a new list ordered from newest to oldest via `sortedByDescending { it.publicationYear }`. |
| `sortByAuthor(authorName: String)` | `List<Book>` | Returns books whose `author` matches `authorName` (case-insensitive) via `filter`. |
| `displayCollection()` | `Unit` | Formats and prints all books currently in the library to the console. |

### 3. `main()` Verification Flow
The entry point in `Main.kt`:
1. Instantiates `LibraryManager`.
2. Creates and adds 6 distinct `Book` objects (including two books by George Orwell to test multi-book author filtering).
3. Calls `displayCollection()` to show the initial catalog.
4. Tests `sortByYear()` and prints the chronologically ordered list (newest to oldest).
5. Tests `sortByAuthor(...)` with both a matching author (`"George Orwell"`) and a non-existent author (`"Unknown Author"`).
6. Tests `removeBook(...)` with an exact title (`"Clean Code"`) and an unmatched title.
7. Calls `displayCollection()` again to confirm the removal took effect.

## How to Run & Test

```bash
# Run the main program
./gradlew run

# Run the unit test suite
./gradlew test
```

*(On Windows PowerShell, replace `./gradlew` with `.\gradlew.bat`.)*

## Sample Console Output

```text
=== Step 1: Adding Books to Library ===
[ADD] Added "1984" by George Orwell (1949).
[ADD] Added "Animal Farm" by George Orwell (1945).
[ADD] Added "Clean Code" by Robert C. Martin (2008).
[ADD] Added "Dune" by Frank Herbert (1965).
[ADD] Added "The Hobbit" by J.R.R. Tolkien (1937).
[ADD] Added "Kotlin in Action" by Dmitry Jemerov (2017).

=== Step 2: Displaying Initial Collection ===

================ LIBRARY COLLECTION (6 books) ================
1. "1984" | Author: George Orwell | Year: 1949 | Pages: 328 | Rating: 4.8/5.0
2. "Animal Farm" | Author: George Orwell | Year: 1945 | Pages: 112 | Rating: 4.6/5.0
3. "Clean Code" | Author: Robert C. Martin | Year: 2008 | Pages: 464 | Rating: 4.7/5.0
4. "Dune" | Author: Frank Herbert | Year: 1965 | Pages: 412 | Rating: 4.9/5.0
5. "The Hobbit" | Author: J.R.R. Tolkien | Year: 1937 | Pages: 310 | Rating: 4.8/5.0
6. "Kotlin in Action" | Author: Dmitry Jemerov | Year: 2017 | Pages: 360 | Rating: 4.7/5.0
=========================================================================

=== Step 3: Books Sorted by Year (Newest to Oldest) ===
1. 2017 - "Kotlin in Action" by Dmitry Jemerov
2. 2008 - "Clean Code" by Robert C. Martin
3. 1965 - "Dune" by Frank Herbert
4. 1949 - "1984" by George Orwell
5. 1945 - "Animal Farm" by George Orwell
6. 1937 - "The Hobbit" by J.R.R. Tolkien

=== Step 4: Filtering Books by Author ("George Orwell") ===
- "1984" (1949), 328 pages, Rating: 4.8
- "Animal Farm" (1945), 112 pages, Rating: 4.6

=== Step 4b: Filtering Books by Non-Existent Author ("Unknown Author") ===
Matches found: 0

=== Step 5: Removing a Book by Exact Title ===
[REMOVE] Successfully removed "Clean Code" from the library.
[REMOVE] No book found with exact title "Non-Existent Book Title".

=== Step 6: Displaying Collection After Removal ===

================ LIBRARY COLLECTION (5 books) ================
1. "1984" | Author: George Orwell | Year: 1949 | Pages: 328 | Rating: 4.8/5.0
2. "Animal Farm" | Author: George Orwell | Year: 1945 | Pages: 112 | Rating: 4.6/5.0
3. "Dune" | Author: Frank Herbert | Year: 1965 | Pages: 412 | Rating: 4.9/5.0
4. "The Hobbit" | Author: J.R.R. Tolkien | Year: 1937 | Pages: 310 | Rating: 4.8/5.0
5. "Kotlin in Action" | Author: Dmitry Jemerov | Year: 2017 | Pages: 360 | Rating: 4.7/5.0
=========================================================================
```

