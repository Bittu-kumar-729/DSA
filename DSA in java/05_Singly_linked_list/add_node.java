
// impliment a method to insert a node at end and starting 


/*
public class add_node{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;

        }

    }
    public static class linkedlist{
        Node head=null;
        Node tail = null;
        void insertAtEnd(int data){

            Node temp=new Node(data); //create new node

            if(head==null){  //if list is empty:
                head=temp;
                tail=temp;
            }
            else{    //otherwise link new node at end:
                tail.next=temp;  // old tail->new node
                tail = temp;   // update tail to nre node
            }   
        }
        void insertAtHead(int data){
            Node temp=new Node(data);
            if(head==null){
                head=tail=temp;
            }
            else{
                temp.next=head;
                head=temp;
            }
        }
        void display(){
            Node temp=head;   // start from first node
        
            while(temp!=null){
                System.out.print(temp.data+" -> ");
                temp=temp.next;    // move to next node:
            }
            System.out.println("null");
        }
       
    }
    
    public static void main(String[] args){
        
        linkedlist ll =new linkedlist();
        ll.insertAtEnd(5);
        ll.insertAtEnd(23);
        ll.insertAtEnd(24);
        ll.insertAtEnd(65);
        ll.insertAtEnd(35);
        ll.insertAtHead(32);
        ll.display();
    }

}
*/








// wap to insert node at the end of linked list:

/*
import java.util.Scanner;
public class add_node{
    // Node class
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // LinkedList class
    public static class LinkedList {

        //intially list is empty
        Node head = null;
        Node tail = null;

        // insert node at end
        void insertAtEnd(int data) {
            Node temp = new Node(data);
            if (head == null) {   // if list is empty
                head = tail = temp;
            } else {              // otherwise link new node at end
                tail.next = temp;
                tail = temp;
            }
        }

        // display the list
        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList ll = new LinkedList();

        // Step 1: create n nodes
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            ll.insertAtEnd(value);
        }

        System.out.println("\nLinked List after creating " + n + " nodes:");
        ll.display();

        // Step 2: insert one more node at end
        System.out.print("\nEnter a value to insert at end: ");
        int newValue = sc.nextInt();
        ll.insertAtEnd(newValue);

        System.out.println("\nLinked List after inserting new node at end:");
        ll.display();

        sc.close();
    }
}*/












//wap to insert a node at the starting of linkedlist:
import java.util.Scanner;
public class add_node{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;

        void insertAtEnd(int data){
            Node temp=new Node(data);
            if(head==null){
                head=tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
        }
        // insertion of node at start:
        void insertAtStart(int data){
            Node temp=new Node(data);
            if(head==null){
                head=tail=temp;
            }else{
                temp.next=head;
                head=temp;
            }
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data +" -> ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        linkedlist ll=new linkedlist();
        System.out.println("enter the length of linkedlist :");
        int n=sc.nextInt();

        for (int i= 0;i<n;i++){
            System.out.print("enter "+i+" values : ");
            int value=sc.nextInt();
            ll.insertAtEnd(value);
        }
        System.out.println("enter the node that you want insert at start :");
        int newValue=sc.nextInt();
        ll.insertAtStart(newValue);

        System.out.println("linked list is :");
        ll.display();
        
    }
    
}