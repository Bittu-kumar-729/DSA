

// wap to check the array of element is sorted or not in ascending order:


/*
import java.util.Scanner;
public class check_sortedArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean sorted=true;
        System.out.print("enter the length of array :");
        int n=sc.nextInt();
        System.out.println("enter the element of array :");
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                sorted=false;
            }
            
        }
        if(sorted)
        System.out.println("the array is sorted"); 
        else
            System.out.println("array is not sorted");  
    }
}
*/






//check using function:


import java.util.Scanner;
public class check_sortedArray{
    public static boolean check(int arr[]){
        boolean issorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                issorted=false;
            }
        }
        return issorted;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //boolean sorted=true;
        System.out.print("enter the length of array :");
        int n=sc.nextInt();
        System.out.println("enter the element of array :");
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        boolean sorted=check(arr);
        if(sorted){
            System.out.println("array is sorted");
        }
        else 
            System.out.println("Array is not sorted");
        
    }
}