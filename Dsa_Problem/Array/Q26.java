
// Q26. Write a Java program to move all 0's to the end of an array. Maintain the relative order of the other (non-zero) array elements.

import java.util.Scanner;
public class Q26{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n= sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }
        
        int index = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }

        // fill remaing index with 0:
        while(index<arr.length){
            arr[index]=0;
            index++;
        }

        System.out.print("Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }
    }
}














/*

===============================my mistake(intially)==============================

❌ What is wrong in your current logic?
Your loop:
for(int i = 0; i < arr.length - 1; i++){
    if(arr[i] == 0){
        arr[i] = arr[i+1];
        arr[i+1] = 0;
    }
}

❌ Problem:

This only swaps adjacent elements once

It does not push all zeros to the end

It fails when multiple zeros exist


--------------------------------logic--------------
✅ CORRECT LOGICAL CONCEPT (REMEMBER THIS)
🔑 Golden Logic:
First place all non-zero elements in order, then fill remaining positions with 0
This guarantees:
Relative order preserved ✔
All zeros at end ✔
Single traversal ✔

🧠 MEMORY TRICK (VERY IMPORTANT)
Think like this:
Imagine removing all 0s
Shift all non-zero numbers left
Count how many positions are empty
Fill them with 0

*/