
// Q13. Write a Java program to find duplicate values in an array of string values.

import java.util.Scanner;
public class Q13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.print("enter the length of array : ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        boolean found = false;

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " string :  ");
            arr[i] = sc.next();
        }    
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(arr[i].equals(arr[j])){
                    System.out.println("duplicate string found : " + arr[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("Duplicate element are not found !");
        }
    }
}













/*
=============================Remmenber it=================================
Comparison of strings must be done using .equals(), not ==, 
because == compares references, 
while .equals() compares content.
*/