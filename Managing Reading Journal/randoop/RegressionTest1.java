import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalEntry journalEntry2 = journalStorage0.getEntry((int) (byte) 0);
        JournalEntry journalEntry8 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate9 = journalEntry8.getDateWritten();
        boolean boolean10 = journalEntry8.hasRating();
        int int11 = journalEntry8.getEntryId();
        boolean boolean12 = journalStorage0.updateEntry(journalEntry8);
        JournalManager journalManager13 = new JournalManager(journalStorage0);
        int int14 = journalStorage0.getEntryCount();
        JournalManager journalManager15 = new JournalManager(journalStorage0);
        JournalEntry journalEntry17 = journalManager15.getEntry(32);
        org.junit.Assert.assertNull(journalEntry2);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNull(journalEntry17);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry((int) (short) -1);
        JournalEntry journalEntry8 = journalStorage0.addEntry("hi!", "hi!", "hi!", (int) (byte) 1);
        JournalEntry journalEntry9 = new JournalEntry(journalEntry8);
        journalEntry8.setReview("hi!");
        java.time.LocalDate localDate12 = journalEntry8.getDateWritten();
        boolean boolean13 = journalEntry8.hasRating();
        java.lang.String str14 = journalEntry8.getNotes();
        java.lang.String str15 = journalEntry8.getBookTitle();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntry8);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalManager journalManager1 = new JournalManager(journalStorage0);
        java.util.ArrayList<JournalEntry> journalEntryList2 = journalStorage0.getAllEntries();
        JournalStorage journalStorage3 = new JournalStorage();
        JournalEntry journalEntry5 = journalStorage3.getEntry((int) (byte) 0);
        JournalEntry journalEntry11 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate12 = journalEntry11.getDateWritten();
        boolean boolean13 = journalEntry11.hasRating();
        int int14 = journalEntry11.getEntryId();
        boolean boolean15 = journalStorage3.updateEntry(journalEntry11);
        boolean boolean16 = journalEntry11.hasReview();
        boolean boolean17 = journalStorage0.updateEntry(journalEntry11);
        int int18 = journalStorage0.getEntryCount();
        boolean boolean20 = journalStorage0.deleteEntry((int) (byte) 10);
        JournalStorage journalStorage21 = new JournalStorage();
        JournalEntry journalEntry27 = new JournalEntry(0, "hi!", "", "", (int) (short) 0);
        boolean boolean28 = journalEntry27.hasNotes();
        boolean boolean29 = journalStorage21.updateEntry(journalEntry27);
        JournalStorage journalStorage30 = new JournalStorage();
        JournalEntry journalEntry36 = new JournalEntry(0, "hi!", "", "", (int) (short) 0);
        boolean boolean37 = journalEntry36.hasNotes();
        boolean boolean38 = journalStorage30.updateEntry(journalEntry36);
        boolean boolean39 = journalEntry36.hasRating();
        boolean boolean40 = journalStorage21.updateEntry(journalEntry36);
        boolean boolean41 = journalEntry36.hasReview();
        boolean boolean42 = journalEntry36.hasReview();
        boolean boolean43 = journalEntry36.hasRating();
        boolean boolean44 = journalStorage0.updateEntry(journalEntry36);
        java.lang.String str45 = journalEntry36.getNotes();
        org.junit.Assert.assertNotNull(journalEntryList2);
        org.junit.Assert.assertNull(journalEntry5);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate6 = journalEntry5.getDateWritten();
        java.lang.String str7 = journalEntry5.getNotes();
        java.lang.String str8 = journalEntry5.getNotes();
        int int9 = journalEntry5.getEntryId();
        java.lang.String str10 = journalEntry5.getReview();
        boolean boolean11 = journalEntry5.hasRating();
        java.time.LocalDate localDate12 = journalEntry5.getDateEdited();
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(localDate12);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry(0);
        java.util.ArrayList<JournalEntry> journalEntryList4 = journalStorage0.getAllEntries();
        boolean boolean6 = journalStorage0.deleteEntry(10);
        java.util.ArrayList<JournalEntry> journalEntryList7 = journalStorage0.getAllEntries();
        boolean boolean9 = journalStorage0.deleteEntry(0);
        JournalManager journalManager10 = new JournalManager(journalStorage0);
        JournalStorage journalStorage11 = new JournalStorage();
        int int12 = journalStorage11.getEntryCount();
        boolean boolean14 = journalStorage11.deleteEntry((int) (short) -1);
        JournalEntry journalEntry19 = journalStorage11.addEntry("hi!", "hi!", "hi!", (int) (byte) 1);
        JournalEntry journalEntry20 = new JournalEntry(journalEntry19);
        boolean boolean21 = journalEntry19.hasRating();
        boolean boolean22 = journalStorage0.updateEntry(journalEntry19);
        JournalEntry journalEntry23 = new JournalEntry(journalEntry19);
        java.time.LocalDate localDate24 = journalEntry23.getDateWritten();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntryList4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(journalEntryList7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(journalEntry19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(localDate24);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry((int) (short) -1);
        JournalEntry journalEntry8 = journalStorage0.addEntry("hi!", "hi!", "hi!", (int) (byte) 1);
        JournalEntry journalEntry9 = new JournalEntry(journalEntry8);
        java.time.LocalDate localDate10 = journalEntry9.getDateEdited();
        boolean boolean11 = journalEntry9.hasReview();
        boolean boolean12 = journalEntry9.hasReview();
        java.lang.String str13 = journalEntry9.getNotes();
        boolean boolean14 = journalEntry9.hasNotes();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntry8);
        org.junit.Assert.assertNull(localDate10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate6 = journalEntry5.getDateWritten();
        int int7 = journalEntry5.getRating();
        JournalEntry journalEntry8 = new JournalEntry(journalEntry5);
        boolean boolean9 = journalEntry8.hasNotes();
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeNotes((int) (short) -1);
        JournalEntry journalEntry4 = journalManager0.getEntry((-1));
        java.util.ArrayList<JournalEntry> journalEntryList5 = journalManager0.getAllEntries();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(journalEntry4);
        org.junit.Assert.assertNotNull(journalEntryList5);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalEntry journalEntry2 = journalStorage0.getEntry((int) '#');
        JournalEntry journalEntry8 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate9 = journalEntry8.getDateWritten();
        boolean boolean10 = journalStorage0.updateEntry(journalEntry8);
        java.lang.String str11 = journalEntry8.getReview();
        JournalEntry journalEntry12 = new JournalEntry(journalEntry8);
        java.lang.String str13 = journalEntry8.getReview();
        boolean boolean14 = journalEntry8.hasReview();
        org.junit.Assert.assertNull(journalEntry2);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        JournalEntry journalEntry5 = new JournalEntry((int) (byte) 1, "", "hi!", "", 0);
        journalEntry5.setNotes("hi!");
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry(0);
        java.util.ArrayList<JournalEntry> journalEntryList4 = journalStorage0.getAllEntries();
        boolean boolean6 = journalStorage0.deleteEntry(10);
        int int7 = journalStorage0.getEntryCount();
        int int8 = journalStorage0.getEntryCount();
        java.lang.Class<?> wildcardClass9 = journalStorage0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntryList4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalEntry journalEntry6 = new JournalEntry(0, "hi!", "", "", (int) (short) 0);
        boolean boolean7 = journalEntry6.hasNotes();
        boolean boolean8 = journalStorage0.updateEntry(journalEntry6);
        JournalEntry journalEntry13 = journalStorage0.addEntry("", "", "", (int) (byte) 0);
        java.util.ArrayList<JournalEntry> journalEntryList14 = journalStorage0.getAllEntries();
        java.util.ArrayList<JournalEntry> journalEntryList15 = journalStorage0.getAllEntries();
        int int16 = journalStorage0.getEntryCount();
        JournalEntry journalEntry18 = journalStorage0.getEntry((int) 'a');
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(journalEntry13);
        org.junit.Assert.assertNotNull(journalEntryList14);
        org.junit.Assert.assertNotNull(journalEntryList15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNull(journalEntry18);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate6 = journalEntry5.getDateWritten();
        boolean boolean7 = journalEntry5.hasRating();
        JournalEntry journalEntry8 = new JournalEntry(journalEntry5);
        int int9 = journalEntry5.getRating();
        java.lang.String str10 = journalEntry5.getBookTitle();
        int int11 = journalEntry5.getRating();
        int int12 = journalEntry5.getRating();
        boolean boolean13 = journalEntry5.hasNotes();
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeRating(100);
        boolean boolean5 = journalManager0.editReview((int) (short) -1, "hi!");
        boolean boolean8 = journalManager0.editRating(0, 10);
        boolean boolean11 = journalManager0.editNotes((int) (short) 100, "hi!");
        boolean boolean14 = journalManager0.editRating((int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        JournalStorage journalStorage0 = new JournalStorage();
        boolean boolean2 = journalStorage0.deleteEntry((int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalEntry journalEntry2 = journalStorage0.getEntry((int) '#');
        JournalEntry journalEntry8 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate9 = journalEntry8.getDateWritten();
        boolean boolean10 = journalStorage0.updateEntry(journalEntry8);
        boolean boolean11 = journalEntry8.hasReview();
        java.lang.String str12 = journalEntry8.getReview();
        boolean boolean13 = journalEntry8.hasRating();
        org.junit.Assert.assertNull(journalEntry2);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeRating(100);
        boolean boolean4 = journalManager0.removeRating((int) (short) 0);
        boolean boolean7 = journalManager0.editRating((int) '#', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            JournalEntry journalEntry12 = journalManager0.addEntry("", "hi!", "", (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be empty.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeRating(100);
        boolean boolean4 = journalManager0.removeRating((int) (short) 0);
        boolean boolean7 = journalManager0.editRating((int) '#', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            JournalEntry journalEntry12 = journalManager0.addEntry("", "", "", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be empty.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate6 = journalEntry5.getDateWritten();
        boolean boolean7 = journalEntry5.hasRating();
        JournalEntry journalEntry8 = new JournalEntry(journalEntry5);
        boolean boolean9 = journalEntry5.hasNotes();
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry(0);
        java.util.ArrayList<JournalEntry> journalEntryList4 = journalStorage0.getAllEntries();
        boolean boolean6 = journalStorage0.deleteEntry(10);
        java.util.ArrayList<JournalEntry> journalEntryList7 = journalStorage0.getAllEntries();
        JournalEntry journalEntry9 = journalStorage0.getEntry((int) (short) 0);
        java.util.ArrayList<JournalEntry> journalEntryList10 = journalStorage0.getAllEntries();
        java.util.ArrayList<JournalEntry> journalEntryList11 = journalStorage0.getAllEntries();
        JournalEntry journalEntry17 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate18 = journalEntry17.getDateWritten();
        int int19 = journalEntry17.getRating();
        boolean boolean20 = journalStorage0.updateEntry(journalEntry17);
        boolean boolean22 = journalStorage0.deleteEntry((int) (short) 10);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntryList4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(journalEntryList7);
        org.junit.Assert.assertNull(journalEntry9);
        org.junit.Assert.assertNotNull(journalEntryList10);
        org.junit.Assert.assertNotNull(journalEntryList11);
        org.junit.Assert.assertNotNull(localDate18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        JournalStorage journalStorage0 = new JournalStorage();
        int int1 = journalStorage0.getEntryCount();
        boolean boolean3 = journalStorage0.deleteEntry(0);
        java.util.ArrayList<JournalEntry> journalEntryList4 = journalStorage0.getAllEntries();
        boolean boolean6 = journalStorage0.deleteEntry(10);
        java.util.ArrayList<JournalEntry> journalEntryList7 = journalStorage0.getAllEntries();
        boolean boolean9 = journalStorage0.deleteEntry(0);
        boolean boolean11 = journalStorage0.deleteEntry((int) ' ');
        JournalEntry journalEntry13 = journalStorage0.getEntry(5);
        java.util.ArrayList<JournalEntry> journalEntryList14 = journalStorage0.getAllEntries();
        JournalEntry journalEntry16 = journalStorage0.getEntry((int) ' ');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(journalEntryList4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(journalEntryList7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(journalEntry13);
        org.junit.Assert.assertNotNull(journalEntryList14);
        org.junit.Assert.assertNull(journalEntry16);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        JournalEntry journalEntry5 = new JournalEntry(0, "hi!", "", "", (int) (short) 0);
        boolean boolean6 = journalEntry5.hasNotes();
        java.lang.String str7 = journalEntry5.getBookTitle();
        java.lang.String str8 = journalEntry5.getReview();
        java.lang.String str9 = journalEntry5.getReview();
        java.lang.String str10 = journalEntry5.getNotes();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalManager journalManager1 = new JournalManager(journalStorage0);
        boolean boolean4 = journalManager1.editRating(0, 0);
        boolean boolean7 = journalManager1.editRating((-1), (-1));
        boolean boolean10 = journalManager1.editRating((int) (short) 1, 10);
        boolean boolean13 = journalManager1.editNotes((int) ' ', "hi!");
        boolean boolean16 = journalManager1.editReview((int) (byte) 0, "hi!");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeNotes((int) (short) -1);
        JournalEntry journalEntry4 = journalManager0.getEntry((-1));
        boolean boolean6 = journalManager0.removeRating(5);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(journalEntry4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        JournalEntry journalEntry5 = new JournalEntry(0, "hi!", "", "", (int) (short) 0);
        boolean boolean6 = journalEntry5.hasRating();
        int int7 = journalEntry5.getEntryId();
        journalEntry5.setNotes("hi!");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate6 = journalEntry5.getDateWritten();
        boolean boolean7 = journalEntry5.hasRating();
        JournalEntry journalEntry8 = new JournalEntry(journalEntry5);
        int int9 = journalEntry5.getRating();
        java.lang.String str10 = journalEntry5.getBookTitle();
        int int11 = journalEntry5.getRating();
        int int12 = journalEntry5.getEntryId();
        journalEntry5.setRating((int) (short) 1);
        java.lang.String str15 = journalEntry5.getNotes();
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        JournalManager journalManager0 = new JournalManager();
        boolean boolean2 = journalManager0.removeNotes((int) (short) -1);
        boolean boolean4 = journalManager0.removeReview((int) '#');
        boolean boolean7 = journalManager0.editReview((int) (byte) 10, "");
        boolean boolean9 = journalManager0.removeRating((int) '#');
        boolean boolean12 = journalManager0.editNotes((int) 'a', "");
        int int13 = journalManager0.getEntryCount();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        JournalEntry journalEntry5 = new JournalEntry((int) (short) 10, "", "", "hi!", (int) (short) 0);
        java.lang.Class<?> wildcardClass6 = journalEntry5.getClass();
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        JournalEntry journalEntry5 = new JournalEntry((int) '4', "hi!", "", "", (int) (short) 0);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        JournalStorage journalStorage0 = new JournalStorage();
        JournalManager journalManager1 = new JournalManager(journalStorage0);
        java.util.ArrayList<JournalEntry> journalEntryList2 = journalStorage0.getAllEntries();
        JournalStorage journalStorage3 = new JournalStorage();
        JournalEntry journalEntry5 = journalStorage3.getEntry((int) (byte) 0);
        JournalEntry journalEntry11 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate12 = journalEntry11.getDateWritten();
        boolean boolean13 = journalEntry11.hasRating();
        int int14 = journalEntry11.getEntryId();
        boolean boolean15 = journalStorage3.updateEntry(journalEntry11);
        boolean boolean16 = journalEntry11.hasReview();
        boolean boolean17 = journalStorage0.updateEntry(journalEntry11);
        JournalStorage journalStorage18 = new JournalStorage();
        JournalEntry journalEntry20 = journalStorage18.getEntry((int) '#');
        JournalEntry journalEntry26 = new JournalEntry((int) (short) -1, "", "", "hi!", 1);
        java.time.LocalDate localDate27 = journalEntry26.getDateWritten();
        boolean boolean28 = journalStorage18.updateEntry(journalEntry26);
        java.lang.String str29 = journalEntry26.getBookTitle();
        journalEntry26.setReview("");
        java.time.LocalDate localDate32 = journalEntry26.getDateWritten();
        java.lang.String str33 = journalEntry26.getReview();
        boolean boolean34 = journalStorage0.updateEntry(journalEntry26);
        JournalEntry journalEntry35 = new JournalEntry(journalEntry26);
        org.junit.Assert.assertNotNull(journalEntryList2);
        org.junit.Assert.assertNull(journalEntry5);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNull(journalEntry20);
        org.junit.Assert.assertNotNull(localDate27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(localDate32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }
}

