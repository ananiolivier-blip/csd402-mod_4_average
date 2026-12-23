
/**
 * File: AverageTest.java
 * Author: Anani Amaizo
 * Course: 402, 4
 * Date: 12/23/2026
 *
 * Purpose: Demonstrates method overloading by providing four versions of
 * average() for short, int, long, and double arrays. The main method tests
 * each version with an array of a different size and displays the results.
 *
 * Note: For the integer types (short, int, long) the average is computed with
 * integer division, so any fractional part is truncated.
 */
public class AverageTest {

    /** Returns the average of a short array (truncated). Returns 0 if empty/null. */
    public static short average(short[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        int sum = 0;                 // int avoids short overflow
        for (short value : array) {
            sum += value;
        }
        return (short) (sum / array.length);
    }

    /** Returns the average of an int array (truncated). Returns 0 if empty/null. */
    public static int average(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        long sum = 0;                // long avoids int overflow
        for (int value : array) {
            sum += value;
        }
        return (int) (sum / array.length);
    }

    /** Returns the average of a long array (truncated). Returns 0 if empty/null. */
    public static long average(long[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        long sum = 0;
        for (long value : array) {
            sum += value;
        }
        return sum / array.length;
    }

    /** Returns the average of a double array. Returns 0.0 if empty/null. */
    public static double average(double[] array) {
        if (array == null || array.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double value : array) {
            sum += value;
        }
        return sum / array.length;
    }

    /** Prints the elements of any array of numbers in a readable form. */
    private static String format(Object arr) {
        if (arr instanceof short[]) return java.util.Arrays.toString((short[]) arr);
        if (arr instanceof int[]) return java.util.Arrays.toString((int[]) arr);
        if (arr instanceof long[]) return java.util.Arrays.toString((long[]) arr);
        return java.util.Arrays.toString((double[]) arr);
    }

    public static void main(String[] args) {
        // Four arrays, each a different size
        short[] shortArray = {10, 20, 30, 45};                        // 4 elements
        int[] intArray = {100, 250, 375, 400, 525};                   // 5 elements
        long[] longArray = {1000000000L, 2000000000L, 3000000000L,
                            4000000000L, 5000000000L, 6000000000L};   // 6 elements
        double[] doubleArray = {1.5, 2.75, 3.25, 4.5, 5.125, 6.0, 7.875}; // 7 elements

        System.out.println("=====================================");
        System.out.println("        OVERLOADED AVERAGE TEST");
        System.out.println("=====================================");

        System.out.println("\nShort array (" + shortArray.length + " elements)");
        System.out.println("  Elements: " + format(shortArray));
        System.out.println("  Average : " + average(shortArray));

        System.out.println("\nInt array (" + intArray.length + " elements)");
        System.out.println("  Elements: " + format(intArray));
        System.out.println("  Average : " + average(intArray));

        System.out.println("\nLong array (" + longArray.length + " elements)");
        System.out.println("  Elements: " + format(longArray));
        System.out.println("  Average : " + average(longArray));

        System.out.println("\nDouble array (" + doubleArray.length + " elements)");
        System.out.println("  Elements: " + format(doubleArray));
        System.out.printf("  Average : %.4f%n", average(doubleArray));

        System.out.println("\n=====================================");
    }
}
