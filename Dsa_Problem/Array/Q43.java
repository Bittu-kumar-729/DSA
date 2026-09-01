
// Q43. Write a Java program to find all combinations of four elements of an array whose sum is equal to a given value.  


/*
---------------------using four loop: 

import java.util.Scanner;
public class Q43{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value : ");
        int target = sc.nextInt();

        boolean found = false;

        for(int i=0;i<n-3;i++){
            for(int j=i+1;j<n-2;j++){
                for(int k=j+1;k<n-1;k++){
                    for(int x=k+1;x<n;x++){
                        if (arr[i] + arr[j] +arr[k] + arr[x] == target) {
                            System.out.println("Quadruplet : " + arr[i] +" , "+ arr[j]+ " , " + arr[k] + " , " + arr[x]);
                            found =true;
                        }
                    }
                }
            }
        }
        if(!found){
            System.out.println("No such quadruplet exists.");
        }
    }
}

*/


// ---------------using two loop and two pointer 

import java.util.Arrays;
import java.util.Scanner;
public class Q43{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value : ");
        int target = sc.nextInt();

        Arrays.sort(arr);
        boolean found = false;

        for(int i=0;i<n-3;i++){
            for(int j=i+1;j<n-2;j++){

                int left =j+1;
                int right = n-1;

                while(left<right){
                    int sum = arr[i] + arr[j] +arr[left] + arr[right] ;

                    if(sum == target){
                        System.out.println("Quadruplet : " + arr[i] + " , " + arr[j] + " , " +arr[left] + " , " + arr[right]);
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
        }
        if(!found){
            System.out.println("No such quadruplet exists.");
        }
    }
}













/*
=====================================Remember it================================
Step-by-Step 🧠Logic:

Sort the array
Sorting helps because the array becomes ordered, which allows the use of the two-pointer technique efficiently.
First two loops (i and j)
i goes from 0 to n-4 (n-3 in zero-based indexing) because we need at least 3 numbers after i.
j goes from i+1 to n-3 because we need at least 2 numbers after j.
This ensures the remaining elements can form a valid quadruplet.

Two-pointer approach for the last two numbers
Initialize left = j+1 and right = n-1.
Calculate sum = arr[i] + arr[j] + arr[left] + arr[right].
If sum == target, you found a quadruplet. Move both pointers to avoid duplicates.
If sum < target, increase left to increase sum.
If sum > target, decrease right to decrease sum.

Avoid duplicates (optional)
Skip repeating numbers for i, j, left, and right to get only distinct quadruplets.

End condition
After all loops, if no quadruplet is found, print that none exist.
Why n-3 in the first loop?
Because we need four elements total: i, j, left, right.
i can’t go all the way to n-1 or n-2 because then there aren’t enough elements remaining to form a quadruplet.

✅ Key Concept:
Reduce complexity from O(n⁴) to O(n³) by combining sorting + two-pointer technique.
Always ensure enough elements remain after current indices when looping for multi-element sums.

*/