


// Q27. Write a Java program to find the number of even and odd integers in a given array of integers.

import java.util.Scanner;
public class Q27{
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) +" Element :");
            arr[i] = sc.nextInt();
        }

        int evenCount = 0;
        int oddCount = 0;
        for(int i =0;i<n;i++){
            if( arr[i]%2 == 0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }

        System.out.println("Number of even integer in array : " +evenCount);
        System.out.println("Number of even integer in array : " +oddCount);
    }
}








/*
=================================my mistake=================================
❌ Mistake in Your Code
Your condition:
if (arr[i] / 2 == 0)

❌ Why this is wrong?
/ is division, not a test for even/odd
arr[i] / 2 == 0 is true only when arr[i] is 0 or 1
It does not check evenness
-----------------------
Meaning of % in Java
% is called the Modulus (Remainder) Operator
It gives the remainder left after dividing one number by another.
Syntax:a % b
Means:
“What is the remainder when a is divided by b?”

*/