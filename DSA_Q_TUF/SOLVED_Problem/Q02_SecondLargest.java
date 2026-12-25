
import java.util.*;
public class Q02_SecondLargest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.print("Enter the length of array : ");
        int n=sc.nextInt();

        int[] arr= new int[n];

        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " element : " );
            arr[i]= sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int SecMax =Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(arr[i]>max){
                SecMax = max;
                max = arr[i];
            }
            else{
                if(arr[i] >SecMax && arr[i] != max){
                    SecMax = arr[i];
                }
            }
        }


        System.out.print("Second lsrgest element : " + SecMax);
    }
}



/*

Time Complexity: O(n)
Space Complexity: O(1)

*/