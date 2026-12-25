

/*
Given two arrays a[] and b[], check if they are disjoint, i.e.,
there is no element common between both the arrays.

Examples:

Input: a[] = [12, 34, 11, 9, 3], b[] = [2, 1, 3, 5] 
Output: False
Explanation: 3 is common in both the arrays.

Input: a[] = [12, 34, 11, 9, 3], b[] = [7, 2, 1, 5] 
Output: True 
Explanation: There is no common element in both the arrays.
*/


import java.util.*;
public class Q02{
    public static boolean  disjoint(int a[] , int b[]){
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<a.length;i++){
            set.add(a[i]);
        }
        for(int j=0;j<b.length;j++){
            if(set.contains(b[j]))
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
       
        int a[] = {12,34,11,9,30};
        int b[] = {2,1,3,5};

        System.out.println("Is they are disjoint ? " + disjoint(a, b));


    }
}