/**
 * Represents a publication in the Digital Library Management System.
 *
 * Defined as a Kotlin `data class`, which automatically provides:
 * - `toString()` for readable console output
 * - `equals()` / `hashCode()` for structural (value-based) equality
 * - `copy()` for creating modified copies without mutating existing instances
 *
 * @property title The title of the book.
 * @property author The full name of the book's author.
 * @property publicationYear The year the book was published.
 * @property numberOfPages Total page count of the publication.
 * @property rating Average reader rating (e.g., on a 0.0 - 5.0 scale).
 */
data class Book(
    val title: String,
    val author: String,
    val publicationYear: Int,
    val numberOfPages: Int,
    val rating: Double
)
