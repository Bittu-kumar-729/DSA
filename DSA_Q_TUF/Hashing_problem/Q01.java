/*

Given two arrays a[] and b[] of size m and n respectively, 
the task is to determine whether b[] is a subset of a[]. 
Both arrays are not sorted, and elements are distinct.

Examples: 

Input: a[] = [11, 1, 13, 21, 3, 7], b[] = [11, 3, 7, 1] 
Output: true

Input: a[]= [1, 2, 3, 4, 5, 6], b = [1, 2, 4] 
Output: true

Input: a[] = [10, 5, 2, 23, 19], b = [19, 5, 3] 
Output: false
*/


import java.util.*;
public class Q01{

    public static boolean  subset(int arr1[] , int arr2[]){
        HashSet<Integer> set1 = new HashSet<>();
       
        for(int i=0;i<arr1.length;i++){
            set1.add(arr1[i]);
        }
        
        for(int i = 0; i < arr2.length; i++) {
            if(!set1.contains(arr2[i])) {
               return false;
            }
        }
        return true;
        

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array : ");
        int n1 = sc.nextInt();
        System.out.print("Enter size of second array : ");
        int n2 = sc.nextInt();

        int arr1[] = new int[n1];
        int arr2[] = new int[n2];

        System.out.print("Enter element of first array : ");
        for(int i=0;i<n1;i++){
            arr1[i] = sc.nextInt(); 
        }
        System.out.print("Enter element of first array : ");
        for(int j=0;j<n2;j++){
            arr2[j] = sc.nextInt();
        }

        System.out.println("Is arr2 a subset of arr1? " + subset(arr1, arr2));
    }
}

