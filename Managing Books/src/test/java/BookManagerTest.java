import business.BookManager;
import data.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BookManager} CRUD operations, lookup, and input validation.
 */
public class BookManagerTest {

    private BookManager manager;

    /**
     * Creates a fresh {@link BookManager} before each test.
     */
    @BeforeEach
    public void setUp() {
        manager = new BookManager();
    }

    /**
     * Verifies initial count and non-null book array.
     */
    @Test
    public void testInitialState() {
        assertEquals(0, manager.getBookCount());
        assertNotNull(manager.getAllBooks());
    }

    /**
     * Verifies adding a valid book succeeds and stores it.
     */
    @Test
    public void testAddBookSuccess() {
        boolean added = manager.AddBook(101, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", "Reading");

        assertTrue(added);
        assertEquals(1, manager.getBookCount());

        Book[] books = manager.getAllBooks();
        assertEquals("The Lord of the Rings", books[0].getTitle());
        assertEquals(101, books[0].getBookID());
    }

    /**
     * Verifies duplicate book IDs are rejected.
     */
    @Test
    public void testAddBookDuplicateIdRejected() {
        assertTrue(manager.AddBook(101, "Book One", "Author One", "Genre One", "To Read"));
        assertFalse(manager.AddBook(101, "Book Two", "Author Two", "Genre Two", "Reading"));
        assertEquals(1, manager.getBookCount());
    }

    /**
     * Verifies blank fields are rejected when adding a book.
     */
    @Test
    public void testAddBookBlankFieldRejected() {
        assertFalse(manager.AddBook(102, "   ", "Author One", "Genre One", "To Read"));
        assertFalse(manager.AddBook(103, "Title", "", "Genre One", "To Read"));
        assertFalse(manager.AddBook(104, "Title", "Author One", "  ", "To Read"));
        assertEquals(0, manager.getBookCount());
    }

    /**
     * Verifies invalid status values are rejected.
     */
    @Test
    public void testAddBookInvalidStatusRejected() {
        assertFalse(manager.AddBook(105, "Title", "Author", "Genre", "InvalidStatus"));
        assertEquals(0, manager.getBookCount());
    }

    /**
     * Verifies adding beyond the 100-book limit returns false.
     */
    @Test
    public void testAddBookWhenFull() {
        for (int i = 1; i <= 100; i++) {
            assertTrue(manager.AddBook(i, "Book " + i, "Author " + i, "Genre", "To Read"));
        }

        assertEquals(100, manager.getBookCount());
        assertFalse(manager.AddBook(101, "Overflow Book", "Author", "Genre", "Reading"));
        assertEquals(100, manager.getBookCount());
    }

    /**
     * Verifies finding an existing book by ID and returning null for missing IDs.
     */
    @Test
    public void testFindBookById() {
        manager.AddBook(10, "Dune", "Frank Herbert", "Sci-Fi", "Reading");

        Book found = manager.findBookById(10);
        assertNotNull(found);
        assertEquals("Dune", found.getTitle());
        assertNull(manager.findBookById(999));
    }

    /**
     * Verifies updating an existing book with valid details succeeds.
     */
    @Test
    public void testUpdateBookSuccess() {
        manager.AddBook(101, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", "Reading");

        boolean updated = manager.UpdateBook(101, "To Kill a Mockingbird", "Harper Lee", "Classic Fiction", "Finished");
        assertTrue(updated);

        Book book = manager.findBookById(101);
        assertNotNull(book);
        assertEquals("To Kill a Mockingbird", book.getTitle());
        assertEquals("Finished", book.getStatus());
    }

    /**
     * Verifies updating a non-existent book ID returns false.
     */
    @Test
    public void testUpdateBookMissingIdFails() {
        boolean failedUpdate = manager.UpdateBook(999, "Fake Title", "Author", "Genre", "To Read");
        assertFalse(failedUpdate);
    }

    /**
     * Verifies updating with invalid status or blank field returns false.
     */
    @Test
    public void testUpdateBookInvalidInputFails() {
        manager.AddBook(101, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", "Reading");

        assertFalse(manager.UpdateBook(101, "", "Author", "Genre", "Reading"));
        assertFalse(manager.UpdateBook(101, "Title", "Author", "Genre", "Unknown"));
    }

    /**
     * Verifies deleting an existing book updates count and clears trailing slot.
     */
    @Test
    public void testDeleteBookSuccess() {
        manager.AddBook(1, "Pride and Prejudice", "Jane Austen", "Classic", "Reading");
        manager.AddBook(2, "Crime and Punishment", "Fyodor Dostoevsky", "Psychological Fiction", "To Read");
        manager.AddBook(3, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", "Finished");

        assertEquals(3, manager.getBookCount());

        boolean deleted = manager.DeleteBook(1);
        assertTrue(deleted);
        assertEquals(2, manager.getBookCount());

        Book[] books = manager.getAllBooks();
        assertEquals(3, books[0].getBookID());
        assertEquals("The Lord of the Rings", books[0].getTitle());
        assertNull(books[2]);
    }

    /**
     * Verifies deleting a non-existent book ID returns false.
     */
    @Test
    public void testDeleteBookMissingIdFails() {
        boolean failedDelete = manager.DeleteBook(999);
        assertFalse(failedDelete);
    }
}
