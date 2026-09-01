
// Q29. Write a Java program to compute the average value of an array of integers except the largest and smallest values

import java.util.Scanner;
public class Q29{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length ofArray : ");
        int n= sc.nextInt();

        if(n<3){
            System.out.println("Array must contain at least three element. ");
            return;
        }

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.println();

        int max =arr[0];
        int min = arr[0];
        float sum=0;

        for(int i=1;i<n;i++){
            if(arr[i] < min){
                min = arr[i];
            }
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("maximun element : " + max);
        System.out.println("minimum element : " + min);

        for(int i=0;i<n;i++){
            sum = sum + arr[i];
        }
        float average = (sum-max-min)/(n-2);
        System.out.println("Average of given array  : " + average);
    }
}