

// Q2. Write a Java program to sum values of an array

// take given input

/*
public class Q02{
    public static void main(String[] args) {
        int[] arr={23,12,45,56,14};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("sum of all element of the given array is : " + sum);
    }
}
*/






// take user input:

import java.util.Scanner;
public class Q02{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of array :");
        int n = sc.nextInt();
        int[] arr = new int[n];      // This statement is used to declare and create an integer array in Java.

        for(int i=0;i<n;i++){
            System.out.print( (i+1)+ " Element : ");
            arr[i] = sc.nextInt();
            
        }

        int sum = 0;
        for(int i=0;i<n;i++){
            sum =sum+arr[i];
        }

        System.out.println("sum of all element of array : "+ sum);
    }
}