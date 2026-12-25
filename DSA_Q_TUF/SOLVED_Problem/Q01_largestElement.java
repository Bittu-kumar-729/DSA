
import java.util.*;

public class Q01_largestElement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr= new int[n];

        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }

        System.out.print("largest element of array is : " + max);
    }
}