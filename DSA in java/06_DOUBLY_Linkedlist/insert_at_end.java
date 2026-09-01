
// WAP TO INSERT A NODE AT THE END OF DOUBLYLINKEDLIST: (TAKING INPUT FROM USER) ;

import java.util.Scanner;
public class insert_at_end{
    public static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
        }
    }
    public static class doublyLinkedlist{
        void insertAtEnd(Node head , int data){      // recive head and take data to insert at end :
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            Node newNode = new Node(data);
            temp.next=newNode;
            newNode.prev=temp;
        }
    
     void  display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " <-> ");
            temp=temp.next;
        }
        System.out.println("NULL");
      }
    }
    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        Scanner sc = new Scanner(System.in); 
        doublyLinkedlist DLL = new doublyLinkedlist();

        System.out.print("enter the length of list :");
        int n=sc.nextInt();

        System.out.println("enter the element of list :");
        for(int i=0;i<n;i++){
            System.out.print("index "+ i + " : ");
            int value = sc.nextInt();    // taking input from user:
            Node newNode=new Node(value);   // create a new node with that value:
        
            if(head==null){
            head=tail=newNode;    // while list is empty means inserting the first Node:
            }
            else{
            tail.next=newNode;    // link current tail → new node
            newNode.prev=tail;    // link new node ← current tail
            tail=newNode;         // update tail to the new last node
            }
        }

        System.out.println("doublylinkedlist are : ");
        DLL.display(head);
        System.out.print("enter the data that you want to insert at end : ");
        int x=sc.nextInt();
        DLL.insertAtEnd(head, x);

         System.out.println(" After the insretion doublylinkedlist are : ");
        DLL.display(head);

    }
}