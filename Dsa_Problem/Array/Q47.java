
// Q47. Write a Java program to find the rotation count in a given rotated sorted array of integers.  
// 


import java.util.Scanner;
public class Q47{
    static int FindrotationCount(int[] arr ,int  n){
    
        for(int i=0;i<n-1;i++){
            if(arr[i] > arr[i+1]){
                return i+1; // rotation count 
            }
        }
        return 0;// when array not rotated:
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of ArraY : ");
        int n= sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the element of rotated and sorted Array : ");
        for(int i=0 ;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        int rotationcount = FindrotationCount(arr , n);
        System.out.println("Rotation count is : " + rotationcount );

        
    }
}