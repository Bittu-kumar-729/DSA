
//Q20. Write a Java program to convert an array to an ArrayList.

/*
import java.util.ArrayList;
import java.util.Arrays;

public class Q20 {
    public static void main(String[] args) {

        // Declare and initialize an array
        String[] arr = {"Apple", "Banana", "Mango", "Orange"};

        // Convert array to ArrayList
        ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));

        // Display ArrayList
        System.out.println("ArrayList elements:");
        for (String item : list) {
            System.out.println(item);
        }
    }
}
*/



//  take input from user: 

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read size of array
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        // Declare array
        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Convert array to ArrayList
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(Arrays.stream(arr).boxed().toArray(Integer[]::new)));
        

        // Display ArrayList
        System.out.println("ArrayList elements:");
        for (int x : list) {
            System.out.print(x + " ");
        }

        sc.close();
    }
}













/*
======================================Remember it==============================
An array is a fixed-size data structure, while an ArrayList is dynamic.

The Arrays.asList() method converts the array into a list.

This list is then passed to the ArrayList constructor to create a modifiable ArrayList.

ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));

Converts the array into an ArrayList:

Arrays.asList(arr) → converts array into a List

new ArrayList<>(...) → creates a resizable ArrayList

String specifies the type of elements stored.






---------------explanation of user input code-------------

rrays.stream(arr)

Converts the primitive int[] array into a stream.

.boxed()

Converts primitive int values into Integer objects.

Needed because ArrayList works with objects, not primitives.

.toArray(Integer[]::new)

Converts the stream into an Integer[] array.

Arrays.asList(...)

Converts the Integer[] array into a List.

new ArrayList<>(...)

Creates a modifiable ArrayList from the list.


*/