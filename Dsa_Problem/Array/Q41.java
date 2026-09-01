
// Q41. Write a Java program to find the smallest and second smallest elements of a given array. 


import java.util.Scanner;
public class Q41{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of Array : ");
        int  n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " ELement : ");
            arr[i] = sc.nextInt();
        }

        if(n<2){
            System.out.println("second smallest element does not exist");
            return;
        }

        int min = arr[0];
        int secondMin = Integer.MAX_VALUE;

        for(int i=1;i<n;i++){
            if(arr[i]<min){
                secondMin=min;
                min=arr[i];
            }
            else if(arr[i] > min && arr[i] < secondMin){
                secondMin = arr[i];
            }
        }

        System.out.print("Array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        System.out.println("Smallest element of array is : " + min);
        System.out.println("Second Smallest element of array is : " + secondMin);
    }
}

