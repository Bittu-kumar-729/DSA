
import java.util.Scanner;

/*
Given an array arr, use bubble sort to sort arr[] in increasing order.

Input: arr[] = [10, 9, 8, 7, 6, 5, 4, 3, 2, 1]
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

Input: arr[] = [38, 31, 20, 14, 30]
Output: [14, 20, 30, 31, 38]
*/


public class Q01{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of array  : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the element of array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        } 
   }
}