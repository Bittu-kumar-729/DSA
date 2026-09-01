
// Q36. Write a Java program to find all the distinct triplets such that the sum of all the three elements [x, y, z (x ≤ y ≤ z)] equal to a specified number.
//      Sample array: [1, -2, 0, 5, -1, -4]
//      Target value: 2. 

/*

------------------------------------using for loop(nested):

import java.util.Arrays;
import java.util.Scanner;
public class Q36{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value : ");
        int target = sc.nextInt();

        Arrays.sort(arr);

        System.out.print("Sorted array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        boolean found = false;

        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i] + arr[j] +arr[k] == target){
                        System.out.println("triplets are ( whose sum is equal to target value ) : " + arr[i] + " " + arr[j] + " " + arr[k]);
                        found = true;
                    }
                }
            }
        }
        if(!found){
            System.out.println("No such trpletes are exits.");
        }
    }
}

*/







// -------------------------------------using two pointer :

import java.util.Arrays;
import java.util.Scanner;
public class Q36{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value : ");
        int target = sc.nextInt();

        Arrays.sort(arr);

        System.out.print("Sorted array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        boolean found = false;

        for(int i=0;i<n-2;i++){

            int left = i+1;
            int right = n-1;

            while(left < right ){
                int sum = arr[i] + arr[left] + arr[right];

                if ( sum == target){
                    System.out.println("triplets are ( whose sum is equal to target value ) : " + arr[i] + " " + arr[left] + " " + arr[right]);
                    found = true;
                    left++;
                    right--;
                }
                else if(sum < target){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        if(!found){
            System.out.println("NO such triplete are exist.");
        }

    }
}










/*

=========================remember it (for 2nd prt solution)=====================
🧠 Core Concept (Remember This)
Sort the array
Fix one element (i)
Use two pointers (left, right)
Adjust pointers based on sum

*/