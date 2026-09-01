
// Q22. Write a Java program to find all pairs of elements in an array whose sum is equal to a specified number.

import java.util.Scanner;
public class Q22{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("enter the length of Array : ");
            int n=sc.nextInt();
            
            int[] arr = new int[n];
            boolean found = false;
            
            for(int i =0;i<n;i++){
                System.out.print((i+1) +" Element : ");
                arr[i] = sc.nextInt();
            }
            
            System.out.print("enter the sum : ");
            int sum = sc.nextInt();
            
            for(int i =0;i<arr.length;i++){
                for(int j = i+1;j<arr.length;j++){
                    if(arr[i] + arr[j] == sum){
                        System.out.println("Pair with given sum : " + arr[i] + " , " + arr[j]);
                        found = true;
                    }
                }
            }
            if(!found){
                System.out.println("No pair found with the giiven sum.");
            }
        }
    }
}