/**
 * Manages the library's internal catalog of [Book] instances and provides
 * operations to add, remove, sort, filter, and display books.
 *
 * Follows object-oriented encapsulation: [bookCollection] is kept private so
 * all catalog modifications and queries go through the class methods.
 */
class LibraryManager {

    /**
     * Single attribute holding the mutable list of books currently in the library.
     */
    private val bookCollection: MutableList<Book> = mutableListOf()

    /**
     * Adds a new [Book] instance to the internal collection.
     *
     * @param book The [Book] object to add.
     */
    fun addBook(book: Book) {
        bookCollection.add(book)
        println("[ADD] Added \"${book.title}\" by ${book.author} (${book.publicationYear}).")
    }

    /**
     * Removes a book from the collection matching the given exact [title].
     *
     * Uses Kotlin's `removeAll` with a predicate lambda to safely remove any
     * entry whose `title` matches [title] exactly without risking
     * ConcurrentModificationException.
     *
     * @param title The exact title of the book to remove.
     */
    fun removeBook(title: String) {
        val removed = bookCollection.removeAll { it.title == title }
        if (removed) {
            println("[REMOVE] Successfully removed \"$title\" from the library.")
        } else {
            println("[REMOVE] No book found with exact title \"$title\".")
        }
    }

    /**
     * Returns a new list of books sorted chronologically from newest to oldest
     * based on [Book.publicationYear].
     *
     * Does not mutate the original [bookCollection] order.
     *
     * @return A [List] of [Book] sorted in descending order of publication year.
     */
    fun sortByYear(): List<Book> {
        return bookCollection.sortedByDescending { it.publicationYear }
    }

    /**
     * Returns a list of books whose author matches [authorName]
     * (case-insensitive comparison).
     *
     * Note: Per the specification, this method filters the catalog by author
     * name without modifying [bookCollection].
     *
     * @param authorName Name of the author to filter by.
     * @return A [List] of matching [Book] instances.
     */
    fun sortByAuthor(authorName: String): List<Book> {
        return bookCollection.filter { it.author.equals(authorName, ignoreCase = true) }
    }

    /**
     * Prints all books currently stored in [bookCollection] to the console
     * in a clear, readable table-like format.
     */
    fun displayCollection() {
        println("\n================ LIBRARY COLLECTION (${bookCollection.size} books) ================")
        if (bookCollection.isEmpty()) {
            println("The library catalog is currently empty.")
        } else {
            bookCollection.forEachIndexed { index, book ->
                println(
                    "${index + 1}. \"${book.title}\" | Author: ${book.author} | " +
                        "Year: ${book.publicationYear} | Pages: ${book.numberOfPages} | " +
                        "Rating: ${book.rating}/5.0"
                )
            }
        }
        println("=========================================================================\n")
    }
}
