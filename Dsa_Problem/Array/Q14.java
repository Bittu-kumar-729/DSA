
// Q14. Write a Java program to find common elements between two arrays (integer values).

import java.util.Scanner;
public class Q14{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of array 1 : ");
        int n1 = sc.nextInt();
        System.out.print("Enter the length of array 2 : ");
        int n2 = sc.nextInt();

        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        boolean found = false;

        for(int i=0;i<n1;i++){
            System.out.print((i+1) + " Element of 1st array : ");
            arr1[i] = sc.nextInt();
        }

        for(int i=0;i<n2;i++){
            System.out.print((i+1) +" Element of 2nd array : ");
            arr2[i] = sc.nextInt();
        }

        System.out.println("Common element are : ");
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                if(arr1[i]==arr2[j]){
                    System.out.print( arr1[i] + "  ");
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("Common element are not found ");
        }
    }
}