
// binary search:

import java.util.Scanner;

public  class binarysearch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the length of array:");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the element of array :");
        for(int i=0;i<arr.length;i++){
            System.out.print("index "+i+" = ");
            arr[i]=sc.nextInt();
        }
        System.out.println("enter your target_element");
        int target_element=sc.nextInt();
        int start=0;
        int end=n-1;
        while(start<=end){
        int mid=start+(end-start)/2;
            if(arr[mid]==target_element){
                System.out.println("target element found at :"+mid);
                break;
            }
            if(target_element<arr[mid]){
                end=mid-1;
            }
            if(target_element>arr[mid]){
            //else
                start=mid+1;
            }
        }
    }
}

