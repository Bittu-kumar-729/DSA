
// Q21. Write a Java program to convert an ArrayList to an array.

/*


// for string arraylist :-----------


import java.util.ArrayList;

public class Q21{
    public static void main(String[] args) {
        
        // create arraylist 
        ArrayList<String> list = new ArrayList<>();
        list.add("thjz");
        list.add("erheg");
        list.add("erhe");
        list.add("glwjiowe");
        list.add("rshbf");

        String[] arr = new String[list.size()];
        arr = list.toArray(arr);

        for(int i=0;i<list.size();i++){
            System.out.print(arr[i] + "   ");
        }
    }
}

*/



//for interger arraylist:--------------
/*

import java.util.ArrayList;
public class Q21{
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(43);
        list.add(44);
        list.add(45);
        list.add(46);

        Integer[] arr = new Integer[list.size()];
        arr = list.toArray(arr);

        System.out.print("Array : ");
        for(int i=0;i<list.size();i++){
            System.out.print(arr[i] + "  ");
        }
    }
}

*/


// taking user input :--------

import java.util.ArrayList;
import java.util.Scanner;

public class Q21{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("enter no. of element : ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            list.add(sc.nextInt());
        }

        if(list.isEmpty()){
            System.out.println("list is empty!");
        
        }
        Integer[] arr = new Integer[list.size()];
        arr = list.toArray(arr);

        
        System.out.print("Array : ");
        
        // enhanced for loop:
        for(int x : arr){
            System.out.print(x + "  ");
        }
    }
}












/*
=====================================Remember it================================
⭐ Important Points to Remember :

ArrayList is dynamic, array is fixed size.

Use toArray() method to convert ArrayList to array.

Syntax to remember:
--------------------
T[] arr = new T[list.size()];
arr = list.toArray(arr);
--------------------

Array type must match ArrayList type

ArrayList<String> → String[]

ArrayList<Integer> → Integer[]

list.size() is used to decide array size.

toArray() returns an Object[] if no array is passed.

Passing an array to toArray(arr) ensures type safety.



-----------------
1. for (int x : arr)
-----------------
This is called an enhanced for loop or for-each loop

It means:
“For each element in the array arr, store it in variable x one by one”
int x → variable that holds one element at a time
arr → the array being traversed

2. System.out.print(x + " ");
Prints the current element stored in x
" " adds a space between elements
All elements are printed in a single line

*/