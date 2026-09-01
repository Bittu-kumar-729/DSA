



// wap to reverse Queue 

/*
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class A_reverseQueue{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();

        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        System.out.println("Queue is : "+ q);
        while(!q.isEmpty()){
            st.push(q.remove());
        }

        System.out.println("Stack after pushing all elemennt : "+st);
        while(!st.empty()){
            q.add(st.pop());
        }
        System.out.println("reverse Queue is  : "+q);
    }
}
*/


// revrese Queue using user input : 

import java.util.*;
public class A_reverseQueue{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of Queue : ");
        int n = sc.nextInt();

        System.out.println("enter the element of Queue : ");
        for(int i=1;i<=n;i++){
            q.add(sc.nextInt());
        }
        System.out.println("Original Queue : "+q);
        // move all element from Queue to Stack 
        while(!q.isEmpty()){
            st.add(q.remove());
        }

        // now move element from Stack to Queue
        while(!st.isEmpty()){
            q.add(st.pop());
        }

        System.out.println("reverse Queue : "+ q);
    }
}