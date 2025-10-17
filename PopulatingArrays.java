import java.util.Arrays; // Import Arrays class
import java.util.Random; // Import Random class to generate random numbers

/**
 * This program generates 5 arrays with 10 random numbers each
 * between 0 and 100. It sorts each array and prints its average.
 *
 * Author: Angel
 * Version: 1.0
 * Since: 2025-10-13
 */
public final class PopulatingArrays { // Start of the class

    /** Minimum random number (inclusive). */
    static final int MIN = 0; // Smallest number

    /** Maximum random number (inclusive). */
    static final int MAX = 100; // Largest number

    /** Array size (how many numbers in one array). */
    static final int ARRAY_SIZE = 10; // Number of random numbers per line

    /** Number of arrays (how many lines of numbers). */
    static final int NUM_ARRAYS = 5; // Total number of arrays

    /**
     * Private constructor to prevent instantiation.
     */
    private PopulatingArrays() {
        // Constructor is private so class cannot be instantiated
        throw new IllegalStateException("Utility class");
        // Prevent creating objects of this class
    }

    /**
     * Generates an array with random numbers between MIN and MAX.
     *
     * @return the generated array
     */
    public static int[] generateRandomArray() {
        // Method to create and return an array of random numbers
        Random rand = new Random(); // Create a Random object
        int[] array = new int[ARRAY_SIZE]; // Create an array of size 10

        // Loop through the array to fill it with random numbers
        for (int i = 0; i < ARRAY_SIZE; i++) { // Start at index 0, go up to 9
            int randNum = rand.nextInt(MAX - MIN + 1) + MIN;
            // Generate a random number between MIN and MAX
            array[i] = randNum;
            // Store the random number into the array at index i
            System.out.print(randNum + " ");
            // Print the number followed by a space
        }

        System.out.println();
        // Print a new line after all 10 numbers
        return array; // Return the filled array
    }

    /**
     * Sorts an array and prints it with its average value.
     *
     * @param array the array to sort and process
     */
    public static void sortAndAverage(final int[] array) {
        // Method to sort and calculate average
        Arrays.sort(array); // Sort the array from smallest to largest

        int total = 0; // Variable to keep the sum of all numbers

        // Loop through each number in the array
        for (int num : array) { // Enhanced for loop
            System.out.print(num + " ");
            // Print each number in sorted order
            total += num; // Add the number to the total sum
        }

        double average = (double) total / array.length;
        // Calculate the average by dividing total by array size
        System.out.printf("  Average: %.1f%n", average);
        // Print the average with 1 decimal place
    }

    /**
     * Main method to run the program.
     *
     * @param args Unused.
     */
    public static void main(final String[] args) { // Program starts
        System.out.println("Random Numbers");
        // Print a title for random numbers

        int[][] arrays = new int[NUM_ARRAYS][ARRAY_SIZE];
        // Create a array to store 5 rows of 10 numbers each

        // Generate 5 arrays of random numbers
        for (int i = 0; i < NUM_ARRAYS; i++) { // Repeat for each row
            arrays[i] = generateRandomArray();
            // Fill each row with random numbers
        }

        System.out.println("\n Sorted Arrays with Averages ");
        // Print a title for sorted arrays with averages

        // Sort and calculate average for each array
        for (int i = 0; i < NUM_ARRAYS; i++) { // Loop through each array row
            sortAndAverage(arrays[i]); // Call the sort and average method
        }
    }
} // End of the class
