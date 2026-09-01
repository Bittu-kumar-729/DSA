/*
import java.util.*;
public class Recursion_1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        print(1,n);
    }
    public static void print(int x, int n){
        if(x>n)
            return;
        System.out.println(x);
        print(x+1 , n );
    }
}
*/

/*  OUTPUT : 
Enter a number: 4
1
2
3
4
*/





import java.util.*;
public class Recursion_1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();
        print(n);
    }

    public static void print(int n){
        if(n==0){
            return;
        }

        // PIRNT IN DESCENDING
        System.out.println(n +" ");
     
        // Recursive call
        print(n-1);

        // Ascending order : 44
        if(n!=1 ) System.out.println(n + " ");
    }
}


/* OUTPUT : 
Enter the value of n : 5
5 
4 
3 
2 
1 
2 
3 
4 
5 
*/