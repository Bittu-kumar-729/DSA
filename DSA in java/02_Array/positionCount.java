
// WAP TO COUNT THE  target ELEMENT OF ARRAY APPER :
/*import java.util.Scanner;
public class positionCount{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int target_element;
        System.out.print("enter the length of array");
        int n=sc.nextInt();
        System.out.println("enter the element of array");
        int[] arr=new int[n];
        for (int i=0;i<n;i++){
            System.out.print("index "+ i + " = ");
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
*/



// 2nd methed to print using function:
import java.util.Scanner;
public class positionCount{
    public static int count(int arr[],int targetelement){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==targetelement)
            count++;

        }return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the length of array");
        int n=sc.nextInt();
        System.out.println("enter the element of array");
        int[] arr=new int[n];
        for (int i=0;i<n;i++){
            System.out.print("index "+ i + " = ");
            arr[i]=sc.nextInt();
        }
        System.out.print("enter your target element : ");
        int targetelement=sc.nextInt();

        int Counttargetelement=count(arr , targetelement);
    System.out.print("target element appers " + Counttargetelement+" times in array.");
    }
    
}







