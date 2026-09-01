
//wap to push all zero element at end in an array: 

import java.util.Scanner;

public class pushAray {
    public static void push(int arr[]) {
        int n = arr.length;
        int count = 0;

        // Move all non-zero elements to front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }

        // Fill remaining positions with 0
        while (count < n) {
            arr[count] = 0;
            count++;
        }

        // Print the updated array
        System.out.print("New Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("index " + i + " = ");
            arr[i] = sc.nextInt();
        }

        push(arr); // call method
    }
}
