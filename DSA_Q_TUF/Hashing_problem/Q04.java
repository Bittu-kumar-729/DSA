
/*Given an array arr[], the task is to find the maximum distance between two occurrences of any element. If no element occurs twice, return 0.

Examples:  

Input: arr = [1, 1, 2, 2, 2, 1]
Output: 5
Explanation: distance for 1 is: 5-0 = 5, distance for 2 is: 4-2 = 2, So max distance is 5.

Input : arr[] = [3, 2, 1, 2, 1, 4, 5, 8, 6, 7, 4, 2]
Output: 10
Explanation : Max distance for 2 is 11-1 = 10, max distance for 1 is 4-2 = 2 and max distance for 4 is 10-5 = 5  

Input: arr[] = [1, 2, 3, 6, 5, 4]
Output: 0
Explanation: No element has two occurrence, so maximum distance = 0.
*/


import java.util.*;
public class Q04{
    
    public static int maxDistance(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxDist = 0;

        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                int dist = i - map.get(arr[i]);
                maxDist = Math.max(maxDist, dist);
            } else {
                map.put(arr[i], i);
            }
        }

        return maxDist;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter element of array : ");
        for(int i=0;i<n;i++){
           arr[i] = sc.nextInt();

        }
        int  result =  maxDistance( arr);
        System.out.println("the maximum distance between two occurrences of any element is : " + result);
   }
}