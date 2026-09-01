
import java.util.HashSet;

// ara1 = {7,3,9}
// arr2 = {6,3,9,2,9,4}
// output : union = {7,3,9,6,2,4}

public class Union_of_array{
    public static void union(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
         
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int j=0;j<arr2.length;j++){
            set.add(arr2[j]);
        }

        System.out.println("size of union : " + set.size());
        System.out.println("unoin of set is : " + set);

    }
    public static void main(String[] args) {
        int arr1[] ={7,3,9};
        int arr2[] = {6,3,9,2,9,4};

        union(arr1, arr2);

    }
}  