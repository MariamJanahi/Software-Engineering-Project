import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ReadingProgressRegressionTest0 {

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
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test01");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.Class<?> wildcardClass3 = readingProgress2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test02");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test03");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test04");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test05");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass6 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test06");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test07");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) '4');
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test08");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        readingProgress2.updateCurrentPage(0);
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test09");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        readingProgress2.updateCurrentPage(0);
        java.lang.Class<?> wildcardClass7 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test10");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test11");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test12");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test13");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test14");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        java.lang.String str5 = readingProgress2.getBookTitle();
        int int6 = readingProgress2.getTotalPages();
        int int7 = readingProgress2.getTotalPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test15");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        java.lang.String str5 = readingProgress2.getBookTitle();
        java.lang.String str6 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test16");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test17");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("hi!", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test18");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass5 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test19");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test20");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) '4');
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test21");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) 10);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test22");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        double double5 = readingProgress2.getProgressPercentage();
        java.lang.String str6 = readingProgress2.getBookTitle();
        int int7 = readingProgress2.getTotalPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test23");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test24");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        int int6 = readingProgress2.getCurrentPage();
        int int7 = readingProgress2.getCurrentPage();
        java.lang.Class<?> wildcardClass8 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test25");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 100);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test26");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (byte) 10);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test27");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        int int6 = readingProgress2.getCurrentPage();
        java.lang.Class<?> wildcardClass7 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test28");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) 10);
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test29");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getCurrentPage();
        double double5 = readingProgress2.getProgressPercentage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test30");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        readingProgress2.updateCurrentPage((int) ' ');
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test31");
        // The following exception was thrown during execution in test generation
        try {
            ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Total pages must be greater than zero.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test32");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        double double6 = readingProgress2.getProgressPercentage();
        java.lang.String str7 = readingProgress2.getBookTitle();
        int int8 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test33");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        double double3 = readingProgress2.getProgressPercentage();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test34");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test35");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        double double6 = readingProgress2.getProgressPercentage();
        java.lang.String str7 = readingProgress2.getBookTitle();
        java.lang.String str8 = readingProgress2.getBookTitle();
        int int9 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test36");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        java.lang.String str6 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test37");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getCurrentPage();
        int int5 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test38");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        double double5 = readingProgress2.getProgressPercentage();
        int int6 = readingProgress2.getRemainingPages();
        int int7 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test39");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getCurrentPage();
        int int5 = readingProgress2.getTotalPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test40");
        ReadingProgress readingProgress2 = new ReadingProgress("", 97);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test41");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test42");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test43");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) (short) 1);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test44");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test45");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test46");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        double double3 = readingProgress2.getProgressPercentage();
        int int4 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test47");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        int int5 = readingProgress2.getRemainingPages();
        int int6 = readingProgress2.getCurrentPage();
        int int7 = readingProgress2.getCurrentPage();
        double double8 = readingProgress2.getProgressPercentage();
        int int9 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 0.0d + "'", double8 == 0.0d);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test48");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getRemainingPages();
        int int4 = readingProgress2.getRemainingPages();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test49");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", (int) 'a');
        int int3 = readingProgress2.getRemainingPages();
        java.lang.Class<?> wildcardClass4 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test50");
        ReadingProgress readingProgress2 = new ReadingProgress("", 10);
        int int3 = readingProgress2.getRemainingPages();
        readingProgress2.updateCurrentPage(0);
        int int6 = readingProgress2.getRemainingPages();
        java.lang.String str7 = readingProgress2.getBookTitle();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test51");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        double double6 = readingProgress2.getProgressPercentage();
        java.lang.Class<?> wildcardClass7 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test52");
        ReadingProgress readingProgress2 = new ReadingProgress("hi!", 10);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test53");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        java.lang.String str5 = readingProgress2.getBookTitle();
        int int6 = readingProgress2.getTotalPages();
        java.lang.Class<?> wildcardClass7 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test54");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (byte) 1);
        int int3 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test55");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        int int4 = readingProgress2.getTotalPages();
        java.lang.String str5 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass6 = readingProgress2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test56");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        int int3 = readingProgress2.getCurrentPage();
        java.lang.String str4 = readingProgress2.getBookTitle();
        double double5 = readingProgress2.getProgressPercentage();
        // The following exception was thrown during execution in test generation
        try {
            readingProgress2.updateCurrentPage((int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Page must be between 0 and 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test57");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        double double6 = readingProgress2.getProgressPercentage();
        java.lang.String str7 = readingProgress2.getBookTitle();
        java.lang.String str8 = readingProgress2.getBookTitle();
        int int9 = readingProgress2.getCurrentPage();
        int int10 = readingProgress2.getCurrentPage();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test58");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) 'a');
        java.lang.String str3 = readingProgress2.getBookTitle();
        int int4 = readingProgress2.getCurrentPage();
        readingProgress2.updateCurrentPage((int) (byte) 10);
        int int7 = readingProgress2.getTotalPages();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97 + "'", int7 == 97);
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test59");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) '#');
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ReadingProgressRegressionTest0.test60");
        ReadingProgress readingProgress2 = new ReadingProgress("", (int) (short) 1);
        java.lang.String str3 = readingProgress2.getBookTitle();
        double double4 = readingProgress2.getProgressPercentage();
        java.lang.String str5 = readingProgress2.getBookTitle();
        double double6 = readingProgress2.getProgressPercentage();
        java.lang.String str7 = readingProgress2.getBookTitle();
        java.lang.Class<?> wildcardClass8 = readingProgress2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(wildcardClass8);
    }
}

