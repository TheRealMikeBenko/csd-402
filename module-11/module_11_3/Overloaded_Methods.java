/*
 * Michael Benko
 * 2026-12-20
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 11.3 Makeup Assignment
 * Original Assignment: Module 4.2 – Overloaded Methods
 *
 * Description:
 * This program demonstrates method overloading by calculating
 * the average value of arrays containing different numeric
 * data types. The program displays the original array
 * elements and the average value returned by each overloaded
 * method.
 *
 * Revision:
 * Updated the original Module 4.2 assignment to improve
 * input validation, array iteration, and error handling.
 */

public class Overloaded_Methods {
    
    /**
     * Tests the overloaded average methods using arrays of
     * different numeric types and lengths. Displays each array,
     * its calculated average, and validation test results.
     *
     * @param args command-line arguments (not used)
     */

    public static void main(String[] args) {
        
        // Test arrays of different data types and sizes
        short[] shortArray = {2, 4, 6}; // 3 elements
        int[] intArray = {10, 20, 30, 40}; // 4 elements
        long[] longArray = {100, 200, 300, 400, 500}; // 5 elements
        double[] doubleArray = {1.5, 2.5, 3.5, 4.5, 5.5, 6.5}; // 6 elements
        
        // Display array contents and calculated average
        System.out.println("Short Array:");
        for (short value : shortArray) {
            System.out.print(value + " ");
        }
        System.out.println("\nAverage: " + average(shortArray)+"\n");

        System.out.println("Int Array:");
        for (int value : intArray) {
            System.out.print(value + " ");
        }
        System.out.println("\nAverage: " + average(intArray)+"\n");
        
        System.out.println("Long Array:");
        for (long value : longArray) {
            System.out.print(value + " ");
        }
        System.out.println("\nAverage: " + average(longArray)+"\n");
        
        System.out.println("Double Array:");
        for (double value : doubleArray) {
            System.out.print(value + " ");
        }
        System.out.println("\nAverage: " + average(doubleArray)+"\n");
        
        try {
            int[] emptyArray = {};
            System.out.println(average(emptyArray));
        } catch (IllegalArgumentException e) {
            System.out.println("Empty array test: " + e.getMessage());
        }
        
        try {
            int[] nullArray = null;
            System.out.println(average(nullArray));
        } catch (IllegalArgumentException e) {
            System.out.println("Null array test: " + e.getMessage());
        }        
    }
    
    /**
     * Calculates the average of a short array.
     *
     * @param array the array of short values
     * @return the average as a short, discarding any fractional part
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static short average(short[] array) {
        
        // Reject null or empty arrays before calculating the average.
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException(
                "Array cannot be null or empty."
            );
        }
        
        int total = 0;
        
        for (short value : array) {
            total += value;
        }
        return (short)(total / array.length);
    }
    
    /**
     * Calculates the average of an int array.
     *
     * @param array the array of int values
     * @return the average as an int, discarding any fractional part
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static int average(int[] array) {
        
        // Reject null or empty arrays before calculating the average.
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException(
                "Array cannot be null or empty."
            );
        }
                
        long total = 0;
        
        for (int value : array) {
            total += value;
        }
        return (int)(total / array.length);
    }
    
    /**
     * Calculates the average of a long array.
     *
     * @param array the array of long values
     * @return the average as a long, discarding any fractional part
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static long average(long[] array) {
        
        // Reject null or empty arrays before calculating the average.
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException(
                "Array cannot be null or empty."
            );
        }
        
        long total = 0;
        
        for (long value : array) {
            total += value;
        }
        return total / array.length;
    }
    
    /**
     * Calculates the average of a double array.
     *
     * @param array the array of double values
     * @return the average as a double
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static double average(double[] array) {
        
        // Reject null or empty arrays before calculating the average.
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException(
                "Array cannot be null or empty."
            );
        }
        
        double total = 0.0;
        
        for (double value : array) {
            total += value;
        }
        return total / array.length;
    }    
}