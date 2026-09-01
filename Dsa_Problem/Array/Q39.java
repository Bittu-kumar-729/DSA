
// Q39. Write a Java program to print all the LEADERS in the array.  
//      Note: An element is leader if it is greater than all the elements to its right side.



import java.util.Scanner;
public class Q39{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }

        // print array element :
        System.out.print("Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        

        System.out.print("Leaders element : ");
        int MaxFromRight = arr[n-1];

        System.out.print(arr[n-1] +" "); // last element is also leader

        for(int i=n-2;i>=0;i--){
            if(arr[i] >= MaxFromRight){
                System.out.print(arr[i] + " ");
                MaxFromRight = arr[i];
            }
        }
    }
}











/*
==================================Remember it===================================

🔑 Key Points to Remember (Exam Ready)
Last element → always leader
Traverse right to left
Maintain maxFromRight
If arr[i] >= maxFromRight → leader
Time Complexity: O(n) ✅ (best)

*/