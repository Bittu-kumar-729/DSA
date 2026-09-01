

// create a queue and perform basic operation :
    // push -> add 
    // pop -> remove or poll
    // peek -> element or peek

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Basic_01{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do { 
            System.out.println("****MAIN MENU****");
            System.out.println("1. add element");
            System.out.println("2. Remove Element");
            System.out.println("3. Peek Element");
            System.out.println("4. Display Element");
            System.out.println("5. Size");
            System.out.println("0. Exit");
            System.out.println("Enter yoyr choice");
            choice = sc.nextInt();

            switch (choice){
                case  1 -> {
                        System.out.print("enter the element to add : ");
                        int value = sc.nextInt();
                        q.add(value);
                        System.out.println( value + "added to queue");
                }
                case 2 -> System.out.println("Removed element : " + q.remove());
                case 3 -> System.out.println("peek element : " + q.peek());
                case 4 -> System.out.println(" Queue element is : "+q);
                case 5 -> System.out.println("Size of Queue is : " + q.size());
                case 0 -> System.out.println("Exiting.....");
                default -> System.out.println("Invalid choice!");
            } 
            
        } while (choice!=0);

    }
}