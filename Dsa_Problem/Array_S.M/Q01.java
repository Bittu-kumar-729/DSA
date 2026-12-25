


/*
Given an array of integers arr[], the task is to find the maximum and minimum elements in the array using the minimum number of comparisons.

Examples:

Input: arr[] = [3, 5, 4, 1, 9]
Output: [1, 9]
Explanation: The minimum element is 1, and the maximum element is 9.

Input: arr[] = [22, 14, 8, 17, 35, 3]
Output: [3, 35] 
Explanation: The minimum element is 3, and the maximum element is 35.
*/
/*
import java.util.Scanner;
public class Q01{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter  the length of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter " + (i+1) + " element of array: ");
            arr[i] = sc.nextInt();
        }
        int min = arr[0];
        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(max<arr[i]){
                max = arr[i]; 
            }
        }
        //System.out.print("Largest element : " + max);

        for(int i=0;i<n-1;i++){
            if(min>arr[i+1]){
                min = arr[i+1]; 
            }
        }
        //System.out.print("Minimum element : " + min);

        System.out.println(" [ " + min + " , " + max + " ] ");
    }
}


*/


import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + (i + 1) + " element of array: ");
            arr[i] = sc.nextInt();
        }

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("[ " + min + " , " + max + " ]");
    }
}