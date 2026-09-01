


// Q30. Write a Java program to check if an array of integers is without 0 and -1.

import java.util.Scanner;
public class Q30{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        boolean found0 = false;
        boolean found_minus1 = false;

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            if(arr[i] == 0 ){
                found0 = true;
            }
            if(arr[i] == -1){
                found_minus1 = true;
            }
        }

        if(found0 || found_minus1){
            System.out.println("array of integers is with 0 and -1.");
        }
        else{
            System.out.println("array of integers is without 0 and -1.");
        }


    }
}