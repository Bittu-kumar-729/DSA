
// Q5. Write a Java program to test if an array contains a specific value.

public class Q05{
    public static void main(String[] args) {
        int[] arr = {3,4,12,61,66};
        int target = 12;
        boolean found =false;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                found=true;
                break;
            }
        }
        if(found)
        System.out.println("the given array contain the target element");
        else
            System.out.println("target element not found in the array ");
    }
}