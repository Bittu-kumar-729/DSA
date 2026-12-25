
// Q7. Write a Java program to remove a specific element from an array.

import java.util.Scanner;
public class Q07{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) +" element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("enter the element that you want to remove : ");
        int target = sc.nextInt();

        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=target){
                count++;
            }
        }
        if(count==n){
            System.out.println("element not found in array that you want to remove ");
            return;
        }

        int[] newArray = new int[count];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=target){
                newArray[index] = arr[i];
                index++;
            }
        }
        System.out.print("before removing the element of array is : ");
            for(int i=0;i<n;i++){
                System.out.print(arr[i] + "  ");
            }
        
        System.out.println();
        System.out.print("After removing the element the array is : ");
        for(int i=0;i<newArray.length;i++){
            System.out.print(newArray[i] +"  ");
        }
        
    }
}