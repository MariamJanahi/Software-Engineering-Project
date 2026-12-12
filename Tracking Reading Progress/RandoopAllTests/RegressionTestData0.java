import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTestData0 {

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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test01");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test02");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.lang.Class<?> wildcardClass3 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test03");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test04");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = null;
        boolean boolean11 = readingProgressData0.addBook(readingProgress10);
        java.lang.Class<?> wildcardClass12 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test05");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection6 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(readingProgressCollection6);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test06");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass3 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test07");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass6 = readingProgressCollection5.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test08");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test09");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        boolean boolean10 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test10");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        boolean boolean12 = readingProgressData0.bookExists("");
        java.lang.Class<?> wildcardClass13 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test11");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = null;
        boolean boolean11 = readingProgressData0.addBook(readingProgress10);
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress14 = null;
        boolean boolean15 = readingProgressData0.addBook(readingProgress14);
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(readingProgress13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test12");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        boolean boolean10 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress14 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNull(readingProgress14);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test13");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = null;
        boolean boolean8 = readingProgressData0.addBook(readingProgress7);
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection14 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertNotNull(readingProgressCollection14);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test14");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection11 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress12 = null;
        boolean boolean13 = readingProgressData0.addBook(readingProgress12);
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test15");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress4 = null;
        boolean boolean5 = readingProgressData0.addBook(readingProgress4);
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test16");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        boolean boolean11 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(readingProgress13);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test17");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress5 = null;
        boolean boolean6 = readingProgressData0.addBook(readingProgress5);
        java.util.Collection<ReadingProgress> readingProgressCollection7 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass8 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test18");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNull(readingProgress9);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test19");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test20");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress5 = null;
        boolean boolean6 = readingProgressData0.addBook(readingProgress5);
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        java.lang.Class<?> wildcardClass11 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test21");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress11 = null;
        boolean boolean12 = readingProgressData0.addBook(readingProgress11);
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test22");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test23");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.lang.Class<?> wildcardClass5 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test24");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        java.util.Collection<ReadingProgress> readingProgressCollection11 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection11);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test25");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        boolean boolean12 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        boolean boolean15 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test26");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        boolean boolean12 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass14 = readingProgressCollection13.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test27");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = null;
        boolean boolean8 = readingProgressData0.addBook(readingProgress7);
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress15 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertNull(readingProgress15);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test28");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        boolean boolean12 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test29");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = null;
        boolean boolean11 = readingProgressData0.addBook(readingProgress10);
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress15 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(readingProgress13);
        org.junit.Assert.assertNull(readingProgress15);
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test30");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test31");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress5 = null;
        boolean boolean6 = readingProgressData0.addBook(readingProgress5);
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        boolean boolean10 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test32");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test33");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test34");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = null;
        boolean boolean11 = readingProgressData0.addBook(readingProgress10);
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass14 = readingProgress13.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(readingProgress13);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test35");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress8 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertNull(readingProgress8);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test36");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        ReadingProgress readingProgress11 = null;
        boolean boolean12 = readingProgressData0.addBook(readingProgress11);
        boolean boolean14 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test37");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        boolean boolean12 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection14 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertNotNull(readingProgressCollection14);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test38");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = null;
        boolean boolean11 = readingProgressData0.addBook(readingProgress10);
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection14 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(readingProgress13);
        org.junit.Assert.assertNotNull(readingProgressCollection14);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test39");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress6 = null;
        boolean boolean7 = readingProgressData0.addBook(readingProgress6);
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress11 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(readingProgress9);
        org.junit.Assert.assertNull(readingProgress11);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test40");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        boolean boolean12 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress14 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(readingProgress14);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test41");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.lang.Class<?> wildcardClass1 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test42");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = null;
        boolean boolean8 = readingProgressData0.addBook(readingProgress7);
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        boolean boolean15 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test43");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress5 = null;
        boolean boolean6 = readingProgressData0.addBook(readingProgress5);
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress14 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNull(readingProgress14);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test44");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        boolean boolean10 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass14 = readingProgressCollection13.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test45");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = null;
        boolean boolean8 = readingProgressData0.addBook(readingProgress7);
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection13 = readingProgressData0.getAllBooks();
        boolean boolean15 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertNotNull(readingProgressCollection13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test46");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        boolean boolean10 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress13 = null;
        boolean boolean14 = readingProgressData0.addBook(readingProgress13);
        java.util.Collection<ReadingProgress> readingProgressCollection15 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection15);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test47");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        boolean boolean10 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection11 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection11);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test48");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress6 = null;
        boolean boolean7 = readingProgressData0.addBook(readingProgress6);
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test49");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = null;
        boolean boolean8 = readingProgressData0.addBook(readingProgress7);
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass11 = readingProgress10.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(readingProgress10);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test50");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.lang.Class<?> wildcardClass5 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test51");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        boolean boolean10 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress11 = null;
        boolean boolean12 = readingProgressData0.addBook(readingProgress11);
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test52");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress5 = null;
        boolean boolean6 = readingProgressData0.addBook(readingProgress5);
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test53");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        boolean boolean6 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test54");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        boolean boolean8 = readingProgressData0.bookExists("");
        boolean boolean10 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection11 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress13 = readingProgressData0.getProgress("hi!");
        boolean boolean15 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress17 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection11);
        org.junit.Assert.assertNull(readingProgress13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(readingProgress17);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test55");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection6 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(readingProgressCollection6);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test56");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        boolean boolean4 = readingProgressData0.addBook(readingProgress3);
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress9 = null;
        boolean boolean10 = readingProgressData0.addBook(readingProgress9);
        ReadingProgress readingProgress12 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(readingProgress12);
    }
}

