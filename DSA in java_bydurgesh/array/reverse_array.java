
//wap to reverse an array:

/*
public class q2{
    public static void main(String[] args) {
        int arr[]={23,45,34,97,12,43,20};
        int n=arr.length;
        for(int i=0;i<n/2;i++){
           // arr[i]=arr[arr.length-i];
            int temp=arr[i];
            arr[i]=arr[n-i-1];
            arr[n-i-1]=temp;
             
        
            
        }
        System.out.print("[");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
            System.out.print(" ");
        }
        System.out.print("]");
    }
}
*/






//2nd method print using function:

import java.util.Scanner;
public class reverse_array{
    public static void reverseArray(int arr[]){
        for (int i=0; i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-i-1];
            arr[arr.length-i-1]=temp;
        }
        
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        
        System.out.print("Enter the length of array");
        int n=sc.nextInt();
        System.out.println("Enter the element of array");
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        reverseArray(arr);
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
            System.out.print(" ");
        }
        System.out.print("]");
    }
}