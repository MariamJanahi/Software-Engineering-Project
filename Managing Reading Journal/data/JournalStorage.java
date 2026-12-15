import java.util.ArrayList;

/**
 * Stores all the journal entries while the program is running.
 * <p>
 * This is the data layer of the Managing Reading Journal use case. It holds the whole list of
 * {@link JournalEntry} objects in an {@link ArrayList}, and adds, finds, updates and removes entries in it.
 * It also hands out a new ID for every entry it stores, starting from 1, so no two entries share an ID.
 * </p>
 * <p>
 * The stored entries never leave this class. Every method that returns an entry returns a copy, so
 * changing that copy does not change the journal. A change is only kept once it is saved back with
 * {@link #updateEntry(JournalEntry)}, which {@link JournalManager} does after checking the change.
 * </p>
 * <p>
 * It does not check whether the data makes sense, that is done by {@link JournalManager} in the
 * business layer before anything reaches this class. The entries are kept in memory, so this is the
 * only class that would need to change to save them to a file instead.
 * </p>
 * @author Khadija Saeed Albasri 202200734
 */
public class JournalStorage {
    private ArrayList<JournalEntry> entries;
    private int nextEntryId;

    /**
     * Creates an empty journal. The first entry stored will get the ID 1.
     */
    public JournalStorage() {
        entries = new ArrayList<>();
        nextEntryId = 1;
    }

    /**
     * Creates a new entry with the next available ID and stores it.
     *
     * @param bookTitle the title of the book the entry is about
     * @param notes the notes and thoughts, or an empty string
     * @param review the review, or an empty string
     * @param rating the star rating, or 0 if there is none
     * @return a copy of the entry that was stored, including its new ID
     */
    public JournalEntry addEntry(String bookTitle, String notes, String review, int rating) {
        JournalEntry entry = new JournalEntry(nextEntryId, bookTitle, notes, review, rating);
        entries.add(entry);
        nextEntryId++;
        return new JournalEntry(entry);
    }

    /**
     * Finds an entry by its ID.
     *
     * @param entryId the ID of the entry to look for
     * @return a copy of the matching entry, or null if no entry has that ID
     */
    public JournalEntry getEntry(int entryId) {
        JournalEntry entry = findEntry(entryId);
        return (entry == null) ? null : new JournalEntry(entry);
    }

    /**
     * Returns every entry in the journal. The list and the entries in it are copies, so other
     * classes cannot add, remove or change entries without going through this class.
     *
     * @return copies of all entries, in the order they were written
     */
    public ArrayList<JournalEntry> getAllEntries() {
        ArrayList<JournalEntry> copies = new ArrayList<>();
        for (JournalEntry entry : entries) {
            copies.add(new JournalEntry(entry));
        }
        return copies;
    }

    /**
     * Saves changes made to an entry. The stored entry with the same ID is replaced by a copy of
     * the one given.
     *
     * @param changedEntry the entry with its changes
     * @return true if the entry was found and saved, false if no entry has that ID
     */
    public boolean updateEntry(JournalEntry changedEntry) {
        JournalEntry stored = findEntry(changedEntry.getEntryId());
        if (stored == null) {
            return false;
        }
        entries.set(entries.indexOf(stored), new JournalEntry(changedEntry));
        return true;
    }

    /**
     * Removes an entry from the journal. Its ID is not reused.
     *
     * @param entryId the ID of the entry to remove
     * @return true if the entry was found and removed, false if no entry has that ID
     */
    public boolean deleteEntry(int entryId) {
        JournalEntry entry = findEntry(entryId);
        if (entry == null) {
            return false;
        }
        entries.remove(entry);
        return true;
    }

    /**
     * Returns how many entries are stored.
     *
     * @return the number of entries in the journal
     */
    public int getEntryCount() {
        return entries.size();
    }

    // Finds the stored entry itself (not a copy). Only used inside this class.
    private JournalEntry findEntry(int entryId) {
        for (JournalEntry entry : entries) {
            if (entry.getEntryId() == entryId) {
                return entry;
            }
        }
        return null;
    }
}
