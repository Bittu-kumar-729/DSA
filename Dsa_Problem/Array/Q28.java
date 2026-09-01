
// Q28. Write a Java program to get the difference between the largest and smallest values in an array of integers. The array must have a length of at least 1.

import java.util.Scanner;
public class Q28{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        int min = arr[0];
        for(int i=1;i<n;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        for(int i=1;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }

        System.out.print("Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +"  ");
        }
        System.out.println();
        System.out.println("maximum element of array is : " + max);
        System.out.println("minimum element of array id : " + min);

        System.out.println("Differance between maximum and minimum integer is : " + (max-min));
    }
}