
// Q18.Write a Java program to find the second smallest element in an array.

import java.util.Scanner;
public class Q18{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of Array : ");
        int  n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " ELement : ");
            arr[i] = sc.nextInt();
        }

        if(n<2){
            System.out.println("second minimum element does not exist");
            return;
        }

        int min = arr[0];
        int secondMin = Integer.MAX_VALUE;

        for(int i=1;i<n;i++){
            if(arr[i]<min){
                secondMin=min;
                min=arr[i];
            }
            else if(arr[i] > min && arr[i] < secondMin){
                secondMin = arr[i];
            }
        }

        System.out.print("Array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        System.out.println("Minimum element of array is : " + min);
        System.out.println("Second minimum element of array is : " + secondMin);
    }
}













/*
===============================Reemember it========================

❌ The Main Problem (Important)
🔴 Initializing secondMin incorrectly

int min = arr[0];
int secondMin = arr[0];


This causes problems when:

The smallest element appears more than once
Or when all elements are equal

❌ Example where your code fails
Input: 5 5 3 4


Step-by-step:

min = 5, secondMin = 5

arr[i] = 3 → min = 3, secondMin = 5

arr[i] = 4 → 4 > 3 AND 4 < 5 → secondMin = 4 ✅ (OK)

But try:

Input: 2 2 2


Output:

min = 2
secondMin = 2   ❌ (second smallest does not exist)
*/