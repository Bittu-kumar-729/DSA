
// Q24. Write a Java program to find a missing number in an array.

import java.util.Scanner;
public class Q24{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of Array : ");
        int n = sc.nextInt();

        // find sum of n number : 
        int total = n*(n+1)/2;

        int[] arr = new int[n-1];

        for(int i=0;i<n-1;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        // find sum of array:
        int sum = 0;
        for(int i=0;i<n-1;i++){
            sum=sum+arr[i];
        }

        // Displays the array elements using enhanced for loop. 
        System.out.print("Array : ");
        for(int x : arr){
            System.out.print(x + " ");
        }

        System.out.println();

        System.out.println("Missing element : " + (total-sum));

    }
}