import java.util.Scanner;
public class selection_sort{
    public static void main(String[] arg){
         Scanner sc=new Scanner(System.in);
        System.out.println("enter the length of array");
         int n = sc.nextInt();
        System.out.println("enter the element of array");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            System.out.print(" index "+ i +" = ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int smallest=i;
            for(int j=i+1;j<n;j++){
               if(arr[smallest]>arr[j]) {
                smallest=j;
               }
            }  
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;        
        }
        System.out.println("sorted element are");
        for (int i = 0; i<arr.length; i++) {
         System.out.print(arr[i]+" ");   
            
        }
    }
}
