
import java.util.*;
public class Q03_CheckArraySort{

    public static boolean  Check(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " element : " );
            arr[i]= sc.nextInt();
        }

        
        if(Check(arr)) {
            System.out.print("Array is sorted.");
        }
        else{
            System.out.println("Array is not sorted.");
        }
    }
}