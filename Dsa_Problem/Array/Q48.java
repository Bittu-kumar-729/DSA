
//Q48. Write a Java program to arrange the elements of an array of integers so that all negative integers appear before all positive integers.  


import java.util.Scanner;
public class Q48{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();


        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) +" Element : ");
            arr[i] = sc.nextInt();
        }

        int left = 0;
        int right = n-1;

        while(left < right){

            while(left < n && arr[left] <0){
                left++;
            }

            while(right >= 0 && arr[right] >= 0){
                right--;
            }

            if(left < right){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
            }
        }

         System.out.println("Array after arranging negatives first:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}