
import java.util.Scanner;

public class Reverse_array{

    static int arr[] ;

    public static void reverse(int left,int right){   //   we also use:--    public static void reverse( int arr  , int left , int right)
        if(left>=right){
            return;
        }
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        reverse(left+1, right-1);                                         //  reverse(arr , left+1 , right-1);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();
        
        arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter " + (i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Original Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        reverse(0,n-1);                                           //      reverse(arr , 0 , n-1);

        System.out.print("Reversed Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}