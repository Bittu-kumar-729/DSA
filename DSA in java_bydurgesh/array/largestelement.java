
    //find the largest element in an array:
/*
public class q1{
    public static void main(String[] args) {
        int i;
        int[] arr={23,142,45,17,65,144};
        int largestElement=arr[0];
        for(i=0;i<arr.length;i++){
            if(largestElement < arr[i]){
                largestElement=arr[i];
            }
             
        }           
        System.out.println("largest element of array :"+ largestElement);
            
           
    }
}
*/



//2nd method:
/*
public class q1{
    //find largest element: using function;
    public static int findlargestElement(int arr[]){
        
        int largestElement=arr[0];
        for(int i=0;i<arr.length;i++){
            if(largestElement<arr[i]){
                largestElement=arr[i];
            }
        }
        return largestElement;
    }
    public static void main(String[] args) {
            int arr[] ={43,166,12,23,78,97};        
        int largestValue=findlargestElement(arr);
        System.out.println("largest element of array is : "+largestValue);
    }
}
*/






//3rd method (take input from user):


import java.util.Scanner;
public class largestelement{
    public static int findlargestElement(int arr[]){
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(largest<arr[i]){
                largest=arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter thr length of array : ");
        int n = sc.nextInt();
        System.out.println("enter the element of array : ");
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("index"+i+" = ");
            arr[i]=sc.nextInt();
        }
        int largestElement=findlargestElement(arr);
        System.out.print("largest of array is : " + largestElement);
    }
}