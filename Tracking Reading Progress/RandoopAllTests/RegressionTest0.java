import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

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
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test02");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test03");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test04");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test05");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test06");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test07");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.Class<?> wildcardClass3 = readingProgress2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test08");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test09");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test10");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        int int4 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test11");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.String str4 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test12");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test13");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test14");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        java.lang.Class<?> wildcardClass3 = readingProgress2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test15");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test16");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test17");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getRemainingPages();
        int int6 = readingProgress2.getTotalPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test18");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage((int) ' ');
        java.lang.String str6 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test19");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test20");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getTotalPages();
        java.lang.String str5 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test21");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage(97);
        double double8 = readingProgress2.getProgressPercentage();
        double double9 = readingProgress2.getProgressPercentage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 100.0d + "'", double9 == 100.0d);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test22");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage(97);
        double double8 = readingProgress2.getProgressPercentage();
        java.lang.String str9 = readingProgress2.getBookTitle();
        int int10 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test23");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getTotalPages();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test24");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", 32);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test25");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test26");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        readingProgress2.updateCurrentPage(10);
        int int5 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test27");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        double double6 = readingProgress2.getProgressPercentage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test28");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        java.lang.String str6 = readingProgress2.getBookTitle();
        int int7 = readingProgress2.getCurrentPage();
        readingProgress2.updateCurrentPage(35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test29");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test30");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        int int5 = readingProgress2.getCurrentPage();
        int int6 = readingProgress2.getCurrentPage();
        int int7 = readingProgress2.getCurrentPage();
        int int8 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 97 + "'", int8 == 97);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test31");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test32");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test33");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test34");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test35");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage(97);
        double double8 = readingProgress2.getProgressPercentage();
        java.lang.Class<?> wildcardClass9 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test36");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getRemainingPages();
        int int6 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test37");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '4');
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test38");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass6 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test39");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        java.lang.String str6 = readingProgress2.getBookTitle();
        int int7 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97 + "'", int7 == 97);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test40");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test41");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", 35);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test42");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test43");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (byte) 1);
        java.lang.Class<?> wildcardClass3 = readingProgress2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test44");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage((int) ' ');
        int int6 = readingProgress2.getCurrentPage();
        int int7 = readingProgress2.getRemainingPages();
        double double8 = readingProgress2.getProgressPercentage();
        int int9 = readingProgress2.getCurrentPage();
        readingProgress2.updateCurrentPage(0);
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 65 + "'", int7 == 65);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.98969072164948d + "'", double8 == 32.98969072164948d);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test45");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getCurrentPage();
        int int6 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test46");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) ' ');
        java.lang.Class<?> wildcardClass3 = readingProgress2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test47");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        int int5 = readingProgress2.getCurrentPage();
        int int6 = readingProgress2.getCurrentPage();
        double double7 = readingProgress2.getProgressPercentage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 0.0d + "'", double7 == 0.0d);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test48");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getRemainingPages();
        java.lang.String str6 = readingProgress2.getBookTitle();
        int int7 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test49");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getCurrentPage();
        int int6 = readingProgress2.getRemainingPages();
        int int7 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test50");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        double double4 = readingProgress2.getProgressPercentage();
        int int5 = readingProgress2.getCurrentPage();
        int int6 = readingProgress2.getTotalPages();
        int int7 = readingProgress2.getTotalPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97 + "'", int7 == 97);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test51");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        java.lang.String str4 = readingProgress2.getBookTitle();
        int int5 = readingProgress2.getTotalPages();
        java.lang.String str6 = readingProgress2.getBookTitle();
        int int7 = readingProgress2.getCurrentPage();
        double double8 = readingProgress2.getProgressPercentage();
        java.lang.String str9 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 0.0d + "'", double8 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test52");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        readingProgress2.updateCurrentPage(10);
        java.lang.String str5 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass6 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test53");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getCurrentPage();
        int int5 = readingProgress2.getTotalPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test54");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getCurrentPage();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test55");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 65);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Book title cannot be null or blank.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test56");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getTotalPages();
        readingProgress2.updateCurrentPage((int) ' ');
        int int6 = readingProgress2.getCurrentPage();
        int int7 = readingProgress2.getRemainingPages();
        double double8 = readingProgress2.getProgressPercentage();
        int int9 = readingProgress2.getCurrentPage();
        java.lang.String str10 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 65 + "'", int7 == 65);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.98969072164948d + "'", double8 == 32.98969072164948d);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test57");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '#');
        int int3 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }
}

