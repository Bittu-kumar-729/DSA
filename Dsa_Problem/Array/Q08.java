

// Q8.Write a Java program to copy an array by iterating the array

import java.util.Scanner;
public class Q08{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("enter the length of array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) +" element : ");
            arr[i] = sc.nextInt();
        }

        int[] newArray = new int[n];
        int index=0;
        for(int i=0;i<arr.length;i++){
            newArray[index] = arr[i];
            index++;
        }
        System.out.print("intial Array :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
        System.out.print("After copy a new array : ");
        for(int i=0;i<newArray.length;i++){
            System.out.print(newArray[i]+"  ");
        }
    }
}