// wap to find second largest element of array:

import java.util.Scanner;
public class second_largeElement{
    public static int large(int arr[]){
      int large=Integer.MIN_VALUE;
      int second=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++){

         if(arr[i]>large)
         large=arr[i];
         else 
            if(arr[i]>second && arr[i]!=large){
            second=arr[i];
          }
       }
       return second;
    }
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       //int large=sc.nextInt();
       System.out.println("enter the length of array");
       int n=sc.nextInt();
       System.out.println("enter the element of array");
       int[] arr=new int[n];
       for(int i=0;i<n;i++){
        System.out.print("index "+ i+ " = ");
        arr[i]=sc.nextInt();
       }
       int secondlarge_element=large(arr);
       System.out.println("second largest element is :" + secondlarge_element);
   }
}