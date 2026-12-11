package business;

import data.Book;

/**
 * Manages a collection of books in memory with validation and search support.
 */
public class BookManager {

    private static final int MAX_BOOKS = 100;
    private static final String[] VALID_STATUSES = {"To Read", "Reading", "Finished"};

    private Book[] books;
    private int BookCount;

    /**
     * Creates a new BookManager with capacity for up to 100 books.
     */
    public BookManager() {
        books = new Book[MAX_BOOKS];
        BookCount = 0;
    }

    /**
     * Checks whether a string is non-null and not blank.
     *
     * @param value the string to validate
     * @return true if non-null and contains non-whitespace characters, false otherwise
     */
    private boolean isValidText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Checks whether a status matches one of the allowed reading statuses.
     *
     * @param status the status string to check
     * @return true if status is valid, false otherwise
     */
    private boolean isValidStatus(String status) {
        if (status == null) {
            return false;
        }
        String trimmed = status.trim();
        for (String valid : VALID_STATUSES) {
            if (valid.equalsIgnoreCase(trimmed)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Normalizes a valid status string to standard casing ("To Read", "Reading", or "Finished").
     *
     * @param status a validated status string
     * @return the normalized status string
     */
    private String normalizeStatus(String status) {
        String trimmed = status.trim();
        for (String valid : VALID_STATUSES) {
            if (valid.equalsIgnoreCase(trimmed)) {
                return valid;
            }
        }
        return trimmed;
    }

    /**
     * Finds and returns the Book with the given ID, or null if not found.
     *
     * @param bookId the ID to search for
     * @return the matching Book, or null if no book has that ID
     */
    public Book findBookById(int bookId) {
        for (int i = 0; i < BookCount; i++) {
            if (books[i].getBookID() == bookId) {
                return books[i];
            }
        }
        return null;
    }

    /**
     * Adds a new book if capacity allows, the ID is unique, fields are non-blank,
     * and the status is valid.
     *
     * @param bookId the unique ID of the book
     * @param title  the title of the book
     * @param author the author of the book
     * @param genre  the genre of the book
     * @param status the status ("To Read", "Reading", or "Finished")
     * @return true if the book was added, false otherwise
     */
    public boolean AddBook(int bookId, String title, String author, String genre, String status) {
        if (BookCount >= books.length) {
            return false;
        }
        if (findBookById(bookId) != null) {
            return false;
        }
        if (!isValidText(title) || !isValidText(author) || !isValidText(genre) || !isValidStatus(status)) {
            return false;
        }

        Book newBook = new Book(
                bookId,
                title.trim(),
                author.trim(),
                genre.trim(),
                normalizeStatus(status)
        );
        books[BookCount] = newBook;
        BookCount++;
        return true;
    }

    /**
     * Returns the underlying array of books.
     *
     * @return the array of books
     */
    public Book[] getAllBooks() {
        return books;
    }

    /**
     * Returns the current number of stored books.
     *
     * @return the count of books
     */
    public int getBookCount() {
        return BookCount;
    }

    /**
     * Updates an existing book's details if found and all provided fields are valid.
     *
     * @param bookId    the ID of the book to update
     * @param newTitle  the new title
     * @param newAuthor the new author
     * @param newGenre  the new genre
     * @param newStatus the new status ("To Read", "Reading", or "Finished")
     * @return true if updated successfully, false if not found or invalid input
     */
    public boolean UpdateBook(int bookId, String newTitle, String newAuthor, String newGenre, String newStatus) {
        Book existing = findBookById(bookId);
        if (existing == null) {
            return false;
        }
        if (!isValidText(newTitle) || !isValidText(newAuthor) || !isValidText(newGenre) || !isValidStatus(newStatus)) {
            return false;
        }

        existing.setTitle(newTitle.trim());
        existing.setAuthor(newAuthor.trim());
        existing.setGenre(newGenre.trim());
        existing.setStatus(normalizeStatus(newStatus));
        return true;
    }

    /**
     * Deletes a book by ID using swap-with-last removal.
     *
     * @param bookId the ID of the book to delete
     * @return true if a matching book was found and deleted, false otherwise
     */
    public boolean DeleteBook(int bookId) {
        for (int i = 0; i < BookCount; i++) {
            if (books[i].getBookID() == bookId) {
                books[i] = books[BookCount - 1];
                books[BookCount - 1] = null;
                BookCount--;
                return true;
            }
        }
        return false;
    }
}
