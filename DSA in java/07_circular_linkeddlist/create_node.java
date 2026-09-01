

import java.util.Scanner;
public class create_node{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
        }
    }
    //print doubly linkedlist:
    public static void display(Node head){
        Node temp=head;
        do { 
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }while(temp!=head);
        System.out.print(" Back to head ");
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        Node head=null;
        Node tail=null;

        System.out.print("enter the length of list : ");
        int n = sc.nextInt();

        System.out.println("enter the element of list :");
        for(int i=0;i<n;i++){
            System.out.print("index "+ i +" : ");
            int value=sc.nextInt();
            Node newNode=new Node(value);

            if(head==null){
                head=tail=newNode;
                head.next=head;    // circular link for first node:
            }
            else{
                tail.next=newNode;   // link node to tail 
                newNode.next=head;   // newNode pooint back to head
                tail=newNode;        // update tail
            }
        }

        System.out.println("sibgly circular linked list is : ");
        display(head);

    }
}