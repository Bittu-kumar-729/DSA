
// Q38. Write a Java program to get the majority element from an array of integers containing duplicates.  
//       Majority element: A majority element is an element that appears more than n/2 times where n is the array size.


import java.util.Arrays;
import java.util.Scanner;
public class Q38{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        boolean found = false;

        int count = 1;
        for(int i=0;i<n-1;i++){
            if(arr[i] == arr[i+1]){
                count++;
            }
            else{
                count =1;
            }
            if(count>(n/2)){
                System.out.println(" Majority element : " + arr[i]);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("NO majority element found");
        } 
    }
}