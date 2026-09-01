
// Q46. Write a Java program to check whether there is a pair with a specified sum in a given sorted and rotated array. 

import java.util.Scanner;
public class Q46{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of Array(sorted and rotated) : ");
        int n=sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.println((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter required sum : ");
        int sum = sc.nextInt();

    
        for(int i=0;i<n;i++){
            if(arr[i]>arr[i+1]){
                break;
            }
        }
        
        
    }
}