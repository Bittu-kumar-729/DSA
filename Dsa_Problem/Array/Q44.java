
// Q44. Write a Java program to count the number of possible triangles from a given unsorted array of positive integers.  
//      Note: The triangle inequality states that the sum of the lengths of any two sides of a triangle must be greater than or equal to the length of the third side.


import java.util.Arrays;
import java.util.Scanner;
public class Q44{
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

        System.out.print("Sorted array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int count =0;
        for(int k=n-1;k>=2;k--){
            int i=0;
            int j=k-1;

            while(i < j){
                if(arr[i] + arr[j] > arr[k]){
                    count += (j-i);
                    j--;
                }
                else{
                    i++;
                }
            }
        }
        System.out.println("NO. of possible triangle : " + count);
    }
}















/*
=====================================Remember it================================
🧠 OVERALL LOGIC CONCEPT

🔹 1. Triangle Rule (Core Condition)
A triangle can be formed only if:
sum of any two sides > third side

After sorting:
a ≤ b ≤ c

We only need to check: a + b > c

🔹 2. Why Sorting Is Needed
Sorting helps because:
The largest side is always at the end
If arr[i] + arr[j] > arr[k] is true,
then all values between i and j will also satisfy it

➡️ This allows counting multiple triangles at once

🔹 3. Fix the Largest Side
Use a loop to fix one element as the largest side:
for (k = n-1 to 2)

For every arr[k]
Look for two smaller sides before it
🔹 4. Use Two-Pointer Technique
For each fixed k:
i = 0        // smallest element
j = k - 1    // element just before k

Now check:

If arr[i] + arr[j] > arr[k]
Then all elements from i to j form valid triangles
Add (j - i) to count
Move j--
Else
Increase sum by moving i++

🔹 5. Repeat for All Possible Largest Sides
Continue fixing each element as the largest side
Accumulate total triangle count

⚡ Time & Space Complexity
Time: O(n²)
Space: O(1)
*/