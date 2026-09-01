
import java.util.Scanner;

public class factorial{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enteeer the value of n : ");    

        int n = sc.nextInt();

        int result = fact(n);

        System.out.println("Factorial of a given number is : " + result);
    }
    public static int  fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        int factorial = n*fact(n-1);
        return factorial;

    }
}