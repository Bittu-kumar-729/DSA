
// print all the element present in given Queue only using add() , peek() , remove(), size(), and extra queue :

import java.util.LinkedList;
import java.util.Queue;

public class Basic_03{
    public static void main(String[] args){
        Queue<Integer> q = new LinkedList<>();
        q.add(8);
        q.add(6);
        q.add(3);
        q.add(2);
        q.add(1);
        System.out.println("Original Queue print  using function  : "+q);

        Queue<Integer> q1 = new LinkedList<>();
    
    System.out.print("Original Queue print  without using function : ");
        while(!q.isEmpty()){
            System.out.print(q.peek()+" ");
            q1.add(q.remove());
        }
        while(!q1.isEmpty()){
            q.add(q1.remove());
        }
    }
}