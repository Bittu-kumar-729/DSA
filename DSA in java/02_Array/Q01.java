
// print marks of student less than 35 with index of array 


import java.util.Scanner;
public class Q01{
    public static void main(String[] arg){
        System.out.print("enter number of student");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int[] marks=new int[n];        // array of size n:
        System.out.print("enter the marks of student");
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();    // store marks at index i

        }
        for(int i=0;i<n;i++){
            if(marks[i]<35)
            System.out.println("index : "+i +" || marks : " + marks[i]);
                        
        }
            
        

    }
}