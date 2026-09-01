


import java.util.Scanner;
public class insert_afterany_node{
    public static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
        }
    }
    public static class DoublyLinkedlist{
       
         Node insertAfteranyNode(Node head , int q , int data){
            Node temp = head;
            while(temp!=null && temp.data!=q){
                temp=temp.next;
            }
            //if q is not found in list :
            if(temp==null){
                System.out.println("Node with value "+ q + " not found :");
                return head;
            }
            Node newNode = new Node(data);
            newNode.next=temp.next;
            temp.next=newNode;
            newNode.next.prev=newNode;
            newNode.prev=temp;
            return head;
        }
        void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data +" <-> ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        DoublyLinkedlist DLL=new DoublyLinkedlist();

        Node head=null;
        Node tail=null;

        System.out.print("enter the length of list :");
        int n = sc.nextInt();

        System.out.println("enter the element of list :");
        for(int i=0;i<n;i++){
            System.out.print("index "+ i +" : ");
            int value = sc.nextInt();
            Node newNode=new Node(value);

            if(head==null){
                head=tail=newNode;
            }
            else{
                tail.next=newNode;
                newNode.prev=tail;
                tail=newNode;
            }
        }
        System.out.println("list are : ");
        DLL.display(head);

        System.out.print("enter the data that you want to inssert :");
        int x=sc.nextInt();
        System.out.print("enter the NOde value after which you want to insert :");
        int q=sc.nextInt();
        DLL.insertAfteranyNode(head, q, x);

        System.out.println("After insretion list are :");
        DLL.display(head);
    }
}