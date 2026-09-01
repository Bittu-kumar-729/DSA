

/*
public class Liner_search{
    public static void main(String[] args) {
        int[] arr={32,12,25,27,34};
        int x=12;
        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx]==x){
            System.out.println("element found");
            }
        }
    }
}
*/




// takin input from user:


/*
import java.util.Scanner;
public class Liner_search{
    public static void main(String[] args) {
        System.out.print("Enter the length of array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new  int[n];
        System.out.println("enter the element of aray");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the element to be search : ");
        int x=sc.nextInt();
        for (int i = 0; i < n; i++) {
         if(arr[i]==x){
            System.out.print("element found");
         }   
        }
    }
}
*/




import java.util.Scanner;
public class Liner_search{
    public static void main(String[] args) {
        System.out.print("Enter the length of array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new  int[n];
        System.out.println("enter the element of aray");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the element to be search : ");
        int x=sc.nextInt();
        boolean flag=false;
        for (int i = 0; i < n; i++) {
         if(arr[i]==x){
            flag=true;
            break;
         }   
        }
        if(flag==false)
        System.out.print("Element not found");
        else
        System.out.print("element not found");
    }
}