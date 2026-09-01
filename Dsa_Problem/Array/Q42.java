


// Q42. Write a Java program to separate 0s and 1s in an array of 0s and 1s into left and right sides.  

import java.util.Scanner;
public class Q42{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] newarr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        int count0 = 0;
        for(int i=0;i<n;i++){
            if(arr[i] == 0){
                count0++;
            }
        }

        for(int i=0;i<n;i++){
            if(i<count0){
                newarr[i] = 0;
            }
            else{
                newarr[i] = 1;
            }
        }

        System.out.print("After arranging 0's and 1's Array is : ");
        for(int i=0;i<n;i++){
            System.out.print( newarr[i] + " ");
        }
    }
}