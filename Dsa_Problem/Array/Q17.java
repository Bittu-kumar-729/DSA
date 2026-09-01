
// Q17. Write a Java program to find the second largest element in an array.

import java.util.Scanner;
public class Q17{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i]=sc.nextInt();
        }

        int max=arr[0];
        int secondMax = arr[0];


        for(int i = 1;i < n ; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            }
            else if(arr[i] < max && arr[i] > secondMax){
                secondMax=arr[i];
            }
        }
        System.out.print("Array :  ");
        for(int i=0;i<n;i++){
            System.out.print( arr[i] + "  ");
        }
        System.out.println();

        System.out.println("maximum element of array is : "+max);
        System.out.println("Second maximum element of array is : " + secondMax);
                
    }
}














/*
==================================logic explanation=============================

for(int i = 1;i < n ; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            }
            else if(arr[i] < max && arr[i] > secondMax){
                secondMax=arr[i];
            }
        }

🔹 Logic Explanation

Two variables are used:

max → stores the largest element found so far.

secondMax → stores the second largest element found so far.

Initially, max is assigned the first element of the array, and secondMax is set to the smallest possible integer value.

The array is traversed starting from the second element:

If the current element is greater than max, then:

The old value of max becomes the second largest.

The current element becomes the new largest.

Else if the current element is less than max but greater than secondMax, then:

The current element is assigned as the new second largest.

This ensures that at every step, the program correctly maintains the largest and second largest elements.

After the traversal completes, secondMax holds the second largest element of the array.

*/