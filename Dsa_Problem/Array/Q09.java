
// Q9. Write a Java program to insert an element (specific position) into an array.

import java.util.Scanner;
public class Q09{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);  
    
        System.out.print("enter the length of array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("enter the element that you want to insert : ");
        int element = sc.nextInt();
        System.out.print("enter index number where you want to insert  :");
        int j = sc.nextInt();

        if(j<0||j>n){
            System.out.println("invalid index position ! ");
            return;
        }

        int[] newArr = new int[n+1];
        /*
        for(int i=0;i<j;i++){
            newArr[i] = arr[i];
        }
        */

        // here we use above for loop for copy array but it is better and shorter so we use it
        System.arraycopy(arr, 0, newArr, 0, j);

        // adding new number
        newArr[j]=element;
        
        for(int i=j+1;i<n+1;i++){
            newArr[i]=arr[i-1];
        }
        System.out.print("before inserion Array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +"  ");
        }
        System.out.println();
        System.out.print("after inserion Array is : ");
        for(int i=0;i<n+1;i++){
            System.out.print(newArr[i] + "  ");
        }

    }
}










/*
-----------------------1st time error--------------------
❌ Problem in Your Code

This part is wrong:

for(int i=j+1;i<n+1;i++){
    newArr[j+1]=arr[j];
}

Why?

You are always assigning to newArr[j+1], not newArr[i]

You are always copying arr[j], not arr[i-1]

So only one element is copied repeatedly, instead of shifting all remaining elements
*/