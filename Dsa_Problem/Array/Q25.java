
// Q25. Write a Java program to find common elements in three sorted (in non-decreasing order) arrays.

import java.util.Scanner;
public class Q25{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of 1st Array:  ");
        int n1 = sc.nextInt();
        System.out.print("Enter the length of 1st Array:  ");
        int n2 = sc.nextInt();
        System.out.print("Enter the length of 1st Array:  ");
        int n3 = sc.nextInt();

        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        int[] arr3 = new int[n3];

        // take input
        System.out.print("Enter element of 1st Array (in non-decreasing) : ");
        for(int i=0;i<n1;i++){
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter element of 2nd Array (in non-decreasing) : ");
        for(int i=0;i<n2;i++){
            arr2[i] = sc.nextInt();
        }

        System.out.print("Enter element of 3rd Array (in non-decreasing) : ");
        for(int i=0;i<n3;i++){
            arr3[i] = sc.nextInt();
        }

        int i=0 , j=0 , k=0;
        boolean found = false;

        System.out.print("Common element in all three arrays : ");
        while(i<n1 && j<n2 && k<n3){
            if(arr1[i] == arr2[j] && arr2[j] == arr3[k]){
                System.out.print(arr1[i] + " ");
                found = true;
                i++; j++; k++;
            }
            else if(arr1[i] < arr2[j]){
                i++;
            }
            else if(arr2[j] < arr3[k]){
                j++;
            }
            else{
                k++;
            }
        }
        if(!found){
            System.out.println(" NO common element found.");
        }
    }
}













/*
==================================Remember it===================================

🧠 CORE LOGICAL CONCEPT (REMEMBER THIS)
🔑 Golden Rule
In sorted arrays, the smallest element cannot match larger elements.

So:
👉 Move only the pointer that points to the smallest value.

🧩 THINK OF IT LIKE A RACE 🏃‍♂️🏃‍♂️🏃‍♂️
Three runners: arr1[i], arr2[j], arr3[k]
Goal: reach the same number at the same time

Rule:
The slowest runner (smallest value) must speed up
Faster ones must wait
✔ That’s why we move the pointer of the smallest element

--------------------
🔁 ONE SIMPLE DECISION TREE (MEMORIZE THIS)
At every step, ask only ONE question:
❓ Are all three values equal?
✅ YES → Print it & move all pointers
❌ NO → Move the pointer of the smallest value
That’s it. No extra thinking.
--------------------

🧠 MEMORY FORMULA (VERY IMPORTANT)
Sorted arrays + Common elements
COMPARE → PRINT (if equal) → MOVE SMALLEST POINTER
Repeat until any array ends.

📝 WHY IT WORKS (LOGIC PROOF – EXAM READY)
Arrays are sorted in non-decreasing order
If arr1[i] < arr2[j], then arr1[i]:
Cannot match arr2[j] or arr3[k]
So keeping it is useless → discard it by moving pointer

This avoids unnecessary comparisons and improves efficiency
*/