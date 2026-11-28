import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ReadingProgressDataRegressionTest0 {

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
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test01");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test02");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = readingProgressData0.addBook(readingProgress3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test03");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = readingProgressData0.addBook(readingProgress2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test04");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass2 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test05");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        java.lang.Class<?> wildcardClass4 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test06");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.lang.Class<?> wildcardClass5 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test07");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = readingProgressData0.addBook(readingProgress4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test08");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass9 = readingProgressCollection8.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test09");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        boolean boolean7 = readingProgressData0.bookExists("");
        boolean boolean9 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test10");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test11");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = readingProgressData0.addBook(readingProgress6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test12");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        boolean boolean7 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test13");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        java.lang.Class<?> wildcardClass4 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test14");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass2 = readingProgressCollection1.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test15");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        boolean boolean9 = readingProgressData0.bookExists("hi!");
        java.lang.Class<?> wildcardClass10 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test16");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = readingProgressData0.addBook(readingProgress5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test17");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = readingProgressData0.addBook(readingProgress5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test18");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test19");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass5 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test20");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        boolean boolean5 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test21");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass3 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test22");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test23");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass10 = readingProgress9.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNull(readingProgress9);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test24");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass5 = readingProgressData0.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test25");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = readingProgressData0.addBook(readingProgress4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test26");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress8 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertNull(readingProgress8);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test27");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        boolean boolean6 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test28");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = readingProgressData0.addBook(readingProgress5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test29");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass6 = readingProgressCollection5.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test30");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertNull(readingProgress7);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test31");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection6 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress8 = readingProgressData0.getProgress("hi!");
        boolean boolean10 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(readingProgressCollection6);
        org.junit.Assert.assertNull(readingProgress8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test32");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(readingProgress9);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test33");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test34");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("hi!");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNull(readingProgress9);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test35");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass4 = readingProgress3.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test36");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass5 = readingProgressCollection4.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test37");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection6 = readingProgressData0.getAllBooks();
        boolean boolean8 = readingProgressData0.bookExists("hi!");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNotNull(readingProgressCollection6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test38");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        boolean boolean9 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection10 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection10);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test39");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass5 = readingProgressCollection4.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test40");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        java.lang.Class<?> wildcardClass8 = readingProgressData0.getClass();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test41");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        boolean boolean7 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test42");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("hi!");
        boolean boolean8 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(readingProgress6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test43");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress6 = readingProgressData0.getProgress("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNull(readingProgress6);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test44");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection9 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertNotNull(readingProgressCollection9);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test45");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        boolean boolean7 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test46");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection8 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress10 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = readingProgressData0.addBook(readingProgress11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNotNull(readingProgressCollection8);
        org.junit.Assert.assertNull(readingProgress10);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test47");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = readingProgressData0.addBook(readingProgress8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test48");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        boolean boolean5 = readingProgressData0.bookExists("");
        java.util.Collection<ReadingProgress> readingProgressCollection6 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection6);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test49");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("");
        boolean boolean7 = readingProgressData0.bookExists("");
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test50");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = readingProgressData0.addBook(readingProgress5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test51");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress4 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertNull(readingProgress4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test52");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        boolean boolean3 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress5 = readingProgressData0.getProgress("hi!");
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress9 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection10 = readingProgressData0.getAllBooks();
        java.lang.Class<?> wildcardClass11 = readingProgressCollection10.getClass();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(readingProgress5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertNull(readingProgress9);
        org.junit.Assert.assertNotNull(readingProgressCollection10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test53");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = readingProgressData0.addBook(readingProgress4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test54");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = readingProgressData0.addBook(readingProgress3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test55");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection5 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress7 = readingProgressData0.getProgress("");
        boolean boolean9 = readingProgressData0.bookExists("");
        ReadingProgress readingProgress10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = readingProgressData0.addBook(readingProgress10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertNotNull(readingProgressCollection5);
        org.junit.Assert.assertNull(readingProgress7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test56");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection2 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection3 = readingProgressData0.getAllBooks();
        java.util.Collection<ReadingProgress> readingProgressCollection4 = readingProgressData0.getAllBooks();
        boolean boolean6 = readingProgressData0.bookExists("hi!");
        java.util.Collection<ReadingProgress> readingProgressCollection7 = readingProgressData0.getAllBooks();
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNotNull(readingProgressCollection2);
        org.junit.Assert.assertNotNull(readingProgressCollection3);
        org.junit.Assert.assertNotNull(readingProgressCollection4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(readingProgressCollection7);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test57");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        ReadingProgress readingProgress2 = readingProgressData0.getProgress("hi!");
        boolean boolean4 = readingProgressData0.bookExists("hi!");
        ReadingProgress readingProgress5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = readingProgressData0.addBook(readingProgress5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(readingProgress2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressDataRegressionTest0.test58");
        ReadingProgressData readingProgressData0 = new ReadingProgressData();
        java.util.Collection<ReadingProgress> readingProgressCollection1 = readingProgressData0.getAllBooks();
        ReadingProgress readingProgress3 = readingProgressData0.getProgress("");
        ReadingProgress readingProgress4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = readingProgressData0.addBook(readingProgress4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ReadingProgress.getBookTitle()\" because \"progress\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(readingProgressCollection1);
        org.junit.Assert.assertNull(readingProgress3);
    }
}

