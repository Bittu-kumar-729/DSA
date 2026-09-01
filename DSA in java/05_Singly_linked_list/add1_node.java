
// wap to insert a node after any node;

/*public class add1_node{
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
        
        void insertAfternode(int idx, int data){
            Node t = new Node(data);
            Node temp=head;
            for(int i=0;i<idx-1;i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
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
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(45);
        ll.insertAtEnd(12);
        ll.insertAtEnd(26);
        ll.insertAtEnd(14);
        ll.insertAfternode(3, 90);
        ll.insertAfternode(1, 20);
        ll.display();
        
    }
}
*/














// WAP TO INSERT A NODE AFTER ANY NODE (TAKING INPUT FROM USER):
import java.util.Scanner;
public class add1_node{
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

        void create(int data){             // logic is same as insert data at end of the linkedlist for node creation: 
            Node temp=new Node(data);

            if(head==null){
                head=tail=temp;   

            }else{
                tail.next=temp;
                tail=temp;
            }
            
        }

        void insertAtMid(int pos, int data){
            Node newNode=new Node(data);
                if(pos<=1){                      // same as insert node at start:
                    newNode.next=head;
                    head=newNode;
                    if(tail==null){
                        tail=newNode;
                    }
                    return;
                }
            Node temp=head;
            for(int i=1;i<pos-1 && temp != null;i++){
            temp=temp.next;
            }
            if(temp==null){
                System.out.println("Invalid Operation :");
                return;
            }
            newNode.next=temp.next;
            temp.next=newNode;
            if(newNode.next == null){        //insert at last:
            tail=newNode;
            }

        }
        // display the created node:
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data +"->");
                temp=temp.next;
            }
            System.out.println("NULL");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        linkedlist ll = new linkedlist();
        
        System.out.print("enter the length of linkedlist : ");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print("enter "+ i +" : ");
            int value=sc.nextInt();
            ll.create(value);
        }
        System.out.println("linked list is created :");
        ll.display();
        System.out.print("enter the position :");
        int pos = sc.nextInt();

        System.out.println("enter the data");
        int data = sc.nextInt();

        ll.insertAtMid(pos, data);

        System.out.print("Final list after insertion :");
        ll.display();
    }
}