
// q31. Write a Java program to check if the sum of all the 10's in the array is exactly 30. Return false if the condition does not satisfy, otherwise true.

import java.util.Scanner;
public class Q31{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of Array : ");
        int   n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            System.out.print((i+1) +" Element : ");
            arr[i] = sc.nextInt();   
        }

        int sum = 0;

        for(int i=0; i<n ;i++){
            if(arr[i] == 10){
                sum = sum +arr[i];
            }
        }

        if(sum == 30){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}


















/*
=================================use directly===================================
        for (int i = 0; i < length; i++) {
            System.out.print((i + 1) + " Element: ");
            int num = sc.nextInt();
            if (num == 10) sum += 10;
        }
        
*/