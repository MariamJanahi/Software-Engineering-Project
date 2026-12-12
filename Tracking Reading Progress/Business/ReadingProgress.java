/**
 * Represents a book and tracks the reader's progress.
 */
public class ReadingProgress {
    private String bookTitle; // Stores the title of the book.
    private int totalPages; // Stores the total number of pages in the book.
    private int currentPage; // Stores the current page reached by the reader.

    /**
     * Creates a reading progress record for a book.
     *
     * @param bookTitle the title of the book
     * @param totalPages the total number of pages
     * @throws IllegalArgumentException if the title is null or blank,
     * or if totalPages is not positive
     */
    public ReadingProgress(String bookTitle, int totalPages) {
        // Check that the book title is not null or blank.
        if (bookTitle == null || bookTitle.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be null or blank.");
        }

        // Ensure that the total number of pages is valid.
        if (totalPages <= 0) {
            throw new IllegalArgumentException("Total pages must be greater than zero.");
        }

        // Initialize the book's title and total pages.
        this.bookTitle = bookTitle;
        this.totalPages = totalPages;

        // Reading progress starts at page zero.
        this.currentPage = 0;
    }

    /**
     * Updates the current reading page.
     *
     * @param page the new current page
     * @throws IllegalArgumentException if the page is negative
     * or exceeds the total number of pages
     */
    public void updateCurrentPage(int page) {
        // Validate the page number before updating progress.
        if (page < 0 || page > totalPages) {
            throw new IllegalArgumentException("Page must be between 0 and " + totalPages);
        }

        // Update the current page if the value is valid.
        currentPage = page;
    }

    /**
     * Calculates and returns the reading progress percentage.
     *
     * @return the reading progress percentage
     */
    public double getProgressPercentage() {
        // Convert to double to allow decimal division.
        return (double) currentPage / totalPages * 100;
    }

    /**
     * Returns the number of pages remaining.
     *
     * @return the number of unread pages
     */
    public int getRemainingPages() {
        // Subtract the current page from the total pages.
        return totalPages - currentPage;
    }

    /**
     * Returns the book title.
     *
     * @return the title of the book
     */
    public String getBookTitle() {
        return bookTitle;
    }

    /**
     * Returns the total number of pages.
     *
     * @return the total number of pages
     */
    public int getTotalPages() {
        return totalPages;
    }

    /**
     * Returns the current reading page.
     *
     * @return the current page
     */
    public int getCurrentPage() {
        return currentPage;
    }
}

