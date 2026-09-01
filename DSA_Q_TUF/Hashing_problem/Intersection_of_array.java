
// intersection of array :
// input : arr1 = 7,3,9,4,9
//         arr2 = 6,3,9,2,9,4
// output : intersection : {3,4,9}


import java.util.HashSet;
public class Intersection_of_array{
    public static void intersection(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> intersection = new HashSet<>();
        int count =0;
        
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        for(int j=0;j<arr2.length;j++){
            if(set.contains(arr2[j])){
                count++;
                 intersection.add(arr2[j]);
                set.remove(arr2[j]);
            }
        }

        System.out.println("Size of intersection set : " + intersection.size());
        System.out.println("Intersection set : " + intersection);
    
    }
    public static void main(String[] args) {
        int arr1[] = {7,3,9,4,9};
        int arr2[] = {6,3,9,2,9,4};

        intersection(arr1,arr2);
    }
}



//            TAKE USER INPUT :

/*

import java.util.*;
public class Intersection_of_array{

    public static void intersection(int arr1[] , int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> intersection = new HashSet<>();
        int count = 0;

        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int j=0;j<arr2.length;j++){
            if(set.contains(arr2[j])){
                count++;
                intersection.add(arr2[j]);
                set.remove(arr2[j]);
            }
        }

        System.out.println("size of intersection set : " + intersection.size());
        System.out.println("Intersection set : " + intersection);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array : ");
        int n1 = sc.nextInt();
        System.out.print("Enter size of second array : ");
        int n2 = sc.nextInt();

        int arr1[] = new int[n1];
        int arr2[] = new int[n2];

        System.out.print("Enter element of first array : ");
        for(int i=0;i<n1;i++){
            arr1[i] = sc.nextInt(); 
        }
        System.out.print("Enter element of first array : ");
        for(int j=0;j<n2;j++){
            arr2[j] = sc.nextInt();
        }


        intersection(arr1,arr2);
    }
}

*/