
import java.util.Scanner;

public class Q05_LeftRotateArray_By_1{

    public static void  rotate(int[] arr){

        if(arr.length<=1){
            return;
        }
        int temp = arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter the length of array : ");
       int n = sc.nextInt();

       int[] arr = new int[n];

       System.out.print("Enter the element of array :");
       for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
       }

       System.out.print("Intially array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        rotate(arr);
        System.out.println("");
        System.out.print("After one rotation array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }
    }
}