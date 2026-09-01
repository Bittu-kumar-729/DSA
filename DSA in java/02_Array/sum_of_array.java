
// find sum of araay taking input from user:

import java.util.Scanner;
public class sum_of_array{
    public static void main(String[] arg){
        System.out.println("enter the length of array :");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int sum = 0;
        System.out.println("Enter the element of array : ");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            
            sum=sum+arr[i];
        }
        System.out.println("sum of array = "+sum);
        }
    }
