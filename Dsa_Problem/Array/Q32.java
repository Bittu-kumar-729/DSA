
// Q32. Write a Java program to check if an array of integers contains two specified elements 65 and 77.

import java.util.Scanner;
public class Q32{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        boolean found77 = false;
        boolean found65 = false;

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }
        System.out.println();

        for(int i=0;i<n;i++){
            if(arr[i] == 77){
                found77 = true;
            }
            if(arr[i]==65){
                found65 = true;
            }
        }
        if(found65 && found77){
            System.out.println("array of integers contains two specified elements 65 and 77.");
        }
        else{
            System.out.println("array of integers not  contains two specified elements 65 and 77.");
        }
    }
}

















/*
===================================Remember it==================================
Why this condition is ❌ impossible

if (arr[i] == 65 && arr[i] == 77)
Step-by-step logic (simple & exam-ready):
arr[i] represents one single array element
That element can store only one integer value at a time
&& (AND) means both conditions must be true simultaneously
So this statement asks:
“Is the same element equal to 65 and 77 at the same time?”
Since 65 ≠ 77, this can never happen

👉 Therefore, the condition is always false, and the code inside if will never execute.



🔑 Rememberable Points (Very Important)

1️⃣ One element = one value
A single array element cannot store two values at the same time

2️⃣ && on same element is impossible
arr[i] == 65 && arr[i] == 77   ❌
AND (&&) means both at once → never possible
3️⃣ || checks only ONE value
arr[i] == 65 || arr[i] == 77   ⚠️
OR (||) means either → does not guarantee both
4️⃣ Use FLAGS to remember
boolean found65, found77;
Flags store memory of what is found

5️⃣ Scan array once
Check each element one time only

6️⃣ Final check uses &&
found65 && found77   ✅
AND is applied to flags, not array elements
*/