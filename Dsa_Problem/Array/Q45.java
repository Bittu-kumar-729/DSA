
// Q45.. Write a Java program to cyclically rotate a given array clockwise by one. 


import java.util.Scanner;
public class Q45{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n= sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        int last = arr[n-1];

        for(int i=n-1;i>0;i--){
            arr[i] = arr[i-1];
        }
        arr[0] = last;

        System.out.print("After cyclic rotation by one array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}












/*
===================================Remember it==================================
✅ Correct Logic (Clockwise Rotation)

Store last element → arr[n-1]
Shift elements right (from n-1 to 1)
For clockwise rotation, elements must be shifted from right to left (end → start)
You should loop from n-1 down to 1, not from 1 to n-1
Put stored element at index 0

*/