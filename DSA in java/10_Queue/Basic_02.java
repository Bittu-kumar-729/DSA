
// create a queue and perform basic operation :(using user input )

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class Basic_02{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of Queue : ");
        int n = sc.nextInt();

        System.out.println("enter the element of Queue : ");
        for(int i=0;i<n;i++){
            int value = sc.nextInt();
            q.add(value);
        }
        System.out.println("Created Queue is : " + q);

        

    }
}