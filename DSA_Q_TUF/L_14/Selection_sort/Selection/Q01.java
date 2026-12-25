/*
Given an array arr, use selection sort to sort arr[] in increasing order.

Input: arr[] = [10, 9, 8, 7, 6, 5, 4, 3, 2, 1]
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

Input: arr[] = [38, 31, 20, 14, 30]
Output: [14, 20, 30, 31, 38]
*/


import java.util.*;
public class Q01{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the element of Arrray : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();    
        }

        System.out.print("UnSorted Array : ");
        for(int k=0;k<n;k++){
            System.out.print(arr[k] + " ");
        }

        System.out.println();
       int i,j;
        for( i=0;i<n-1;i++){
            int min = i;
            for(j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    int temp =arr[min];
                        arr[min] = arr[j];
                        arr[j] = temp;
               }
            }
        }  
        System.out.print("Sorted Array : ");
        for(int k=0;k<n;k++){
            System.out.print(arr[k] + " ");
        }  
    }
}