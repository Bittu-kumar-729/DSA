
// Q33. Write a Java program to remove duplicate elements from a given array and return the updated array length.
//      Sample array: [20, 20, 30, 40, 50, 50, 50]
//      After removing the duplicate elements the program should return 4 as the new length of the array. 


import java.util.Scanner;
public class Q33{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            System.out.print((i+1) +" Element : ");
            arr[i] = sc.nextInt();   
        }

        int newsize = 0;
        int[] temp = new int[n];

        for(int i=0;i<n;i++){
            boolean isduplicate = false;
            for(int j=0;j<newsize;j++){
                if(arr[i] == temp[j]){
                    isduplicate = true;
                    break;
                }
            }
            if(!isduplicate){
                temp[newsize] = arr[i];
                newsize++;
            }
        }

        
        System.out.println(" New length of array after removind duplicate element : " + newsize);
    }
}















/*
==================================Remember it===================================

🧠 Main Logical Idea
Build a new array (temp) that stores only unique elements by checking each element of the original array before inserting it.

🧩 Step-by-Step Logical Concept
1️⃣ Use an Extra Array (Temporary Storage)
A new array temp[] is created to store only unique elements.
This avoids overwriting the original array while checking duplicates.

2️⃣ Keep Track of Unique Count
newsize keeps count of how many unique elements have been found.
It also tells us how many valid elements are currently in temp[].

3️⃣ Check Each Element One by One
For every element in arr[], the program:
Compares it with only the already stored elements in temp[].
This avoids unnecessary comparisons.

4️⃣ Duplicate Detection Using Flag
A boolean variable isduplicate:
Starts as false for each element.
Becomes true if a match is found in temp[].

5️⃣ Add Only Non-Duplicate Elements
If isduplicate == false:
The element is added to temp[].
newsize is increased.

6️⃣ Final Result
newsize represents the length of the array after removing duplicates.
temp[0] to temp[newsize-1] contains all unique values.

*/