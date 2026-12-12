import java.util.Collection;  // Imports the Collection interface to return all books.
import java.util.LinkedHashMap;  // Imports LinkedHashMap to preserve the insertion order.
import java.util.Map;  // Imports the Map interface to store books using keys and values.

/**
 * Manages the storage and retrieval of reading progress records.
 */
public class ReadingProgressData {
    // Stores each book title as a key and its ReadingProgress object as a value.
    private Map<String, ReadingProgress> progressData;

    /**
     * Initializes the reading progress data storage.
     */
    public ReadingProgressData() {
        progressData = new LinkedHashMap<>();
    }

    /**
     * Adds a book if it does not already exist.
     *
     * @param progress the reading progress record to add
     * @return true if the book was added, or false otherwise
     */
    public boolean addBook(ReadingProgress progress) {
        // Check that the progress object and book title are not null or blank.
        if (progress == null || progress.getBookTitle() == null || progress.getBookTitle().isBlank()) {
            return false;
        }

        // Get the book title.
        String title = progress.getBookTitle();

        // Check whether the book title already exists.
        if (progressData.containsKey(title.toLowerCase())) {
            return false;
        }

        // Store the book using its lowercase title as the key.
        progressData.put(title.toLowerCase(), progress);

        // Indicate that the book was added successfully.
        return true;
    }

    /**
     * Finds a book using its title.
     *
     * @param bookTitle the title of the book to find
     * @return the reading progress record, or null if not found
     */
    public ReadingProgress getProgress(String bookTitle) {
        // Check that the book title is not null or blank.
        if (bookTitle == null || bookTitle.isBlank()) {
            return null;
        }

        return progressData.get(bookTitle.toLowerCase());
    }

    /**
     * Returns all stored books.
     *
     * @return a collection of all reading progress records
     */
    public Collection<ReadingProgress> getAllBooks() {

        return progressData.values();
    }

    /**
     * Checks whether a book exists in the collection.
     *
     * @param bookTitle the title of the book to check
     * @return true if the book exists, or false otherwise
     */
    public boolean bookExists(String bookTitle) {
        // Check that the book title is not null or blank.
        if (bookTitle == null || bookTitle.isBlank()) {
            return false;
        }

        // Check whether the book exists using its lowercase title.
        return progressData.containsKey(bookTitle.toLowerCase());
    }
}


