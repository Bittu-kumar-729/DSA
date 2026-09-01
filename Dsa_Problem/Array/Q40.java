
// Q40  .Write a Java program to find the two elements in a given array of positive and negative numbers
//       such that their sum is close to zero.  

import java.util.Arrays;
import java.util.Scanner;
public class Q40{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        // print sorted array :
        System.out.print("Array : ");
        Arrays.sort(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int left = 0;
        int right = n-1;
        int minSum = Integer.MAX_VALUE;
        int x=0 ,y=0;

        while(left < right){
            int sum = arr[left] + arr[right];

            if(Math.abs(sum) < Math.abs(minSum)){
                minSum = sum;
                x=arr[left];
                y=arr[right];
            }
            else if(sum <0){
                left++;
            }
            else{
                right--;
            }
        }
        
        
        System.out.println("Pair closet to zero : " + x + " , " + y);
        
    }
}












/*
=======================================Logic====================================

💡Core Logic

Sort the array → simplifies comparison and allows two-pointer technique.
Two-pointer approach → one pointer at start (smallest), one at end (largest).
Compare sum with zero → move pointers to minimize abs(sum).
Keep track of minimum sum → update the pair whenever a better sum is found.
Time Complexity: O(n log n) for sorting + O(n) for two-pointer scan → O(n log n) overall.
Space Complexity: O(1), no extra array needed.
*/