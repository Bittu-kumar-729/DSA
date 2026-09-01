
// Q11. Write a Java program to reverse an array of integer values.

import java.util.Scanner;
public class Q11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   

        System.out.print("enter the length of array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }
        int[] newArr = new int[n];

        // copy array element:
        for(int i=0;i<n;i++){
            newArr[i]=arr[n-i-1];
        }
        
        System.out.print("original Array :");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        System.out.print("reverse  Array : ");
        for(int i=0;i<n;i++){
            System.out.print(newArr[i] + "  ");
        }
    }
}