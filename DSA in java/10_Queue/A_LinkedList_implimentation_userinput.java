
import java.util.Scanner;

public class A_LinkedList_implimentation_userinput{
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class queue{
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int x){
            Node temp = new Node(x);
            if(head==null){
                head=tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
        public int remove(){
            if(head==null){
                System.out.println("Queue is empty, noting to be deleted");
                return -1;
            }
            else{
            int x=head.data;
            head=head.next;
            size--;
            return x;
            }
        }
        public int peek(){
            return head.data;
        }
        public int size(){
            return size;
        }
        public void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        queue q = new queue();
        int choice;

        do { 
            System.out.println("****Queue Menu****");
            System.out.println("1. add element");
            System.out.println("2. remove element");
            System.out.println("3. peek element");
            System.out.println("4. size");
            System.out.println("5. display");
            System.out.println("0. exit");
            System.out.print("enter your choice : ");
            choice = sc.nextInt();

            switch(choice){
                case 1 -> {
                        System.out.print("enter element for add : ");
                        int value = sc.nextInt();
                        q.add(value);
                }
                case 2 -> System.out.println("removed element : "+q.remove());
                case 3 -> System.out.println("peeked element : "+q.peek());
                case 4 -> System.out.println("size : "+q.size());
                case 5 -> {
                    System.out.print("Queue is : ");
                    q.display();
                }
                case 0 -> System.out.println("Exiting....");
            }
        } while (choice!=0);
    }
}