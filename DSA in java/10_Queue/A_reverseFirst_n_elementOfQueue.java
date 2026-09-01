

// wap to reverse firsk k element of a queue:

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;


public class A_reverseFirst_n_elementOfQueue{
 public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        Scanner sc = new Scanner(System.in);
        int size = 0;

        System.out.print("enter the length of Queue :");
        int n = sc.nextInt();
        // 1. element are added in queue:
        System.out.println("enter the element : ");
        for(int i=1;i<=n;i++){
            q.add(sc.nextInt());
            size++;
        }

        System.out.println("enter the length that you want to reverse :");
        int l = sc.nextInt();

        // 1. element are push into Stack that want to reverse:
        if (l > n || l <= 0) {
            System.out.println("Invalid length to reverse!");
            return;
        }
        for(int i=0;i<l;i++){
            st.push(q.remove());
        }

        // Step 2: Add elements from stack back to queue (reversed part)
        while(!st.isEmpty()){
            q.add(st.pop());
        }

        // Step 3: Move remaining elements (n - l) to back to maintain order
        for (int i = 0; i < n - l; i++) {
            q.add(q.remove());
        }

        System.out.println("reqired Queue : "+q);
    }   
}