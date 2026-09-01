//intialisation of array


/*public class basic_array{
    public static void main(String[] args) {
     int[] A = {34,56,78,763,13};
     System.out.println(A[0]);   
     System.out.println(A[1]); 
     System.out.println(A[2]); 
     System.out.println(A[3]); 
     System.out.println(A[4]); 
    }
}
*/



//print output and taking input



/*public class basic_array{
    public static void main(String[] args) {
     int[] arr={34,56,78,91,30};
     for(int i=0;i<=4;i++){
        System.out.println(arr[i]);
     }   
    }
}
*/


import java.util.Scanner;
public class basic_array{
    public static  void main(String[] arg){
        System.out.print("enter the length of array :");
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int[] arr= new int[n];
        System.out.println("enter the element of array ::");
        for (int i = 0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("entered element are :: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}