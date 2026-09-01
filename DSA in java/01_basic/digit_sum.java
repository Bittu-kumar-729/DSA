import java.util.Scanner;

public class digit_sum{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int count= 0;
        while(n!=0){
            int digit=n%10;
            
            count=count+digit;
            n=n/10;
        }
        System.out.println("Sum of digit is : "+ count);
    }
}