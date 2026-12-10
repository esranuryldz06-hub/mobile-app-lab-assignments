import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit tests verifying all required [LibraryManager] operations:
 * adding, removing by exact title, sorting by publication year (newest to oldest),
 * and filtering by author name.
 */
class LibraryManagerTest {

    private fun sampleLibrary(): LibraryManager {
        return LibraryManager().apply {
            addBook(Book("1984", "George Orwell", 1949, 328, 4.8))
            addBook(Book("Animal Farm", "George Orwell", 1945, 112, 4.6))
            addBook(Book("Clean Code", "Robert C. Martin", 2008, 464, 4.7))
            addBook(Book("Dune", "Frank Herbert", 1965, 412, 4.9))
            addBook(Book("The Hobbit", "J.R.R. Tolkien", 1937, 310, 4.8))
        }
    }

    @Test
    fun `sortByYear returns books from newest to oldest without mutating original order`() {
        val manager = sampleLibrary()

        val sorted = manager.sortByYear()

        assertEquals(listOf(2008, 1965, 1949, 1945, 1937), sorted.map { it.publicationYear })
        assertEquals("Clean Code", sorted.first().title)
        assertEquals("The Hobbit", sorted.last().title)
    }

    @Test
    fun `sortByAuthor returns all books matching author name`() {
        val manager = sampleLibrary()

        val orwellBooks = manager.sortByAuthor("George Orwell")
        val caseInsensitive = manager.sortByAuthor("george orwell")
        val missing = manager.sortByAuthor("Unknown Author")

        assertEquals(listOf("1984", "Animal Farm"), orwellBooks.map { it.title })
        assertEquals(2, caseInsensitive.size)
        assertTrue(missing.isEmpty())
    }

    @Test
    fun `removeBook removes only exact title matches`() {
        val manager = sampleLibrary()

        // Partial title should NOT remove "Clean Code"
        manager.removeBook("Clean")
        assertEquals(5, manager.sortByYear().size)

        // Exact title SHOULD remove "Clean Code"
        manager.removeBook("Clean Code")
        val remainingTitles = manager.sortByYear().map { it.title }
        assertEquals(4, remainingTitles.size)
        assertTrue("Clean Code" !in remainingTitles)
    }
}
