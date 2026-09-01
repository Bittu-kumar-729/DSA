
// Q10.Write a Java program to find the maximum and minimum value of an array.

import java.util.Scanner;
public class Q10{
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
    }
}














/*
====================================1st time error==============================
❌ Problem in Your Code
int max = 0;
int min = 0;

Why this is wrong?

If all elements are negative, max will incorrectly remain 0

min will also be incorrect because it starts from 0

Example array: [-5, -2, -8]

Your output → max = 0 ❌, min = -8 ✔️ (partially correct by chance)

✅ Correct Approach

Initialize both max and min with the first element of the array:

int max = arr[0];
int min = arr[0];


This works for:

Positive numbers

Negative numbers

Mixed values
*/