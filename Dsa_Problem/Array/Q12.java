
// Q12. Write a Java program to find duplicate values in an array of integer values.

import java.util.Scanner;
public class Q12{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("enter length of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        boolean found=false;
        System.out.print("Duplicate elements are:");
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.print(arr[j] + "  ");
                    found=true;
                }
            }
        }
        if (!found){
            System.out.println("Duplicate element are not found.");
        }
    }
}