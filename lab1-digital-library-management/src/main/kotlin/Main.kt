/**
 * Entry point for the Digital Library Management System lab assignment.
 *
 * Demonstrates and verifies:
 * 1. Instantiating [LibraryManager]
 * 2. Creating and adding at least 5 distinct [Book] instances
 * 3. Testing `displayCollection()`, `sortByYear()`, `sortByAuthor()`, and `removeBook()`
 */
fun main() {
    // 1. Instantiate an object of the LibraryManager class
    val libraryManager = LibraryManager()

    // 2. Create at least five (5) different Book objects
    val book1 = Book(
        title = "1984",
        author = "George Orwell",
        publicationYear = 1949,
        numberOfPages = 328,
        rating = 4.8
    )
    val book2 = Book(
        title = "Animal Farm",
        author = "George Orwell",
        publicationYear = 1945,
        numberOfPages = 112,
        rating = 4.6
    )
    val book3 = Book(
        title = "Clean Code",
        author = "Robert C. Martin",
        publicationYear = 2008,
        numberOfPages = 464,
        rating = 4.7
    )
    val book4 = Book(
        title = "Dune",
        author = "Frank Herbert",
        publicationYear = 1965,
        numberOfPages = 412,
        rating = 4.9
    )
    val book5 = Book(
        title = "The Hobbit",
        author = "J.R.R. Tolkien",
        publicationYear = 1937,
        numberOfPages = 310,
        rating = 4.8
    )
    val book6 = Book(
        title = "Kotlin in Action",
        author = "Dmitry Jemerov",
        publicationYear = 2017,
        numberOfPages = 360,
        rating = 4.7
    )

    // Add all books to the library collection
    println("=== Step 1: Adding Books to Library ===")
    val initialBooks = listOf(book1, book2, book3, book4, book5, book6)
    for (book in initialBooks) {
        libraryManager.addBook(book)
    }

    // 3a. Display the entire collection
    println("\n=== Step 2: Displaying Initial Collection ===")
    libraryManager.displayCollection()

    // 3b. Test sortByYear() (newest to oldest)
    println("=== Step 3: Books Sorted by Year (Newest to Oldest) ===")
    val sortedByYear = libraryManager.sortByYear()
    sortedByYear.forEachIndexed { index, book ->
        println("${index + 1}. ${book.publicationYear} - \"${book.title}\" by ${book.author}")
    }

    // 3c. Test sortByAuthor() with an author who has multiple books
    println("\n=== Step 4: Filtering Books by Author (\"George Orwell\") ===")
    val orwellBooks = libraryManager.sortByAuthor("George Orwell")
    if (orwellBooks.isEmpty()) {
        println("No books found for George Orwell.")
    } else {
        orwellBooks.forEach { book ->
            println("- \"${book.title}\" (${book.publicationYear}), ${book.numberOfPages} pages, Rating: ${book.rating}")
        }
    }

    // Test sortByAuthor() with an author not in the catalog
    println("\n=== Step 4b: Filtering Books by Non-Existent Author (\"Unknown Author\") ===")
    val unknownBooks = libraryManager.sortByAuthor("Unknown Author")
    println("Matches found: ${unknownBooks.size}")

    // 3d. Test removeBook() with an exact title and a missing title
    println("\n=== Step 5: Removing a Book by Exact Title ===")
    libraryManager.removeBook("Clean Code")
    libraryManager.removeBook("Non-Existent Book Title")

    // 3e. Display the updated collection to verify removal
    println("\n=== Step 6: Displaying Collection After Removal ===")
    libraryManager.displayCollection()
}
