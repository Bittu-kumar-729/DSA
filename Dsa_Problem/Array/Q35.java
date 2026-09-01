
// Q35. Write a Java program to find the sum of the two elements of a given array equal to a given integer.
//      Sample array: [1,2,4,5,6]
//      Target value: 6. 


import java.util.Scanner;
public class Q35{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("enter the length of Array : ");
            int n=sc.nextInt();
            
            int[] arr = new int[n];
            boolean found = false;
            
            for(int i =0;i<n;i++){
                System.out.print((i+1) +" Element : ");
                arr[i] = sc.nextInt();
            }

            System.out.println("Enter the target element :");
            int target = sc.nextInt();

            for(int i=0;i<n;i++){
                for(int j=(i+1);j<n;j++){
                    if(arr[i]  +arr[j] == target){
                        found = true;
                        System.out.println("those two elements whose sum is " + target + " : " + arr[i] + " , " + arr[j]);
                    }
                }
            }

            if(!found){
                System.out.println("no such element exist whose sum is equal to " +target );
            }
        }
    }
}