



/*

public class create_node {
    // Node class
    
    public static class Node {
        int data;  //value
        Node next; //address of new node

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

   
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(23);
        Node d = new Node(51);

        // Linking nodes
        a.next = b; //linked a to b
        b.next = c;
        c.next = d;
        System.out.print(a.data+" -> ");
        System.out.print(a.next.data+" -> ");
        System.out.print(b.next.data+" -> ");
        System.out.print(c.next.data);

       
    }
}
*/






/*
public class create_node {
    // Node class
    public static class Node {
        int data;  //value
        Node next; //address of new node

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Method to display linked list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(23);
        Node d = new Node(51);

        // Linking nodes
        a.next = b; //linked a to b
        b.next = c;
        c.next = d;
     
        // Printing list
        printList(a);
    }
}
*/








//taking input from user

import java.util.Scanner;
public class create_node {
    // Node class
    public static class Node {
        int data;  //value
        Node next; //address of new node

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Method to display linked list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number of nodes in linked list :");
        int n=sc.nextInt();
        
        System.out.print("enter value for node 1 :");
        Node head = new Node(sc.nextInt());
        Node current=head;
        for(int i=2;i<=n;i++){
            System.out.print("enter value for node "+ i + ":");
            Node newNode=new Node(sc.nextInt());
            current.next=newNode;
            current=newNode;
        }
        System.out.println("linked list is : ");
        printList(head);

        
    }
}