
// Q1. Write a Java program to sort a numeric array and a string array.
import java.util.Arrays;

public class Q01 {
    public static void main(String[] args) {

        // Numeric array
        int[] numbers = {45, 12, 78, 34, 23};

        // String array
        String[] names = {"Banana", "Apple", "Mango", "Orange"};

        // Before sorting
        System.out.println("Numeric array before sorting:");
        System.out.println(Arrays.toString(numbers));

        System.out.println("\nString array before sorting:");
        System.out.println(Arrays.toString(names));

        // Sorting arrays
        Arrays.sort(numbers);
        Arrays.sort(names);

        // After sorting
        System.out.println("\nNumeric array after sorting:");
        System.out.println(Arrays.toString(numbers));

        System.out.println("\nString array after sorting:");
        System.out.println(Arrays.toString(names));
    }
}
