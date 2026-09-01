
// Q23. Write a Java program to test two arrays' equality.

import java.util.Scanner;
public class Q23{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array 1 : ");
        int n1 = sc.nextInt();
        System.out.print("Enter the length of Array 2 : ");
        int n2 = sc.nextInt();

        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        boolean Equal = true;

        System.out.println("Enter element of Array 1 : ");
        for(int i=0;i<arr1.length;i++){
            System.out.print((i+1) + " Element : ");
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter element of Array 2 : ");
        for(int i=0;i<arr2.length;i++){
            System.out.print((i+1) + " Element : ");
            arr2[i] = sc.nextInt();
        }

        // print both array using Enhanced for loop:
        System.out.print("Array 1 : ");
        for(int x : arr1){
            System.out.print(x + "  ");
        }
        System.out.println();

        System.out.print("Array 2 : ");
        for(int x : arr2){
            System.out.print(x + "  ");
        }

        System.out.println();

        // checking:
        if(n1 != n2){
            System.out.println("both are are distinct.");
        }
        else{
            for(int i=0;i<n1;i++){
                if(arr1[i] != arr2[i]){
                    Equal = false;
                    break;
                }
            }
            if(Equal){
                System.out.println("Both array are equal.");
            }
            else{
                System.out.println("Both array are distinct.");
            }
        }
    }
}













/*
==================================Remember it===================================
🔍 Logic :

Check if lengths are equal
If not → arrays are distinct
If yes → compare elements one by one
If any mismatch → arrays are distinct
Else → arrays are equal

⭐ Key  Points to Remember
Array equality means:
Same length
Same elements
Same order
Use single loop, not nested loops
Use break, not return
Time Complexity: O(n)

*/