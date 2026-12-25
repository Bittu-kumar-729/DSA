
// Q6. Write a Java program to find the index of an array element.
/*
public class Q06{
    public static void main(String[] args){
        int[] arr ={34,56,16,31};
        int element =16;
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                System.out.println("index of element " + element + " is : "+ i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("the given element does not exit in array ");
        }
    }
    
}
*/





// take user input of array :

import java.util.Scanner;
public class Q06{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean found = false;

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("enter the element for you want to know index value : ");
        int element = sc.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                System.out.print("Index of element "+element + " is " + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("The given element does not exit in the array");
        }
    }
}
