import java.util.Scanner;
public class totalArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        
        System.out.print("Enter the length of array");
        int n=sc.nextInt();
        System.out.println("Enter the element of array");
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        
    }
}