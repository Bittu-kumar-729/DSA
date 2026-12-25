
// wap in java to remove duplicate element from sorted array : 


import java.util.*;

public class Q04_RemoveDuplicate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            System.out.print((i + 1) + " element: ");
            arr[i] = sc.nextInt();
        }

        // Two Pointer Approach
        int j = 0;

        for(int i = 1; i < n; i++) {

            if(arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        System.out.println("After removing duplicate elements:");

        for(int i = 0; i <= j; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}



/*
time complexity : O(n)
space complexity :O(1)
*/





/*   -----------------------not optimal approach (T.C= NlogN) --------------------

import java.util.*;
public class Q04_RemoveDuplicate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> set = new HashSet<>();
        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " element : ");
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }


        int[] newArr = new int[set.size()];
        int i=0;

        for(int element : set){
            newArr[i] = element;
            i++;
        }

        System.out.println("After removind duplicate element Array is : ");
        for(i=0;i<newArr.length;i++){
            System.out.print(" " + newArr[i]);
        }

        

    }
}

*/