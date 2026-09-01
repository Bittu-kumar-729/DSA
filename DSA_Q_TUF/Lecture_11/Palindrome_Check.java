import java.util.*;
/*
        for Array :


public class Palindrome_Check{
    public static boolean palindrome(int arr[],int left, int right){

        if(left>=right){
            return true;
        }

        if(arr[left]!=arr[right]){
            return false;
        }
        
        return palindrome(arr, left+1, right-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print((i+1) + " element : ");
            arr[i] = sc.nextInt();
        }

        boolean result = palindrome(arr, 0, n-1);

        if(result){
            System.out.println("Array is palindrome");
        }
        else{
            System.out.println("Array is not palindrome");
        }
    }
}
*/



//      for String : 

public class Palindrome_Check{
    public static boolean palindrome(String str,int left, int right){

        if(left>=right){
            return true;
        }

        if(str.charAt(left)!=str.charAt(right)){
            return false;
        }
        
        return palindrome(str, left+1, right-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string : ");
        String str = sc.nextLine();


        boolean result = palindrome(str, 0, str.length()-1);

        if(result){
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }
    }
}