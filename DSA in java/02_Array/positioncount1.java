
import java.util.Scanner;
public class positioncount1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int target_element;
        System.out.println("enter the length of array");
        int n=sc.nextInt();
        System.out.println("enter the element of array");
        int[] arr=new int[n];
        for (int i=0;i<n;i++){
            System.out.println("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        System.out.print("enter your target element : ");
        target_element=sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){
            
            if(arr[i]==target_element){
                count++;
            }
        }
        System.out.println(count);
        
    }
}