// find an element in an array using linear search

/*
import java.util.Scanner;

public class linearsearch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.print("enter the length of array :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the element of array :");
        for(int i=0;i<arr.length;i++){
            System.out.print("index " + i +" = ");
            arr[i] = sc.nextInt();
        }
        System.out.print("enter your target element:");
        int target_element=sc.nextInt();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target_element){
                System.out.println("target element at index: "+i);
            }
        }
    }
}
*/




//2nd method: using function 

import java.util.Scanner;

public class linearsearch{
    public static void search(int arr[]) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your target element:");
        int target_element=sc.nextInt();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target_element){
                System.out.println("target element at index: "+i);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.print("enter the length of array :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the element of array :");
        for(int i=0;i<arr.length;i++){
            System.out.print("index " + i +" = ");
            arr[i] = sc.nextInt();
        }
        search(arr);
    }
    
}

