
import java.util.*;
public class Q06_LeftRotateArray_By_k{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
    }
}



/* 
---------------------------------not optimal--------------------------
----------------------------T.C = O(N-K)+O(K)-------------------------
----------------------------    S.C = O(K)   -------------------------


import java.util.Scanner;

public class Q06_LeftRotateArray_By_k{

    public static void rotate(int k, int[] arr){
        
        if(k>arr.length){
            k=k%arr.length;
        }
        int[] temp = new int[k];

        for(int i=0;i<temp.length;i++){
            temp[i] = arr[i];
        }
        for(int i=k;i<arr.length;i++){
            arr[i-k] = arr[i];
        }

        for(int i=0;i<k;i++){
            arr[arr.length-k+i] = temp[i];
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];

        System.out.print("Enter the element of array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the value of k(left rotated by k) : ");
        int k = sc.nextInt();
        

        System.out.println("Intially array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }

        rotate(k, arr);

        System.out.println();
        System.out.println("After k rotation Array become : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + "  ");
        }
    }
}

*/