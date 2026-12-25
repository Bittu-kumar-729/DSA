
// Q4. Write a Java program to calculate the average value of array elements.


/*
public class Q04{
    public static void main(String[] args) {
        int[] arr = {4,5,1,20};
        float sum = 0;

        for(int i=0;i<arr.length;i++){
            sum = sum + arr[i];
        }
        float average = sum/arr.length;    // flaot average= (float)sum/array.length --> it is also true
        System.out.println("average value of given array is : " + average);
    }
}
*/




// take user input:
import java.util.Scanner;
public class Q04{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the length of array : ");
        int n = sc.nextInt();
        int[] arr=new int[n];

        // taking array input:
        for(int i=0;i<n;i++){
            System.out.print( (i+1) + " Element : ");
            arr[i] = sc.nextInt();
        }
        
        // calcualte sum of array
        int sum = 0 ;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }

        float average = (float)sum/arr.length;
        System.out.println("average of given array is " + average);

    }
}

