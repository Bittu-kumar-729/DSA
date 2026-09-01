
// Q16. Write a Java program to remove duplicate elements from an array.

import java.util.Scanner;
public class Q16{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] newarr = new int[n];
        int count = 0;

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        // removing duplicate:
        for(int i=0;i<n;i++){
            boolean duplicate = false;

            for(int j=0;j<count;j++){
                if(arr[i] == newarr[j]){
                    duplicate = true;
                    break;
                }
            }
            if(!duplicate){
                newarr[count] = arr[i];
                count++;
            }
        }

        System.out.println();

        System.out.print("Arrray is :  ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        System.out.println();

        System.out.print("After removing array is : ");
        for(int i=0;i<n;i++){
            System.out.print(newarr[i] + "  ");
        }
    }
}











/*

==========================1st time error==========================

----my logic
for(int i=0;i<n;i++){
     for(int j=1;j<n;j++){ 
        if(arr[i] == arr[j]){ 
            System.out.print("duplicate element : "+ arr[i]); 
            for(int k=0;k<i;k++){ 
                newarr[k]=arr[k]; 
            } 
            for(int p=i;p<n-1;p++){
                newarr[p] = arr[p+1];
            }
        }
    }
}

❌ Problems in Your Code
1️⃣ Wrong Inner Loop Start
for(int j=1;j<n;j++)


❌ This compares arr[i] with itself when i = 1.

✅ Correct approach:

for(int j=i+1;j<n;j++)

2️⃣ Duplicate Removal Logic is Incorrect

You are copying elements into newarr inside the loop repeatedly

Array length is never reduced

Multiple duplicates will overwrite data

newarr may contain 0 values

So actual duplicate removal does NOT happen.

*/