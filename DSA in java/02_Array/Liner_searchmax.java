//FIND the maximum vaiue out of all the element in the array:

/*
public class Liner_searchmax{
    public static void main(String[] args) {
     int[] arr={-32,-45,-84,-2,-40};
     int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i])
            max=arr[i];
        }
        System.out.println("maximum element of array=" + max);
    }
}
*/




       // find second largest element in array:


/*
import java.util.Scanner;
    public class Liner_searchmax{
    public static void main(String[] arg){
        System.out.println("Enter the length of array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element of array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
         if(max<arr[i])
         max=arr[i];
        }
        int smax=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
         if(smax<arr[i] && arr[i]!=max)
         smax=arr[i];   
        }
        
        System.out.println("maximum element: "+ max);
        System.out.println("Second maximum element: "+ smax);
    }
}
*/



    //count the number of element in a given array greatr than a given number x :

import java.util.Scanner;
public class Liner_searchmax{
    public static void main(String[] arg){
        System.out.print("enter the length of array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        
        System.out.print("Enter the element of array : ");
        for (int i= 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.print("enter the element that you want to print number which is greater than it : ");
        int x = sc.nextInt();
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>x)
            count++;
        }
        System.out.println(count);
    }
}