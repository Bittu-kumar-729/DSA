import java.util.Scanner;
public class bubblesort{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        
      //bubble sort:
        System.out.print("enter the length of array");
        int n=sc.nextInt();
          int[] arr=new int[n];
        System.out.print("enter the element of array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    //swap:
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Sorted element are");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] +" ");
        }
       
    }


}