
// Q15. Write a Java program to find common elements between two arrays (string values).

import java.util.Scanner;
public class Q15{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the number of string : ");
        int n1=sc.nextInt();
        System.out.print("enter the number of string : ");
        int n2=sc.nextInt();

        String[] arr1 = new String[n1];
        String[] arr2 = new String[n2];
        boolean found = false;

        for(int i=0;i<n1;i++){
            System.out.print((i+1) + " string of 1st array : ");
            arr1[i]=sc.next();
        }

        for(int i=0;i<n2;i++){
            System.out.print((i+1) + " String of 2nd array : ");
            arr2[i]=sc.next();
        }

        System.out.print("1st array is : ");
        for(int i=0;i<n1;i++){
            System.out.print(arr1[i] + "  ");
        }

        System.out.println();

        System.out.print("2nd array is : ");
        for(int i=0;i<n2;i++){
            System.out.print(arr2[i]+"  ");
        }

        System.out.println();

        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                if(arr1[i].equals(arr2[j])){
                    System.out.println("Common element : "+arr1[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("Common element are not found ");
        }
    }
}