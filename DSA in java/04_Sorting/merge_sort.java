import java.util.Scanner;
public class merge_sort{
    public static void conquer(int arr[], int str, int mid, int end){
         
    }
    public static void divide(int arr[],int str,int end){
        if(str>=end){
            return;
        }
        mid=str + (end-str)/2;
        divide(arr,str,mid);
        divide(arr, mid+1, end);
        conquer(arr, str, mid, end);
    }
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        
        
        System.out.print("enter the length of array");
        int n=sc.nextInt();
        System.out.println("enter the element of array");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            
            System.out.print("index"+i+" = ");
            arr[n]=sc.nextInt();
        }
    }
}