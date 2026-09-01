import java.util.Scanner;
public class insertion_sort{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the length of array");       
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the element of array");
        
        for(int i=0;i<n;i++){
            
            System.out.print("index "+ i +" = ");
            arr[i]=sc.nextInt();
        }
        for (int i = 1; i < arr.length; i++) {
            int key=arr[i];
            int j=i-1;
            while(j>=0&& key < arr[j]){
             arr[j+1] = arr[j];
             j--;
            }
              arr[j+1]=key; 
            
         
        }
        System.out.println("sorted array");
        for(int i=0;i<n;i++){
         System.out.println(arr[i]);
        }
    }
}          














/*

import java.util.Scanner;

public class insertion_sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Index " + i + " = ");
            arr[i] = sc.nextInt();
        }

        // Insertion Sort
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Correct braces for while loop
            while (j >= 0 && key < arr[j]) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        // Print sorted array
        System.out.println("Sorted array:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}*/