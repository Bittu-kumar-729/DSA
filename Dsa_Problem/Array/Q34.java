// Q34. Write a Java program to find the length of the longest consecutive elements sequence from an unsorted array of integers.
//      Sample array: [49, 1, 3, 200, 2, 4, 70, 5]
//      The longest consecutive elements sequence is [1, 2, 3, 4, 5], therefore the program will return its length 5. 

import java.util.Arrays;
import java.util.Scanner;
public class Q34{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n= sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.print("Sorted array : ");
        for(int i=0;i<n;i++){
            System.out.print( arr[i] + "  ");
        }

        System.out.println();

        int count = 1;
        int maxlength = 1;

        for(int i=0;i<n-1;i++){
            if(arr[i] == arr[i+1]){
                continue;
            }
            else if( (arr[i] + 1) == arr[i+1] ){
                count++;
            }
            else{
                count = 1;
            }

            maxlength = Math.max(maxlength, count);
            // if(count <  maxlength){
            //     count = maxlength;
            // }
        }
        System.out.println("Longest length of consecutive array : " + maxlength);
    }
}






















/*
===================================Remember it==================================
Sort array
↓
Traverse
↓
If duplicate → skip
If consecutive → count++
Else → count = 1
↓
Track maxLength


*/